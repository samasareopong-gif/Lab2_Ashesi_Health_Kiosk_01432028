import java.util.Scanner;
import java.util.Random;

public class HealthKiosk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double roundedBmi = 0;
        Random rand = new Random();

        // Task 0
        System.out.println("Welcome to Ashesi's Health Kiosk");

        // Task 1
        System.out.println("Enter service code(P/L/T/C): ");
        char code = input.next().charAt(0);
        code = Character.toUpperCase(code);

        switch (code) {
            case 'P':
                System.out.println("Go to: Pharmacy Desk");
                break;

            case 'L':
                System.out.println("Go to: Lab Desk");
                break;

            case 'T':
                System.out.println("Go to: Triage Desk");
                break;

            case 'C':
                System.out.println("Go to: Counseling Desk");
                break;

            default:
                System.out.println("Invalid service code");
        }

        //Task 2
        int metric = 0;
        System.out.println("Enter a health metric: ");
        System.out.println("1 = BMI");
        System.out.println("2 = Dosage Round-up");
        System.out.println("3 = Simple trig helper");
        System.out.println("Enter choice(1/2/3): ");
        int choice = input.nextInt();


        if (choice == 1) {
            System.out.println("Enter weight: ");
            double weight = input.nextDouble();

            System.out.println("Enter height: ");
            double height = input.nextDouble();

            double bmi = weight / Math.pow(height, 2);

            roundedBmi = Math.round(bmi * 10) / 10.0;
            metric = (int) roundedBmi;

            String category;
            if (roundedBmi < 18.5){
                category = "Underweight";
                System.out.println("BMI is " + roundedBmi + "Category: " +  category);
            } else if (roundedBmi > 18.5 && roundedBmi < 24.9){
                category = "Normal";
                System.out.println("BMI is " + roundedBmi + "Category: " +  category);
            } else if (roundedBmi > 24.9 && roundedBmi < 29.9){
                category = "Overweight";
                System.out.println("BMI is " + roundedBmi + "Category: " +  category);
            } else {
                System.out.println("Obese");

            }
        }  else if (choice == 2) {
          System.out.println("Enter your required dosage(mg): ");
          double dosage = input.nextDouble();
          int tablets = (int) Math.ceil(dosage / 250.0);
          System.out.println("Number of tablets: " + tablets);
          metric = tablets;

        } else if (choice == 3) {
            System.out.println("Enter an angle in degrees: ");
            double angle = input.nextDouble();
            double radians = Math.toRadians(angle);

            double sinValue = Math.round(Math.sin(radians) * 1000) / 1000.0;
            double cosValue = Math.round(Math.cos(radians) * 1000) / 1000.0;

            System.out.println("sin(" + angle + ") = " + sinValue);
            System.out.println("cos(" + angle + ") = " + cosValue);
            metric = (int) Math.round(sinValue * 100);

        } else {
            System.out.println("Invalid choice");
        }

        //Task 3
        char letter = (char) ('A' + rand.nextInt(26));

        int r1 = rand.nextInt(7) + 3;
        int r2 = rand.nextInt(7) + 3;
        int r3 = rand.nextInt(7) + 3;
        int r4 = rand.nextInt(7) + 3;

        String shortID = "" + letter + r1 + r2 + r3 + r4;
        System.out.println("ShortID: " + shortID);

        if (shortID.length() != 5) {
            System.out.println("Invalid shortID length.");

        } else if (!Character.isLetter(shortID.charAt(0))) {
            System.out.println("Invalid: First char must be a letter");


        } else if (!(Character.isDigit(shortID.charAt(1)) && Character.isDigit(shortID.charAt(2)) && Character.isDigit(shortID.charAt(3)) && Character.isDigit(shortID.charAt(4)))) {
             System.out.println("Invalid: The last 4 must be digits.");

        } else {
                    System.out.println("ID is OK.");
            }


        //Task 4
        System.out.print("Enter your first name: ");
        String firstName = input.next();

        char base = Character.toUpperCase(firstName.charAt(0));

        char shifted = (char) ('A' + (base - 'A' + 2) % 26);

        String lastTwo = shortID.substring(shortID.length() - 2);

        String displayCode = "" + shifted + lastTwo + "-" + metric;

        System.out.println("Display Code: " + displayCode);

        //Task 5
        String summary = "";

        switch (code) {
            case 'P':
                summary = "PHARMACY | ID=" + shortID + " | Code=" + displayCode;
                System.out.println(summary);
                break;
            case 'L':
                summary = "LAB | ID=" + shortID + " | Code=" + displayCode;
                System.out.println(summary);
                break;
            case 'T':
                summary = "TRIAGE | ID=" + shortID + " | BMI=" + roundedBmi + " | Code=" + displayCode;
                System.out.println(summary);
                break;
            case 'C':
                summary = "COUNSELING | ID=" + shortID + " | Code=" + displayCode;
                System.out.println(summary);
                break;
            default:
                System.out.println("Invalid choice");

        }

        }
    }

