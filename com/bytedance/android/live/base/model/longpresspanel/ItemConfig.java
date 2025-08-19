package com.bytedance.android.live.base.model.longpresspanel;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class ItemConfig {

    @SerializedName("identity")
    public String identity = "";

    @SerializedName("priority")
    public Integer priority = 0;

    @SerializedName("item_type")
    public Integer type = 0;

    public final String getIdentity() {
        return this.identity;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setIdentity(String str) {
        this.identity = str;
    }

    public final void setPriority(Integer num) {
        this.priority = num;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
