package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class LynxReportResponseParamModel implements IParamModel {

    @SerializedName("requestName")
    public String LIZ;

    @SerializedName("responseResult")
    public Integer LIZIZ;

    public final String getRequestName() {
        return this.LIZ;
    }

    public final Integer getResponseResult() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
