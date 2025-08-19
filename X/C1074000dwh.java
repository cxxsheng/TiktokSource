package X;

import java.util.HashMap;

/* renamed from: X.0dwh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074000dwh {
    public static final C1074000dwh LIZ = new C1074000dwh();
    public static final HashMap<String, HashMap<String, Integer>> LIZIZ = new HashMap<>(5);

    public static void LIZ(String str, String str2) {
        HashMap<String, Integer> map;
        if (str != null && str2 != null && (map = LIZIZ.get(str)) != null) {
            map.remove(str2);
        }
    }

    public static boolean LIZIZ(String str, String str2) {
        HashMap<String, Integer> map;
        Integer num;
        if (str == null || str2 == null || (map = LIZIZ.get(str)) == null || !map.containsKey(str2) || (num = map.get(str2)) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str, String str2) {
        HashMap<String, Integer> map;
        Integer num;
        if (str == null || str2 == null || (map = LIZIZ.get(str)) == null || !map.containsKey(str2) || (num = map.get(str2)) == null || num.intValue() != 0) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(int i, String str, String str2, String str3) {
        if (str == null || str2 == null) {
            return;
        }
        HashMap<String, HashMap<String, Integer>> map = LIZIZ;
        HashMap<String, Integer> map2 = map.get(str);
        if (map2 == null) {
            map2 = new HashMap<>(50);
        }
        map2.put(str2, Integer.valueOf(i));
        if (str3 != null) {
            map2.put(str3, Integer.valueOf(i));
        }
        map.put(str, map2);
    }
}
