package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class ResumeGuestBattleResultModel implements IResultModel {

    @SerializedName("code")
    public Number LIZ;

    @SerializedName("data")
    public String LIZIZ;

    @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }
}
