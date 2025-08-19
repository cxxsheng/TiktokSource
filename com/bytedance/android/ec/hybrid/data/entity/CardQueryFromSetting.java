package com.bytedance.android.ec.hybrid.data.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class CardQueryFromSetting implements Serializable {

    @SerializedName("item_type")
    public Integer itemType;

    @SerializedName("query_map")
    public Map<String, String> queryMap;

    public final Integer getItemType() {
        return this.itemType;
    }

    public final Map<String, String> getQueryMap() {
        return this.queryMap;
    }

    public final void setItemType(Integer num) {
        this.itemType = num;
    }

    public final void setQueryMap(Map<String, String> map) {
        this.queryMap = map;
    }
}
