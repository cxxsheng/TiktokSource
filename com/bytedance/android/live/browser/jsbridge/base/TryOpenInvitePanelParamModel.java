package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class TryOpenInvitePanelParamModel implements IParamModel {

    @SerializedName("source")
    public String LIZ;

    @SerializedName("is_task")
    public Boolean LIZIZ;

    @SerializedName("activity_name")
    public String LIZJ;

    public final String getActivity_name() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
