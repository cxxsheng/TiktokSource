package com.bytedance.android.ec.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class InnerFlowAdData implements Serializable {

    @SerializedName("ad_id")
    public final Long adId;

    @SerializedName("aweme_id")
    public final Long awemeId;

    @SerializedName("creative_id")
    public Long creativeId;

    @SerializedName("open_url")
    public final String openUrl;

    public final Long getAdId() {
        return this.adId;
    }

    public final Long getAwemeId() {
        return this.awemeId;
    }

    public final Long getCreativeId() {
        return this.creativeId;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final void setCreativeId(Long l) {
        this.creativeId = l;
    }
}
