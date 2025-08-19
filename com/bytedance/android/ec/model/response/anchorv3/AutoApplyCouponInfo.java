package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class AutoApplyCouponInfo {

    @SerializedName("text_prefix")
    public String LIZ;

    @SerializedName("desc")
    public String LIZIZ;

    @SerializedName("text_suffix")
    public String LIZJ;

    @SerializedName("coupon_id")
    public String LIZLLL;

    @SerializedName("coupon_type")
    public String LJ;

    public final String getCouponId() {
        return this.LIZLLL;
    }

    public final String getCouponType() {
        return this.LJ;
    }

    public final String getDesc() {
        return this.LIZIZ;
    }

    public final String getTextPrefix() {
        return this.LIZ;
    }

    public final String getTextSuffix() {
        return this.LIZJ;
    }
}
