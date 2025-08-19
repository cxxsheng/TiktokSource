package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class CountryItemStruct implements Serializable {

    @SerializedName("cn_name")
    public final String cnName;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("id")
    public final String itemId;

    public final String getCnName() {
        return this.cnName;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getItemId() {
        return this.itemId;
    }
}
