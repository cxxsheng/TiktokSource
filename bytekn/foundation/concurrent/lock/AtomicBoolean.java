package bytekn.foundation.concurrent.lock;

import X.C1793080weV;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AtomicBoolean {
    public final C1793080weV LIZ;

    public final boolean getValue() {
        C1793080weV c1793080weV = this.LIZ;
        Intrinsics.checkNotNullParameter(c1793080weV, "<this>");
        if (c1793080weV.LIZIZ() != 0) {
            return true;
        }
        return false;
    }

    public AtomicBoolean(boolean z) {
        this.LIZ = new C1793080weV(z ? 1 : 0);
    }

    public final void setValue(boolean z) {
        C1793080weV c1793080weV = this.LIZ;
        Intrinsics.checkNotNullParameter(c1793080weV, "<this>");
        c1793080weV.LIZLLL(z ? 1 : 0);
    }
}
