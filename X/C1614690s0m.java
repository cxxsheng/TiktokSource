package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0s0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614690s0m extends AbstractC1614710s0o {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1614690s0m) {
            return CheckNpe.checkEqual(((C1614690s0m) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActivityBannerViewState$ContainerVisibilityViewState:%s", LIZ());
    }

    public C1614690s0m(boolean z) {
        this.LIZ = z;
    }
}
