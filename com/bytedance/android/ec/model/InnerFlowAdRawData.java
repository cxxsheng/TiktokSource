package com.bytedance.android.ec.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class InnerFlowAdRawData implements Serializable {

    @SerializedName("ad_data")
    public final InnerFlowAdData adData;

    @SerializedName("log_extra")
    public String logExtra;

    public final InnerFlowAdData getAdData() {
        return this.adData;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }
}
