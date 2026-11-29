class Solution {
    public static String removeDigit(String number, char digit) {
        int last =-1;
        for(int i=0; i< number.length();i++){
            if(number.charAt(i) == digit){
                if(i+1 < number.length() && number.charAt(i+1) > digit){
                    return number.substring(0,i) + number.substring(i+1);
                }
                last =i;
            }
        }
        return number.substring(0, last) +number.substring(last+1);
        
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String number = sc.next();
        char digit = sc.next().charAt(0);
        System.out.println(removeDigit(number,digit));
        sc.close();
        
    }
}