package com.bytedance.android.livesdk.config.interact;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class SoloKtvFakeConfig {

    @SerializedName("teimeline_open_origin_track")
    public boolean LIZ;

    @SerializedName("enable_fake_music_sound")
    public boolean LIZIZ;

    @SerializedName("force_close_aec")
    public boolean LIZLLL;

    @SerializedName("vocal_target_loudness")
    public int LJIIIIZZ;

    @SerializedName("fake_music_sound_url")
    public String LIZJ = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/solo_ktv_test_voice.mp3";

    @SerializedName("aec_level")
    public int LJ = -1;

    @SerializedName("aec_bgm_level")
    public int LJFF = -1;

    @SerializedName("ans_level")
    public int LJI = -1;

    @SerializedName("aec_headset_level")
    public int LJII = -1;

    public final int getAecBgmLevel() {
        return this.LJFF;
    }

    public final int getAecHeadsetLevel() {
        return this.LJII;
    }

    public final int getAecLevel() {
        return this.LJ;
    }

    public final int getAnsLevel() {
        return this.LJI;
    }

    public final boolean getEnableFakeMusicSound() {
        return this.LIZIZ;
    }

    public final String getFakeMusicSoundUrl() {
        return this.LIZJ;
    }

    public final boolean getForceCloseAEC() {
        return this.LIZLLL;
    }

    public final boolean getTimelineOpenOriginTrack() {
        return this.LIZ;
    }

    public final int getVocalTargetLoudness() {
        return this.LJIIIIZZ;
    }
}
