package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PriceV2 implements Serializable {

    @SerializedName("max_price")
    public final Long maxPrice;

    @SerializedName("min_price")
    public final Long minPrice;

    @SerializedName("prefix")
    public final String prefix;

    @SerializedName("style_type")
    public final Integer styleType = 1;

    @SerializedName("suffix")
    public final String suffix;

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final Integer getStyleType() {
        return this.styleType;
    }

    public final String getSuffix() {
        return this.suffix;
    }
}
