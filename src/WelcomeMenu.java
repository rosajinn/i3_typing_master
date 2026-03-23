import java.util.Scanner;

public class WelcomeMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("--------------------Welcome to I3 Typing Master--------------------");
            System.out.println("To Begin, Please Select One of the Following Options:");
            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.println("3. Exit");
            System.out.println("-------------------------------------------------------------------");
            System.out.print("Choose an option: ");

            // Validate input
            if (input.hasNextInt()) {
                choice = input.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("You chose to Login.");
                        // Call login method here
                        break;
                    case 2:
                        System.out.println("You chose to Sign Up.");
                        // Call sign up method here
                        break;
                    case 3:
                        System.out.println("Exiting the program. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1, 2, or 3.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                input.next(); // Clear invalid input
            }

        } while (choice != 3);

        input.close();
    }
}
