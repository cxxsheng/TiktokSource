package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class AdInfoStruct implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("raw_data")
    public final String rawData;

    @SerializedName("show_ad_tag")
    public final Boolean showAdTag;

    public final String getId() {
        return this.id;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final Boolean getShowAdTag() {
        return this.showAdTag;
    }
}
