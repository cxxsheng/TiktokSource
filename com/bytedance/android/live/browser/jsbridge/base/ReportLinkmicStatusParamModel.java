package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class ReportLinkmicStatusParamModel implements IParamModel {

    @SerializedName("reportType")
    public Integer LIZ;

    @SerializedName("reportInfo")
    public JsonObject LIZIZ;

    public final JsonObject getReportInfo() {
        return this.LIZIZ;
    }

    public final Integer getReportType() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
