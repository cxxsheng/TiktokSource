package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360220DxZ {
    public static final Map<String, Map<String, Long>> LIZ = new LinkedHashMap();
    public static final Map<String, Map<String, String>> LIZIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZJ = new LinkedHashMap();

    public static void LIZ(String sessionId, String checkPoint) {
        Long l;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(checkPoint, "checkPoint");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        if (linkedHashMap.get(sessionId) == null) {
            return;
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) LIZJ;
        Long l2 = (Long) linkedHashMap2.get(sessionId);
        if (l2 != null) {
            l2.longValue();
            if (((LinkedHashMap) LIZIZ).get(sessionId) != null && (l = (Long) linkedHashMap2.get(sessionId)) != null) {
                long jLongValue = l.longValue();
                Map map = (Map) linkedHashMap.get(sessionId);
                if (map != null) {
                    map.put(checkPoint, Long.valueOf(System.currentTimeMillis() - jLongValue));
                }
            }
        }
    }
}
