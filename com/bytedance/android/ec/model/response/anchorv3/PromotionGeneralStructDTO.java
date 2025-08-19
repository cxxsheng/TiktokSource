package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes49.dex */
public final class PromotionGeneralStructDTO implements Serializable {

    @SerializedName("activity_id")
    public final String activityID;

    @SerializedName("text")
    public final String couponText;

    @SerializedName("url")
    public final String couponUrl;

    public final String getActivityID() {
        return this.activityID;
    }

    public final String getCouponText() {
        return this.couponText;
    }

    public final String getCouponUrl() {
        return this.couponUrl;
    }
}
