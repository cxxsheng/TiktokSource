package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.CouponSetStatus;

/* renamed from: X.0xmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836440xmR {

    @SerializedName("coupon_info")
    public CouponDetail LIZ;

    @SerializedName("status")
    public int LIZIZ = CouponSetStatus.NotInOperation.getValue();

    public final CouponDetail LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZ() {
        if (this.LIZIZ != CouponSetStatus.NotInOperation.getValue() && this.LIZIZ != CouponSetStatus.InOperation.getValue()) {
            return false;
        }
        return true;
    }
}
