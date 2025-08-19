package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0vkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758500vkj {
    public static String LIZ = "";

    public static boolean LIZ(List<Integer> list) {
        if (((ArrayList) list).size() != 9) {
            return false;
        }
        long jIntValue = 0;
        int i = 0;
        do {
            jIntValue ^= ((Integer) r6.get(i)).intValue() - 19968;
            i++;
        } while (i < 8);
        if (jIntValue != ((Integer) r6.get(8)).intValue() - 19968) {
            return false;
        }
        return true;
    }

    public static String LIZLLL(List<Integer> list) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(String.format("\\u%04X", arrayList.get(i)));
        }
        return sb.toString();
    }

    public static boolean LIZIZ(List<Integer> list) {
        boolean z;
        boolean z2;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() != 10) {
            return false;
        }
        long jIntValue = (((Integer) arrayList.get(0)).intValue() * 53) + 77;
        long jIntValue2 = (((Integer) arrayList.get(1)).intValue() * 78) + 53 + 1;
        long jIntValue3 = (((Integer) arrayList.get(2)).intValue() * 55) + 77 + 2;
        long jIntValue4 = (((Integer) arrayList.get(3)).intValue() * 80) + 53 + 3;
        long jIntValue5 = (((Integer) arrayList.get(4)).intValue() * 57) + 77 + 4;
        long jIntValue6 = (((Integer) arrayList.get(5)).intValue() * 82) + 53 + 5;
        long jIntValue7 = (((Integer) arrayList.get(6)).intValue() * 59) + 77 + 6;
        long jIntValue8 = (((Integer) arrayList.get(7)).intValue() * 84) + 53 + 7;
        long jIntValue9 = ((Integer) arrayList.get(8)).intValue();
        long jIntValue10 = ((Integer) arrayList.get(9)).intValue();
        if (Math.abs(((((((jIntValue - jIntValue2) + jIntValue3) - jIntValue4) + jIntValue5) - jIntValue6) + jIntValue7) - jIntValue8) % 23 == (jIntValue9 - 19968) % 23) {
            z = true;
        } else {
            z = false;
        }
        if ((((((((((((jIntValue * 0) + 0) + (jIntValue2 * 1)) + (jIntValue3 * 2)) + (jIntValue4 * 3)) + (jIntValue5 * 4)) + (jIntValue6 * 5)) + (6 * jIntValue7)) + (7 * jIntValue8)) + (8 * jIntValue9)) % 16384) + 19968 == jIntValue10) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            return true;
        }
        return false;
    }

    public static String LIZJ(List<Integer> list) {
        boolean z;
        boolean z2;
        boolean z3;
        if (list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int size = list.size() - 1;
        while (size >= 0) {
            if (19968 <= list.get(size).intValue() && list.get(size).intValue() <= 36351) {
                arrayList.add(list.get(size));
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            Collections.reverse(arrayList2);
            if (arrayList.size() == 9 && LIZ(arrayList2)) {
                LIZ = "9位中文口令";
                return LIZLLL(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList(arrayList);
            Collections.reverse(arrayList3);
            if (arrayList.size() == 10 && LIZIZ(arrayList3)) {
                LIZ = "10位中文口令-规则三";
                return LIZLLL(arrayList3);
            }
            ArrayList arrayList4 = new ArrayList(arrayList);
            Collections.reverse(arrayList4);
            if (arrayList.size() == 16 && arrayList4.size() == 16) {
                long jIntValue = (((Integer) arrayList4.get(0)).intValue() * 53) + 77;
                long jIntValue2 = (((Integer) arrayList4.get(i)).intValue() * 78) + 53 + 1;
                long jIntValue3 = (((Integer) arrayList4.get(2)).intValue() * 55) + 77 + 2;
                long jIntValue4 = (((Integer) arrayList4.get(3)).intValue() * 80) + 53 + 3;
                long jIntValue5 = (((Integer) arrayList4.get(4)).intValue() * 57) + 77 + 4;
                long jIntValue6 = (((Integer) arrayList4.get(5)).intValue() * 82) + 53 + 5;
                long jIntValue7 = (((Integer) arrayList4.get(6)).intValue() * 59) + 77 + 6;
                long jIntValue8 = (((Integer) arrayList4.get(7)).intValue() * 84) + 53 + 7;
                long jIntValue9 = (((Integer) arrayList4.get(8)).intValue() * 61) + 77 + 8;
                long jIntValue10 = (((Integer) arrayList4.get(9)).intValue() * 86) + 53 + 9;
                long jIntValue11 = (((Integer) arrayList4.get(10)).intValue() * 63) + 77 + 10;
                long jIntValue12 = (((Integer) arrayList4.get(11)).intValue() * 88) + 53 + 11;
                long jIntValue13 = (((Integer) arrayList4.get(12)).intValue() * 65) + 77 + 12;
                long jIntValue14 = ((Integer) arrayList4.get(13)).intValue();
                long jIntValue15 = ((Integer) arrayList4.get(14)).intValue();
                long jIntValue16 = ((Integer) arrayList4.get(15)).intValue();
                if (Math.abs((((((((((((jIntValue - jIntValue2) + jIntValue3) - jIntValue4) + jIntValue5) - jIntValue6) + jIntValue7) - jIntValue8) + jIntValue9) - jIntValue10) + jIntValue11) - jIntValue12) + jIntValue13) % 23 == (jIntValue14 - 19968) % 23) {
                    z = true;
                } else {
                    z = false;
                }
                Long.signum(jIntValue);
                if (((((((((((((((((jIntValue * 0) + 0) + (1 * jIntValue2)) + (2 * jIntValue3)) + (3 * jIntValue4)) + (4 * jIntValue5)) + (5 * jIntValue6)) + (6 * jIntValue7)) + (7 * jIntValue8)) + (8 * jIntValue9)) + (9 * jIntValue10)) + (10 * jIntValue11)) + (11 * jIntValue12)) + (12 * jIntValue13)) + (13 * jIntValue14)) % 16384) + 19968 == jIntValue15) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (((((((((((((((jIntValue + jIntValue2) + jIntValue3) + jIntValue4) + jIntValue5) + jIntValue6) + jIntValue7) + jIntValue8) + jIntValue9) + jIntValue10) + jIntValue11) + jIntValue12) + jIntValue13) + jIntValue14) + jIntValue15) % 23 == (jIntValue16 - 19968) % 23) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z && z2 && z3) {
                    LIZ = "16位中文口令-规则四";
                    return LIZLLL(arrayList4);
                }
            }
            ArrayList arrayList5 = new ArrayList(arrayList);
            Collections.reverse(arrayList5);
            if (arrayList.size() == 16 && arrayList5.size() == 16) {
                long jIntValue17 = 0;
                int i2 = 0;
                do {
                    jIntValue17 ^= ((Integer) arrayList5.get(i2)).intValue() - 19968;
                    i2++;
                } while (i2 < 15);
                if (jIntValue17 % 23 == (((Integer) arrayList5.get(15)).intValue() - 19968) % 23) {
                    LIZ = "16位中文口令";
                    return LIZLLL(arrayList5);
                }
            }
            if (arrayList.size() == 16) {
                break;
            }
            size--;
            i = 1;
        }
        return "";
    }
}
