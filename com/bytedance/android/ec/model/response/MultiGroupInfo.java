package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class MultiGroupInfo implements Serializable {

    @SerializedName("sku_is_group_buy")
    public final Boolean skuIsGroupBuying = Boolean.FALSE;

    public final Boolean getSkuIsGroupBuying() {
        return this.skuIsGroupBuying;
    }
}
