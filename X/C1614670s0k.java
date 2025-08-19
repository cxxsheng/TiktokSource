package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0s0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614670s0k extends AbstractC1614710s0o {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1614670s0k) {
            return CheckNpe.checkEqual(((C1614670s0k) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActivityBannerViewState$ContentVisibilityViewState:%s", LIZ());
    }

    public C1614670s0k(int i) {
        this.LIZ = i;
    }
}
