package X;

import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0iIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241500iIr {
    public static volatile boolean LIZ;
    public static final Map<String, Long> LIZIZ = new ConcurrentHashMap();
    public static final Map<String, Long> LIZJ = new ConcurrentHashMap();

    public static void LIZIZ(String str) {
        LIZ(SystemClock.uptimeMillis(), str);
    }

    public static void LJ(String str) {
        LIZLLL(SystemClock.uptimeMillis(), str);
    }

    public static void LIZJ(long j, String str) {
        if (!LIZ) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
            if (concurrentHashMap.get(str) == null) {
                concurrentHashMap.put(str, Long.valueOf(j));
            }
        }
    }

    public static void LIZ(long j, String str) {
        if (!LIZ && ((ConcurrentHashMap) LIZJ).get(str) == null) {
            Map<String, Long> map = LIZIZ;
            if (((ConcurrentHashMap) map).get(str) == null) {
                ((ConcurrentHashMap) map).put(str, Long.valueOf(j));
            }
        }
    }

    public static void LIZLLL(long j, String str) {
        if (!LIZ) {
            Long l = (Long) ((ConcurrentHashMap) LIZIZ).get(str);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
            if (concurrentHashMap.get(str) == null && l != null) {
                concurrentHashMap.put(str, Long.valueOf(j - l.longValue()));
            }
        }
    }
}
