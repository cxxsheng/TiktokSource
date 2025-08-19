package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0zt4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917430zt4 {
    public static final ConcurrentHashMap<Long, C1259300ilZ> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(long j) {
        ConcurrentHashMap<Long, C1259300ilZ> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(Long.valueOf(j))) {
            return;
        }
        concurrentHashMap.remove(Long.valueOf(j));
    }
}
