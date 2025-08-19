package X;

import java.util.Map;

/* renamed from: X.0LrD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560120LrD {
    public static C0MF3 LIZ(int i, Integer num) {
        String string;
        Map<Integer, Map<String, String>> mapLIZ;
        String str;
        Map<String, String> map;
        Map<String, String> map2;
        C560140LrF c560140LrF = C560130LrE.LIZ;
        if (num == null || (string = num.toString()) == null) {
            string = "default_hint";
        }
        C560140LrF c560140LrF2 = C560130LrE.LIZIZ;
        Map<Integer, Map<String, String>> mapLIZ2 = c560140LrF2.LIZ();
        if ((mapLIZ2 == null || (map2 = mapLIZ2.get(Integer.valueOf(i))) == null || (str = map2.get(string)) == null) && ((mapLIZ = c560140LrF2.LIZ()) == null || (map = mapLIZ.get(Integer.valueOf(i))) == null || (str = map.get("default_hint")) == null)) {
            str = "";
        }
        return new C0MF3(i, num, str);
    }
}
