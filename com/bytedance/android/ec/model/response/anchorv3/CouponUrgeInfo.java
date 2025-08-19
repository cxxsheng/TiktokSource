package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class CouponUrgeInfo implements Serializable {

    @SerializedName("bg_img")
    public final ECUrlModel bgImg;

    @SerializedName("coupon_id")
    public final long couponId;

    @SerializedName("coupon_meta_id")
    public final long couponMetaId;

    @SerializedName("coupon_type")
    public final int couponType;

    @SerializedName("desc")
    public final String desc = "";

    @SerializedName("desc_short")
    public final String descShort = "";

    @SerializedName("expire_time")
    public final long expireTime = 1;

    @SerializedName("credit")
    public final int price;

    @SerializedName("show_time_per_day")
    public final int showTimePerDay;

    @SerializedName("start_time")
    public final long startTime;

    public final ECUrlModel getBgImg() {
        return this.bgImg;
    }

    public final long getCouponId() {
        return this.couponId;
    }

    public final long getCouponMetaId() {
        return this.couponMetaId;
    }

    public final int getCouponType() {
        return this.couponType;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDescShort() {
        return this.descShort;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final int getPrice() {
        return this.price;
    }

    public final int getShowTimePerDay() {
        return this.showTimePerDay;
    }

    public final long getStartTime() {
        return this.startTime;
    }
}
