package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class LocalApplyCouponState implements Serializable {

    @SerializedName("coupon_id")
    public Long couponId;

    @SerializedName("has_shown_toast")
    public boolean hasShownToast;

    public final Long getCouponId() {
        return this.couponId;
    }

    public final boolean getHasShownToast() {
        return this.hasShownToast;
    }

    public final void setCouponId(Long l) {
        this.couponId = l;
    }

    public final void setHasShownToast(boolean z) {
        this.hasShownToast = z;
    }
}
