package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class OpenPlayModePanelParamModel implements IParamModel {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("source")
    public String LIZIZ;

    @SerializedName("match_type")
    public Integer LIZJ;

    public final Integer getMatchType() {
        return this.LIZJ;
    }

    public final String getSource() {
        return this.LIZIZ;
    }

    public final String getType() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
