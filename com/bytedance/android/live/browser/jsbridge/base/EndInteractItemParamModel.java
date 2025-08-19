package com.bytedance.android.live.browser.jsbridge.base;

import X.C297530Bee;
import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class EndInteractItemParamModel implements IParamModel {

    @SerializedName("openPlatformInteractInfo")
    public C297530Bee LIZ;

    @SerializedName("type")
    public Integer LIZIZ;

    @SerializedName("dataType")
    public Integer LIZJ;

    @SerializedName("playmode")
    public Integer LIZLLL;

    @SerializedName("source")
    public String LJ;

    public final Integer getDataType() {
        return this.LIZJ;
    }

    public final Integer getPlaymode() {
        return this.LIZLLL;
    }

    public final String getSource() {
        return this.LJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
