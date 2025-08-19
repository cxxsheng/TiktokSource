package com.bytedance.android.ec.model.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class LogPbData implements Serializable {

    @SerializedName("impr_id")
    public String imprId;

    public final String getImprId() {
        return this.imprId;
    }

    public final void setImprId(String str) {
        this.imprId = str;
    }
}
