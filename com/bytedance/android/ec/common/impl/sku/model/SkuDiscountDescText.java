package com.bytedance.android.ec.common.impl.sku.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class SkuDiscountDescText implements Serializable {

    @SerializedName("high_light_items")
    public final List<SkuHighlightItem> highlightItems;

    @SerializedName("text")
    public final String text;

    public final List<SkuHighlightItem> getHighlightItems() {
        return this.highlightItems;
    }

    public final String getText() {
        return this.text;
    }
}
