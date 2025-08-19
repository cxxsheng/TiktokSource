package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0ol2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489610ol2 {
    public static final Map<String, String> LIZ = new HashMap();
    public static final Map<String, String> LIZIZ = new HashMap();

    public static String LIZJ(String str) {
        String str2 = (String) ((HashMap) LIZIZ).get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public static String LIZLLL(String str) {
        String str2 = (String) ((HashMap) LIZ).get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public static void LIZ(String str, String str2) {
        ((HashMap) LIZIZ).put(str, str2);
    }

    public static void LIZIZ(String str, String str2) {
        ((HashMap) LIZ).put(str, str2);
    }
}
