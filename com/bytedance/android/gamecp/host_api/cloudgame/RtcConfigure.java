package com.bytedance.android.gamecp.host_api.cloudgame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes35.dex */
public final class RtcConfigure {

    @SerializedName("enable_rtc_multi")
    public final boolean LIZ;

    @SerializedName("mute_audio_play_back")
    public final boolean LIZIZ;

    @SerializedName("enable_audio_frame")
    public final boolean LIZJ;

    @SerializedName("enable_video_frame")
    public final boolean LIZLLL;

    @SerializedName("enable_external_render")
    public final boolean LJ;

    @SerializedName("enable_pure_check")
    public final boolean LJFF;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public RtcConfigure() {
        this(false, false, false, false, false, false);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enableRTCMulti=");
        sb.append(this.LIZ);
        sb.append(", muteAudioPlayback=");
        sb.append(this.LIZIZ);
        sb.append(", enableAudioFrame=");
        sb.append(this.LIZJ);
        sb.append(", enableVideoFrame=");
        sb.append(this.LIZLLL);
        sb.append(", enableExternalRender=");
        sb.append(this.LJ);
        sb.append(", enablePureCheck=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public RtcConfigure(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
    }
}
