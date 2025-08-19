package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366060lXl {
    public final CouponInfo LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1366060lXl) && Intrinsics.areEqual(this.LIZ, ((C1366060lXl) obj).LIZ);
    }

    public final int hashCode() {
        CouponInfo couponInfo = this.LIZ;
        if (couponInfo == null) {
            return 0;
        }
        return couponInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponUpdateEvent(couponInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1366060lXl(CouponInfo couponInfo) {
        this.LIZ = couponInfo;
    }
}
