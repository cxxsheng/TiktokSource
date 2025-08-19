package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class AddSongParamModel implements IParamModel {

    @SerializedName("song")
    public String LIZ;

    @SerializedName("fromRequestType")
    public String LIZIZ;

    @SerializedName("requestType")
    public String LIZJ;

    @SerializedName("queryUserId")
    public String LIZLLL;

    @SerializedName("enterFrom")
    public String LJ;

    @SerializedName("requestMode")
    public Integer LJFF;

    public final String getEnterFrom() {
        return this.LJ;
    }

    public final String getFromRequestType() {
        return this.LIZIZ;
    }

    public final String getQueryUserId() {
        return this.LIZLLL;
    }

    public final Integer getRequestMode() {
        return this.LJFF;
    }

    public final String getRequestType() {
        return this.LIZJ;
    }

    public final String getSong() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
