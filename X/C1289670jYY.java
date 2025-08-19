package X;

import android.text.TextUtils;

/* renamed from: X.0jYY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289670jYY {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static Integer LJ = -1;

    public static String LIZ() {
        return LIZIZ;
    }

    public static String LIZIZ() {
        String str = LIZ;
        if (str != null) {
            for (char c : str.toCharArray()) {
                if (!Character.isDigit(c)) {
                    return "";
                }
            }
            return LIZ;
        }
        return "";
    }

    public static String LIZJ() {
        String str = LIZJ;
        if (str != null) {
            for (char c : str.toCharArray()) {
                if (!Character.isDigit(c)) {
                    return "";
                }
            }
            return LIZJ;
        }
        return "";
    }

    public static void LIZLLL(Integer num) {
        LJ = num;
    }

    public static void LJFF(String str) {
        LIZJ = str;
    }

    public static void LJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            LIZ = str;
        }
    }
}
