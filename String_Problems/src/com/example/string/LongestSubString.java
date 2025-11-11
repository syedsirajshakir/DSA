package com.example.string;

import java.util.Arrays;

public class LongestSubString {

    //   https://leetcode.com/problems/longest-common-prefix/description/?source=submission-ac

    //  https://www.geeksforgeeks.org/problems/longest-common-prefix-in-an-array5129/1?page=1&sortBy=submissions

    public static void main(String[] args) {


        LongestSubString longestSubString = new LongestSubString();

        String[] arr = new String[]{"geeksforgeeks", "geeks", "geek", "geezer"};

        System.out.println(longestSubString.longSubString_BrutForce(arr));

        System.out.println(longestSubString.longSubString_Trim(arr));
    }

    private String longSubString_Trim(String[] arr) {
     return "";
    }

    private String longSubString_BrutForce(String[] arr) {

        StringBuffer result =new StringBuffer();

        Arrays.sort(arr);

        char[] first =arr[0].toCharArray();
        char[] last=arr[arr.length-1].toCharArray();

        for(int i=0;i<first.length;i++){
            if(first[i]!=last[i])
                break;
            result.append(first[i]);
        }
        return result.toString();
    }
}
