package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* renamed from: X.17Su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21075717Su {
    public static C21075617St LIZ = C21075617St.g;
    public static final C21075617St LIZIZ = new C21075617St(500);

    public static final C21075617St LIZIZ() {
        Intrinsics.checkNotNullParameter(C21075617St.b, "<this>");
        return new C21075617St(System.currentTimeMillis());
    }

    public static final boolean LIZ(MutablePropertyReference0Impl state, C21075617St minInterval) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(minInterval, "minInterval");
        C21075617St c21075617StLIZIZ = LIZIZ();
        C21075617St c21075617StLIZJ = c21075617StLIZIZ.LIZJ((C21075617St) state.get());
        state.set(c21075617StLIZIZ);
        if (c21075617StLIZJ.compareTo(minInterval) > 0) {
            return true;
        }
        return false;
    }
}
