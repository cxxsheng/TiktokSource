package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class OpenMvSelectPanelParamModel implements IParamModel {

    @SerializedName("itemId")
    public String LIZ;

    public final String getItemId() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
