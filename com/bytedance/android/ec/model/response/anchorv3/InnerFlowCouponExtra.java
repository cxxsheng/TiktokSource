package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class InnerFlowCouponExtra implements Serializable {

    @SerializedName("coupon_urge_info")
    public final CouponUrgeInfo couponUrgeInfo;

    @SerializedName("toast_desc")
    public final String toastDesc = "";

    public final CouponUrgeInfo getCouponUrgeInfo() {
        return this.couponUrgeInfo;
    }

    public final String getToastDesc() {
        return this.toastDesc;
    }
}
