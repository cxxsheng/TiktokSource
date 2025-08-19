package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class StartGuestBattleParamModel implements IParamModel {

    @SerializedName("openType")
    public Integer LIZ;

    @SerializedName("duration")
    public Integer LIZIZ;

    @SerializedName("loserNum")
    public Integer LIZJ;

    @SerializedName("scoreType")
    public Integer LIZLLL;

    @SerializedName("isAnchorInvolved")
    public Integer LJ;

    @SerializedName("uiType")
    public Integer LJFF;

    public final Integer getDuration() {
        return this.LIZIZ;
    }

    public final Integer getLoserNum() {
        return this.LIZJ;
    }

    public final Integer getOpenType() {
        return this.LIZ;
    }

    public final Integer getScoreType() {
        return this.LIZLLL;
    }

    public final Integer getUiType() {
        return this.LJFF;
    }

    public final Integer isAnchorInvolved() {
        return this.LJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
