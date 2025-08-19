package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class OpenChooseGuestPanelParamModel implements IParamModel {

    @SerializedName("usage")
    public String LIZ;

    @SerializedName("extraParam")
    public String LIZIZ;

    public final String getExtraParam() {
        return this.LIZIZ;
    }

    public final String getUsage() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
