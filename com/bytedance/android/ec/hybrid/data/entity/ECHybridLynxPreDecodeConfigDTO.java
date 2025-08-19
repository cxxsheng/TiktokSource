package com.bytedance.android.ec.hybrid.data.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class ECHybridLynxPreDecodeConfigDTO implements Serializable {

    @SerializedName("gecko_url")
    public String geckoUrl;

    @SerializedName("item_type")
    public Integer itemType;

    public final String getGeckoUrl() {
        return this.geckoUrl;
    }

    public final Integer getItemType() {
        return this.itemType;
    }

    public final void setGeckoUrl(String str) {
        this.geckoUrl = str;
    }

    public final void setItemType(Integer num) {
        this.itemType = num;
    }
}
