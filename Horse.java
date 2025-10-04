// Created by trista.yaskus@malad.us
// Created for Software and Programming Dev 1

public class Horse {

    String Name; // Original horse name
    int birthYear; // Horse birth year
    String[] Names; // Array of old horse names
    int numberofNames = 0; // Number of old names

    public Horse(String horseName, int year) { // Requires name and birth year
        Name = horseName; // Assigns name of horse to horseName
        birthYear = year; // Assigns birth year of horse to birthYear
    };

    public int age(int currentYear) {
        return currentYear - birthYear;

    };

    public void changeName(String newName) { // Change horse name, preserve original name
        Names[numberofNames] = Name;
        numberofNames++; // Counts number of old names
        Name = newName;
    };

    public String toString() {
        return Name;
    };

    public static void main(String[] args) {

        Horse horse1 = new Horse("Silver", 2000);

        Horse horse2 = new Horse("Vegetable", 2001);

        Horse horse3 = new Horse("Fruit", 2005);

        System.out.println("Name: " + horse1 + ", Birth Year: " + horse1.birthYear); // Prints name and birth year of
                                                                                     // horse1
        System.out.println("Name: " + horse2 + ", Birth Year: " + horse2.birthYear); // Prints name and birth year of
                                                                                     // horse2
        System.out.println("Name: " + horse3 + ", Birth Year: " + horse3.birthYear); // Prints name and birth year of
                                                                                     // horse3

    }

}
