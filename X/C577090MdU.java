package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577090MdU {
    public final CouponDetail[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C577090MdU) && Intrinsics.areEqual(this.LIZ, ((C577090MdU) obj).LIZ);
    }

    public final int hashCode() {
        CouponDetail[] couponDetailArr = this.LIZ;
        if (couponDetailArr == null) {
            return 0;
        }
        return Arrays.hashCode(couponDetailArr);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansCouponUpdateEvent(list=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C577090MdU(CouponDetail[] couponDetailArr) {
        this.LIZ = couponDetailArr;
    }
}
