package com.bytedance.android.ec.hybrid.list.entity.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECParamsFromClientDTO implements Serializable {

    @SerializedName("client_key")
    public String clientKey;

    @SerializedName("report_key")
    public String reportKey;

    public final String getClientKey() {
        return this.clientKey;
    }

    public final String getReportKey() {
        return this.reportKey;
    }

    public final void setClientKey(String str) {
        this.clientKey = str;
    }

    public final void setReportKey(String str) {
        this.reportKey = str;
    }
}
