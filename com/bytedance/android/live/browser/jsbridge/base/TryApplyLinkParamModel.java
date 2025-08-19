package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class TryApplyLinkParamModel implements IParamModel {

    @SerializedName("source")
    public String LIZ;

    @SerializedName("is_task")
    public Boolean LIZIZ;

    @SerializedName("activity_name")
    public String LIZJ;

    @SerializedName("apply_type")
    public Integer LIZLLL;

    @SerializedName("apply_source")
    public String LJ;

    public final String getActivity_name() {
        return this.LIZJ;
    }

    public final String getApply_source() {
        return this.LJ;
    }

    public final Integer getApply_type() {
        return this.LIZLLL;
    }

    public final String getSource() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
