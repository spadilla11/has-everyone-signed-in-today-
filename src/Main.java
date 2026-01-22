import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Boolean> students = new HashMap<>();

        System.out.println("Please provide the student names and then q to quit");

        //THIS FIRST LOOP IS FOR THE USER TO PROVIDE THE STUDENT NAMES AND
        //IT ENDS AFTER NAMES HAVE BEEN PROVIDED AND JUMPS TO THE SECOND WHILE LOOP
        while (true) {
            System.out.print("> ");
            String name = scanner.nextLine();
            if (name.equals("q")){
                break;
            }
            students.put(name, false);
        }

        if (students.isEmpty()){
            System.out.println("No students were provided");

            return;
        }

        // THIS SECOND WHILE LOOPS IS THE ONE THAT IS GOING TO KEEP LOOKPING
        //AFTER THE FIRST UNTIL THE USER INPUTS "Q"
        while (true) {
            System.out.println("[check] sign ins, [sign] in, or [q]uit: check");
            String choice = scanner.nextLine();

            //CHECKS TO SEE IF THE USER WANTS TO QUIT THE PROGRAM
            if (choice.equals("q")) {
                break;
            }

            //IF THEY DO WANT TO CHECK IT IS GOING TO LOOP THROUGH THE DICT AND
            //GET THE SIGNED IN STATUS FROM EACH STUDENT
            else if (choice.equals("check")) {
                for (String student : students.keySet()) {
                    boolean signedIn = students.get(student);
                    String status;
                    if (signedIn == true){
                        status = "Y";
                    } else {
                        status = "N";
                    }
                    //THIS IS GOING TO PRINT THE STUDENT NAME ALONG WITH THE SIGNED IN STATUS
                    //STATUS HAS BEEN DEFINES BEFORE AN ALSO GIVEN A VALUE DEPENDING ON THE BOOL
                    System.out.println("> " + student + ": " + status);
                }
            }
            //THIS IS SO THAT THE USER CAN PUT WHO THEY WANT TO SIGN IN AND WE TAKE THAT NAME
            else if (choice.equals("sign")) {
                System.out.print("> ");
                String studentName = scanner.nextLine();
                //CHECKS FOR THE STUDENT'S NAME IN THE HASHMAP AND CHANGES THE BOOL TO TRUE INSTEAD OF FALSE
                if (students.containsKey(studentName)) {
                    students.put(studentName, true);
                }
            }

        }
    scanner.close();

    }
}
