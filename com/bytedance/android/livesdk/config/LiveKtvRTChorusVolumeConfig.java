package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes8.dex */
public final class LiveKtvRTChorusVolumeConfig {

    @SerializedName("music_volume")
    public int LIZ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("max_music_volume")
    public int LIZIZ = 250;

    @SerializedName("default_music_volume_ratio")
    public float LIZJ = 0.8f;

    @SerializedName("others_volume")
    public int LIZLLL = 30;

    @SerializedName("max_others_volume")
    public int LJ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("default_others_volume_ratio")
    public float LJFF = 0.15f;

    @SerializedName("voice_volume")
    public int LJI = 80;

    @SerializedName("max_voice_volume")
    public int LJII = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("default_voice_volume_ratio")
    public float LJIIIIZZ = 0.4f;

    @SerializedName("echo_volume")
    public int LJIIIZ = 50;

    @SerializedName("max_ear_volume")
    public int LJIIJ = 100;

    @SerializedName("default_ear_volume_ratio")
    public float LJIIJJI = 0.5f;

    @SerializedName("bgm_push_volume")
    public int LJIIL = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("max_bgm_push_volume")
    public int LJIILIIL = 400;

    @SerializedName("lead_singer_voice_volume")
    public int LJIILJJIL = BalanceExecutionNormalLow.ID;

    @SerializedName("normal_singer_voice_volume")
    public int LJIILL = 120;

    @SerializedName("music_volume_ratio_for_cdn_singer")
    public float LJIILLIIL = 0.8f;

    @SerializedName("max_music_volume_for_cdn_singer")
    public int LJIIZILJ = 250;

    public final int LIZ() {
        return this.LJIILJJIL;
    }

    public final int LIZIZ() {
        return this.LJIILIIL;
    }

    public final float LIZJ() {
        return this.LJIIJJI;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public final float LJ() {
        return this.LJFF;
    }

    public final float LJFF() {
        return this.LJIIIIZZ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LJ;
    }

    public final int LJIIIIZZ() {
        return this.LJIILL;
    }

    public final int getBgmPushVolume() {
        return this.LJIIL;
    }

    public final int getMaxEarVolume() {
        return this.LJIIJ;
    }

    public final int getMaxVoiceVolume() {
        return this.LJII;
    }
}
