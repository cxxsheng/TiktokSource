package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class SpecDetail implements Serializable {

    @SerializedName("big_img_list")
    public final List<ECUrlModel> bigImgList;

    @SerializedName("discount_price")
    public final Long discountPrice;

    @SerializedName("effective_price")
    public final Long effectivePrice;

    @SerializedName("img_list")
    public final List<ECUrlModel> imgList;

    @SerializedName("market_price")
    public final Long marketPrice;

    @SerializedName("name")
    public final String name;

    @SerializedName("spec_detail_id")
    public final long specDetailId;

    public final List<ECUrlModel> getBigImgList() {
        return this.bigImgList;
    }

    public final Long getDiscountPrice() {
        return this.discountPrice;
    }

    public final Long getEffectivePrice() {
        return this.effectivePrice;
    }

    public final List<ECUrlModel> getImgList() {
        return this.imgList;
    }

    public final Long getMarketPrice() {
        return this.marketPrice;
    }

    public final String getName() {
        return this.name;
    }

    public final long getSpecDetailId() {
        return this.specDetailId;
    }
}
