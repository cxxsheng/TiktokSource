package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class MarketingTip implements Serializable {

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("tip_component_list")
    public List<MarketingTipComponent> tipComponentList;

    @SerializedName("type")
    public Integer type;

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final List<MarketingTipComponent> getTipComponentList() {
        return this.tipComponentList;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setTipComponentList(List<MarketingTipComponent> list) {
        this.tipComponentList = list;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
