package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes8.dex */
public final class LiveKtvVolumeConfig {

    @SerializedName("voice_volume")
    public int LIZ = 100;

    @SerializedName("max_voice_volume")
    public int LIZIZ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("default_voice_volume_ratio")
    public float LIZJ = 0.5f;

    @SerializedName("music_volume")
    public int LIZLLL = 50;

    @SerializedName("max_music_volume")
    public int LJ = 100;

    @SerializedName("default_music_volume_ratio")
    public float LJFF = 0.5f;

    @SerializedName("echo_volume")
    public int LJI = 50;

    @SerializedName("max_ear_volume")
    public int LJII = 100;

    @SerializedName("default_ear_volume_ratio")
    public float LJIIIIZZ = 0.5f;

    public final float LIZ() {
        return this.LJIIIIZZ;
    }

    public final float LIZIZ() {
        return this.LJFF;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int getEchoVolume() {
        return this.LJI;
    }

    public final int getMaxVoiceVolume() {
        return this.LIZIZ;
    }

    public final int getMusicVolume() {
        return this.LIZLLL;
    }

    public final int getVoiceVolume() {
        return this.LIZ;
    }
}
