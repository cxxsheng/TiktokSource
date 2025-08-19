package X;

import com.bytedance.android.ec.common.api.inflow.AnchorBenefitBanner;
import com.bytedance.android.ec.common.api.inflow.AnchorBenefitToast;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341720DLb {
    public final AnchorBenefitToast LIZ;
    public final AnchorBenefitBanner LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C341720DLb)) {
            return false;
        }
        C341720DLb c341720DLb = (C341720DLb) obj;
        return Intrinsics.areEqual(this.LIZ, c341720DLb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c341720DLb.LIZIZ);
    }

    public final int hashCode() {
        AnchorBenefitToast anchorBenefitToast = this.LIZ;
        int iHashCode = (anchorBenefitToast == null ? 0 : anchorBenefitToast.hashCode()) * 31;
        AnchorBenefitBanner anchorBenefitBanner = this.LIZIZ;
        return iHashCode + (anchorBenefitBanner != null ? anchorBenefitBanner.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InflowBenefitData(toast=");
        sb.append(this.LIZ);
        sb.append(", banner=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C341720DLb(AnchorBenefitToast anchorBenefitToast, AnchorBenefitBanner anchorBenefitBanner) {
        this.LIZ = anchorBenefitToast;
        this.LIZIZ = anchorBenefitBanner;
    }
}
