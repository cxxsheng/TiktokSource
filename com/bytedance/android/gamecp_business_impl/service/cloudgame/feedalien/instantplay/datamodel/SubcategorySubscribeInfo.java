package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class SubcategorySubscribeInfo implements Serializable {

    @SerializedName("sub_channel")
    public String subChannel;

    @SerializedName("subcategory_id")
    public String subcategoryId = "";

    public final String getSubChannel() {
        return this.subChannel;
    }

    public final String getSubcategoryId() {
        return this.subcategoryId;
    }

    public final void setSubChannel(String str) {
        this.subChannel = str;
    }

    public final void setSubcategoryId(String str) {
        this.subcategoryId = str;
    }
}
