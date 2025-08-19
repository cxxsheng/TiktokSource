package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891240Yr1 {
    public final Map<String, Object> LIZ = new LinkedHashMap();

    public final Object LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((LinkedHashMap) this.LIZ).get(key);
    }

    public static void LIZIZ(C891240Yr1 c891240Yr1, String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!c891240Yr1.LIZ.containsKey(key) && obj != null) {
            c891240Yr1.LIZ.put(key, obj);
        }
    }
}
