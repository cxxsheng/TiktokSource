package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes48.dex */
public final class AutoApplyCoupon {

    @SerializedName("open_cart_toast")
    public String LIZ;

    @SerializedName("coupon_id")
    public Long LIZIZ;
    public transient LocalApplyCouponState LIZJ;

    public final Long getCouponId() {
        return this.LIZIZ;
    }

    public final LocalApplyCouponState getLocalApplyCouponState() {
        return this.LIZJ;
    }

    public final String getOpenCartToast() {
        return this.LIZ;
    }

    public final void setLocalApplyCouponState(LocalApplyCouponState localApplyCouponState) {
        this.LIZJ = localApplyCouponState;
    }
}
