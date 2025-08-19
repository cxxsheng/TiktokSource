package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0H94, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H94 {
    public static final C0H93 LIZ = new C0H93();
    public static final Map<String, Object> LIZIZ = new ConcurrentHashMap();

    public static Object LIZ(String str) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        Object obj = concurrentHashMap.get(str);
        if (obj != null) {
            return obj;
        }
        LIZ.getClass();
        String strLIZ = C0H93.LIZ(str);
        if (strLIZ != null) {
            concurrentHashMap.put(str, strLIZ);
        }
        return strLIZ;
    }
}
