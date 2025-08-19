package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class InnerFlowSchema implements Serializable {

    @SerializedName("order_schema")
    public final ShortVideoSchema orderSchema;

    @SerializedName("sku_schema")
    public final ShortVideoSchema skuSchema;

    public final ShortVideoSchema getOrderSchema() {
        return this.orderSchema;
    }

    public final ShortVideoSchema getSkuSchema() {
        return this.skuSchema;
    }
}
