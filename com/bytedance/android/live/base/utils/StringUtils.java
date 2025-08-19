package com.bytedance.android.live.base.utils;

/* loaded from: classes34.dex */
public class StringUtils {
    public static boolean isEmpty(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str, String str2) {
        if (!isEmpty(str) || !isEmpty(str2)) {
            if (str != null && str.equals(str2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
