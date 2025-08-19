package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07rV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2035807rV {
    public final int LIZ = R.id.i2u;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2035807rV) {
            return CheckNpe.checkEqual(((C2035807rV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DualFeedStyleSwitchDidMountEvent:%s", LIZ());
    }
}
