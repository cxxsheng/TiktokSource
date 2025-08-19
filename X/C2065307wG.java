package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07wG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2065307wG {
    public static final Map<String, Long> LIZ = new LinkedHashMap();

    @JvmStatic
    public static final long LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l = (Long) ((LinkedHashMap) LIZ).get(key);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @JvmStatic
    public static final void LIZIZ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZ.put(key, Long.valueOf(j));
    }
}
