package com.bytedance.android.format.search;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes46.dex */
public final class LogPbBean implements Serializable {

    @SerializedName("impr_id")
    public String imprId;

    public final String getImprId() {
        return this.imprId;
    }

    public final void setImprId(String str) {
        this.imprId = str;
    }
}
