package com.bytedance.android.ec.common.impl.sku.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SkuDiscountInfo implements Serializable {

    @SerializedName("activity_type")
    public final String activityType;

    @SerializedName("desc_text")
    public final SkuDiscountDescText descText;

    @SerializedName("discount_desc")
    public final String discountDesc;

    @SerializedName("show_flag")
    public final Boolean showFlag;

    public final String getActivityType() {
        return this.activityType;
    }

    public final SkuDiscountDescText getDescText() {
        return this.descText;
    }

    public final String getDiscountDesc() {
        return this.discountDesc;
    }

    public final Boolean getShowFlag() {
        return this.showFlag;
    }
}
