package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0bFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970610bFw {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static Map<String, Object> LJ;
    public static Map<String, Object> LJFF;

    public static Map<String, String> LIZ(Map<String, Object> map) {
        if (map != null && map.size() > 0) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    map2.put(entry.getKey(), entry.getValue().toString());
                }
            }
            return map2;
        }
        return null;
    }
}
