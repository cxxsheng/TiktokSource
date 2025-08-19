package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2018507oi {
    public static final HashMap<Long, HashMap<String, Object>> LIZ = new HashMap<>();

    public static Object LIZ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Object> map = LIZ.get(Long.valueOf(j));
        if (map != null) {
            return map.get(key);
        }
        return null;
    }

    public static void LIZIZ(long j, Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        HashMap<Long, HashMap<String, Object>> map = LIZ;
        Long lValueOf = Long.valueOf(j);
        HashMap<String, Object> map2 = map.get(lValueOf);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(lValueOf, map2);
        }
        map2.put(key, value);
    }
}
