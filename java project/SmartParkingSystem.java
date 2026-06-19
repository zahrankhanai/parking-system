/*  =========================================================================
------PROJECT: SMART PARKING SYSTEM------
------SUBJECT: Object-Oriented Programming (OOP) in Java------
------DEPARTMENT: ARTIFICIAL INTELLIGENCE------
------SEMESTER: 2ND SEMESTER------

------GROUP MEMBERS:------
1. MUHAMMAD ZAHRAN
2. FAISAL QAIM
3.AWAIS KHAN
4. MASHAL KHAN
5. MALIK SOHAIB
 =========================================================================*/
import java.time.Duration; // Do times (waqt) ke darmiyan farq (difference) nikalne ke liye.
import java.time.LocalDateTime; // Current date aur time ko handle karne ke liye.
import java.util.ArrayList; // Vehicles ko store karne ke liye dynamic array (list) banane ke liye.
import java.util.Scanner; // User se input lene ke liye.

// Vehicle Class
class Vehicle { // Vehicle ki details ko represent karne ke liye class banayi hai.
    private String vehicleNumber; // Gaadi ka number plate.
    private String vehicleType; // Gaadi ka type (Car, Bike, etc.).
    private String driverName; // Driver ka naam.
    private String driverCNIC; // Driver ka CNIC.
    private String driverPhone; // Driver ka phone number.
    private int slotNumber; // Parking slot number.
    private LocalDateTime entryTime; // Gaadi ke parking mein aane ka waqt (entry time).

    // Constructor: Jab bhi nayi gaadi park karni ho, tab ye constructor call hoga aur gaadi ki details set karega.
    public Vehicle(String vehicleNumber, String vehicleType,
                   String driverName, String driverCNIC,
                   String driverPhone, int slotNumber) {

    // this keyword ka use karke class ke variables ko initialize kar rahe hain.

    // Jo parameters constructor mein diye gaye hain, unko class ke variables mein assign kar rahe hain.
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.driverName = driverName;
        this.driverCNIC = driverCNIC;
        this.driverPhone = driverPhone;
        this.slotNumber = slotNumber;
        this.entryTime = LocalDateTime.now();
    }
    // Getters: Ye methods gaadi ki details ko access karne ke liye hain.
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    
    public int getSlotNumber() {
        return slotNumber;
    }
    // Entry time ko access karne ke liye getter method.
    public LocalDateTime getEntryTime() {
        return entryTime;
    }
    // Display method: Gaadi ki details ko print karne ke liye method.
    public void displayInfo() {
        System.out.println("\n===== Vehicle Details =====");
        System.out.println("Vehicle No: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Driver Name: " + driverName);
        System.out.println("Driver CNIC: " + driverCNIC);
        System.out.println("Driver Phone: " + driverPhone);
        System.out.println("Parking Slot: " + slotNumber);
        System.out.println("Entry Time: " + entryTime);
    }
}

// Parking System Class
class ParkingSystem {
    // Vehicles ko store karne ke liye ArrayList ka use kar rahe hain.

    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    // Total parking slots ki limit set kar rahe hain.
    private final int TOTAL_SLOTS = 20;

    // Park Vehicle method: Jab user gaadi park karna chahta hai, tab ye method call hoga.
    public void parkVehicle(Vehicle vehicle) {
    // Agar parking full hai, to user ko inform karenge aur gaadi park nahi karenge.
        if (vehicles.size() >= TOTAL_SLOTS) {
            System.out.println("Parking Full!");
            return;
        }

        if (vehicle.getSlotNumber() < 1 || vehicle.getSlotNumber() > TOTAL_SLOTS) {
            System.out.println("Invalid Slot Number! Choose a slot between 1 and " + TOTAL_SLOTS + ".");
            return;
        }

        for (Vehicle v : vehicles) {
            if (v.getSlotNumber() == vehicle.getSlotNumber()) {
                System.out.println("Slot " + vehicle.getSlotNumber() + " is already occupied!");
                return;
            }
            if (v.getVehicleNumber().equalsIgnoreCase(vehicle.getVehicleNumber())) {
                System.out.println("Vehicle already parked with this number!");
                return;
            }
        }

        // Gaadi ko vehicles list mein add kar rahe hain.
        vehicles.add(vehicle);
        System.out.println("Vehicle Parked Successfully!");
    }

    // Show All Vehicles method: Jo bhi gaadiyan park hain, unki details dikhane ke liye method.
    public void showAllVehicles() {
    // Agar koi gaadi park nahi hai, to user ko inform karenge.
        if (vehicles.isEmpty()) {
            System.out.println("No Vehicles Parked.");
            return;
        }
        // Har gaadi ki details ko display karne ke liye loop chala rahe hain.
        for (Vehicle v : vehicles) { // For-each loop ka use karke vehicles list mein se har gaadi ko access kar rahe hain.
            v.displayInfo(); // Vehicle class ke displayInfo method ko call karke gaadi ki details print kar rahe hain.
        }
    }

    // Available Slots method: Parking ke status ko dikhane ke liye method.
    public void showParkingStatus() {
    // Parking ke total slots, occupied slots, aur available slots ki information print kar rahe hain.
        System.out.println("\n===== Parking Status =====");
        System.out.println("Total Slots: " + TOTAL_SLOTS);
        System.out.println("Occupied Slots: " + vehicles.size());
        System.out.println("Available Slots: "
                + (TOTAL_SLOTS - vehicles.size()));
    }

    // Vehicle Exit method: Jab user gaadi nikalna chahta hai, tab ye method call hoga.
    public void removeVehicle(String vehicleNumber) {

        Vehicle found = null; // Jo gaadi nikalni hai, usko search karne ke liye variable.

    // Vehicles list mein se gaadi ko search kar rahe hain, jo user ne input kiya hai.
        for (Vehicle v : vehicles) { // For-each loop ka use karke vehicles list mein se har gaadi ko access kar rahe hain.

        // Gaadi ke number ko compare kar rahe hain, agar match milta hai to us gaadi ko found variable mein store kar rahe hain.
            if (v.getVehicleNumber().equalsIgnoreCase (vehicleNumber)) {  // equalsIgnoreCase method ka use karke case-insensitive comparison kar rahe hain.
                found = v;
                break;
            }
        }
        // Agar gaadi nahi milti, to user ko inform karenge.
        if (found == null) {
            System.out.println("Vehicle Not Found!");
            return;
        }
        // Gaadi milne ke baad, uska exit time nikal rahe hain.
        LocalDateTime exitTime = LocalDateTime.now();

        long hours = Duration.between(
                found.getEntryTime(),
                exitTime
        ).toHours();

        if (hours == 0)
            hours = 1;
    // Parking bill calculate karne ke liye, hours ko rate per hour se multiply kar rahe hain.
        double ratePerHour = 100;
        double bill = hours * ratePerHour;
    // Parking bill ki details print kar rahe hain.
    
        System.out.println("\n===== Parking Bill =====");
        System.out.println("Vehicle No: "
                + found.getVehicleNumber());
        System.out.println("Entry Time: "
                + found.getEntryTime());
        System.out.println("Exit Time: "
                + exitTime);
        System.out.println("Total Hours: "
                + hours);
        System.out.println("Rate Per Hour: Rs."
                + ratePerHour);
        System.out.println("Total Bill: Rs."
                + bill);

        vehicles.remove(found);  // Gaadi ko vehicles list se remove kar rahe hain, jisse parking slot free ho jata hai.

    // Gaadi successfully remove hone ke baad user ko inform kar rahe hain.
        System.out.println("Vehicle Removed Successfully!");
    }
}

// Main Class 
public class SmartParkingSystem {

    public static void main(String[] args) {

        ParkingSystem parking = new ParkingSystem();

    // try-with-resources block ka use karke Scanner object create kar rahe hain, jisse user se input le sakte hain. Try-with-resources block ensure karta hai ki Scanner object automatically close ho jaye jab uski zarurat na ho.
        try (Scanner input = new Scanner(System.in)) {
            boolean running = true;

        // Program tab tak chalega jab tak user exit nahi karta. User se menu options ke through input le rahe hain aur uske hisaab se actions perform kar rahe hain.
            while (running) {

                System.out.println("\n===== SMART PARKING SYSTEM =====");
                System.out.println("1. Park Vehicle");
                System.out.println("2. Remove Vehicle");
                System.out.println("3. Show All Vehicles");
                System.out.println("4. Parking Status");
                System.out.println("5. Exit");

                System.out.print("Enter Choice: ");
                int choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:

                        System.out.print("Vehicle Number: ");
                        String vNo = input.nextLine(); // User se gaadi ka number input le rahe hain.

                        System.out.print("Vehicle Type: ");
                        String vType = input.nextLine(); // User se gaadi ka type input le rahe hain (Car, Bike, etc.).

                        System.out.print("Driver Name: ");
                        String dName = input.nextLine(); // User se driver ka naam input le rahe hain.

                        System.out.print("Driver CNIC: ");
                        String cnic = input.nextLine(); // User se driver ka CNIC input le rahe hain.

                        System.out.print("Driver Phone: ");
                        String phone = input.nextLine(); // User se driver ka phone number input le rahe hain.

                        System.out.print("Slot Number: ");
                        int slot = input.nextInt();
                        input.nextLine(); // User se parking slot number input le rahe hain.

                        // Vehicle object create kar rahe hain, jisme user ke input se gaadi ki details set kar rahe hain.
                        Vehicle vehicle =
                                new Vehicle(vNo, vType,  
                                        dName, cnic,
                                        phone, slot);

                        parking.parkVehicle(vehicle);
                        // Park Vehicle method ko call karke gaadi ko parking mein add kar rahe hain.
                        break;

                    case 2:

                        System.out.print("Enter Vehicle Number: ");
                        String removeNo = input.nextLine();
                        // User se gaadi ka number input le rahe hain, jise parking se remove karna hai.
                        parking.removeVehicle(removeNo);

                        break;

                    case 3:

                        parking.showAllVehicles();
                        // Show All Vehicles method ko call karke parking mein park sabhi gaadiyon ki details print kar rahe hain.
                        break;

                    case 4:

                        parking.showParkingStatus();
                        // Show Parking Status method ko call karke parking ka current status print kar rahe hain.
                        break;

                    case 5:

                        System.out.println("Program Closed.");
                        running = false; // User ne exit option choose kiya hai, to program ko terminate karne ke liye running variable ko false kar rahe hain.
                        break;

                    default:
                        // Agar user ne invalid option choose kiya hai, to user ko inform kar rahe hain.

                        System.out.println("Invalid Choice!");
                }
            }
        }
    }
}