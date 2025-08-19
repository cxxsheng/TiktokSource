package com.bytedance.android.live.platformplayer.test;

import com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class PlayerStreamModel {

    @SerializedName("resolution")
    public String LIZ = "";

    @SerializedName("live_core_sdk_data")
    public ILiveCoreSDKData LIZIZ;

    public final void setLiveCoreSDKData(ILiveCoreSDKData iLiveCoreSDKData) {
        this.LIZIZ = iLiveCoreSDKData;
    }

    public final void setResolution(String str) {
        this.LIZ = str;
    }
}
