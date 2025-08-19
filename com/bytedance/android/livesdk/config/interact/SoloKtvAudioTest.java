package com.bytedance.android.livesdk.config.interact;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class SoloKtvAudioTest {

    @SerializedName("enable")
    public int LIZ;

    @SerializedName("recordVolume")
    public int LIZIZ = 100;

    @SerializedName("editVoiceVolumeScale")
    public float LIZJ = 3.0f;

    @SerializedName("editBgmVolumeScale")
    public float LIZLLL = 2.0f;

    @SerializedName("deviceAlgDelay")
    public boolean LJ;

    public final boolean getDeviceAlgDelay() {
        return this.LJ;
    }

    public final float getEditBgmVolumeScale() {
        return this.LIZLLL;
    }

    public final float getEditVoiceVolumeScale() {
        return this.LIZJ;
    }

    public final int getEnable() {
        return this.LIZ;
    }

    public final int getRecordVolume() {
        return this.LIZIZ;
    }
}
