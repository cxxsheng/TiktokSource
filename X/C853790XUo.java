package X;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853790XUo {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static boolean LIZ() {
        return !LIZ.isEmpty();
    }

    public static void LIZIZ(String businessId, boolean z) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (z) {
            LIZ.add(businessId);
        } else {
            LIZ.remove(businessId);
        }
    }
}
