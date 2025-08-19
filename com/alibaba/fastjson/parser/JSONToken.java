package com.alibaba.fastjson.parser;

import androidx.core.view.MotionEventCompat;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes47.dex */
public class JSONToken {
    public static String name(int i) {
        switch (i) {
            case 1:
                return "error";
            case 2:
                return "int";
            case 3:
                return "float";
            case 4:
                return "string";
            case 5:
                return "iso8601";
            case 6:
                return "true";
            case 7:
                return "false";
            case 8:
                return "null";
            case 9:
                return "new";
            case 10:
                return "(";
            case 11:
                return ")";
            case 12:
                return "{";
            case 13:
                return "}";
            case 14:
                return "[";
            case 15:
                return "]";
            case 16:
                return Constants.ACCEPT_TIME_SEPARATOR_SP;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return Constants.COLON_SEPARATOR;
            case 18:
                return "ident";
            case 19:
                return "fieldName";
            case 20:
                return "EOF";
            case 21:
                return "Set";
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return "TreeSet";
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return "undefined";
            case 24:
                return ";";
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return ".";
            case 26:
                return "hex";
            default:
                return "Unknown";
        }
    }
}
