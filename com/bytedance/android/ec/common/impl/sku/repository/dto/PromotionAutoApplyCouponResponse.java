package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class PromotionAutoApplyCouponResponse extends CommerceBaseResponse {

    @SerializedName("coupon_ids")
    public final String couponIds;

    @SerializedName("toast")
    public final String toast;

    public final String getCouponIds() {
        return this.couponIds;
    }

    public final String getToast() {
        return this.toast;
    }
}
