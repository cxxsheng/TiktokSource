package com.bytedance.android.ec.common.impl.sku.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SkuTermInfoItem implements Serializable {

    @SerializedName("desc_text")
    public final SkuDiscountDescText descText;

    @SerializedName("high_light_flag")
    public final Boolean highLightFlag;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("service_label")
    public final String serviceLabel;

    @SerializedName("show_top_tag")
    public final Boolean showTopTag;

    @SerializedName("term_count")
    public final Integer termCount;

    @SerializedName("term_detail")
    public final String termDetail;

    @SerializedName("top_tag")
    public final String topTag;

    public final SkuDiscountDescText getDescText() {
        return this.descText;
    }

    public final Boolean getHighLightFlag() {
        return this.highLightFlag;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getServiceLabel() {
        return this.serviceLabel;
    }

    public final Boolean getShowTopTag() {
        return this.showTopTag;
    }

    public final Integer getTermCount() {
        return this.termCount;
    }

    public final String getTermDetail() {
        return this.termDetail;
    }

    public final String getTopTag() {
        return this.topTag;
    }
}
