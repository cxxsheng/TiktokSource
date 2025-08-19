package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class InnerPromotionProductDTO implements Serializable {

    @SerializedName("id")
    public String id;

    @SerializedName("promotion_data")
    public String promotionData;

    @SerializedName("promotion_info")
    public PromotionProductStruct promotionProductStruct;

    @SerializedName("recommend_info")
    public String recommendInfo;

    public final String getId() {
        return this.id;
    }

    public final String getPromotionData() {
        return this.promotionData;
    }

    public final PromotionProductStruct getPromotionProductStruct() {
        return this.promotionProductStruct;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setPromotionData(String str) {
        this.promotionData = str;
    }

    public final void setPromotionProductStruct(PromotionProductStruct promotionProductStruct) {
        this.promotionProductStruct = promotionProductStruct;
    }

    public final void setRecommendInfo(String str) {
        this.recommendInfo = str;
    }
}
