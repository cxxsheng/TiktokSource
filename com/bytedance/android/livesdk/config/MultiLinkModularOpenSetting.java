package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class MultiLinkModularOpenSetting {

    @SerializedName("video_saas_enable")
    public boolean LIZ = true;

    @SerializedName("voice_saas_enable")
    public boolean LIZIZ = true;

    public final boolean getVideoSaasEnable() {
        return this.LIZ;
    }

    public final boolean getVoiceSaasEnable() {
        return this.LIZIZ;
    }
}
