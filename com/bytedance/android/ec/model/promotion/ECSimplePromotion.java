package com.bytedance.android.ec.model.promotion;

/* loaded from: classes50.dex */
public class ECSimplePromotion {
    public String imageUrl;
    public String price;
    public String promotionId;

    public ECSimplePromotion() {
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getPrice() {
        return this.price;
    }

    public String getPromotionId() {
        return this.promotionId;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setPromotionId(String str) {
        this.promotionId = str;
    }

    public ECSimplePromotion(String str, String str2) {
        this.promotionId = str;
        this.imageUrl = str2;
    }
}
