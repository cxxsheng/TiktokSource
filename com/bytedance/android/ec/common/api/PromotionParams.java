package com.bytedance.android.ec.common.api;

/* loaded from: classes53.dex */
public final class PromotionParams {
    public final boolean isCancel;
    public final String productId;
    public final String promotionId;

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final boolean isCancel() {
        return this.isCancel;
    }

    public PromotionParams(String str, String str2, boolean z) {
        this.promotionId = str;
        this.productId = str2;
        this.isCancel = z;
    }
}
