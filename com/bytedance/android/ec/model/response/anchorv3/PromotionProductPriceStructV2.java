package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionProductPriceStructV2 implements Serializable {

    @SerializedName("main_price")
    public final PriceV2 mainPrice;

    @SerializedName("price_description")
    public final PriceDescription priceDescription;

    @SerializedName("sub_price")
    public final PriceV2 subPrice;

    public final PriceV2 getMainPrice() {
        return this.mainPrice;
    }

    public final PriceDescription getPriceDescription() {
        return this.priceDescription;
    }

    public final PriceV2 getSubPrice() {
        return this.subPrice;
    }
}
