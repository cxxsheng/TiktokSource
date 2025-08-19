package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public class ECCurrentPromotionSaas {

    @SerializedName("commodity_icon")
    public ECCurrentPromotion.CommodityIcon commodityIconInfo;

    @SerializedName("promotion")
    public ECPromotion promotion;
}
