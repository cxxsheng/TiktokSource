package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037C, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037C {
    public static final Map<String, Long> LIZ = new LinkedHashMap();

    public static void LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (id.length() == 0) {
            return;
        }
        LIZ.put(id, Long.valueOf(System.currentTimeMillis()));
    }
}
