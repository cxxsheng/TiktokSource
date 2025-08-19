package com.bytedance.android.ec.common.impl.sku.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SkuInstallmentItemInfo implements Serializable {

    @SerializedName("discount_info")
    public final SkuDiscountInfo discountInfo;

    @SerializedName("term_info")
    public final SkuTermInfo termInfo;

    @SerializedName("user_info")
    public final SkuUserInfo userInfo;

    public final SkuDiscountInfo getDiscountInfo() {
        return this.discountInfo;
    }

    public final SkuTermInfo getTermInfo() {
        return this.termInfo;
    }

    public final SkuUserInfo getUserInfo() {
        return this.userInfo;
    }
}
