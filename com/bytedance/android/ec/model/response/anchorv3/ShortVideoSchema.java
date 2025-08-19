package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ShortVideoSchema implements Serializable {

    @SerializedName("group_buy_url")
    public final String groupBuyUrl;

    @SerializedName("url")
    public final String url;

    public final String getGroupBuyUrl() {
        return this.groupBuyUrl;
    }

    public final String getUrl() {
        return this.url;
    }
}
