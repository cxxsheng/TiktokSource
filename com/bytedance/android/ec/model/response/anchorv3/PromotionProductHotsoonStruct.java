package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionProductHotsoonStruct implements Serializable {

    @SerializedName("shop_entry")
    public final PromotionProductHotsoonShopEntryStruct shopEntry;

    public final PromotionProductHotsoonShopEntryStruct getShopEntry() {
        return this.shopEntry;
    }
}
