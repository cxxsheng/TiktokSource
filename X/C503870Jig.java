package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503870Jig {
    public static final Map<String, Map<String, Object>> LIZ = new LinkedHashMap();

    public static void LIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        LIZ.remove(creationId);
    }
}
