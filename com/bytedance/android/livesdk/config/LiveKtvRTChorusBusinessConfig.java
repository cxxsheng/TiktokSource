package com.bytedance.android.livesdk.config;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class LiveKtvRTChorusBusinessConfig {

    @SerializedName("enable_down_link_audio_select")
    public boolean LJII;

    @SerializedName("mute_vice_singer_is_need_sync")
    public boolean LJIIIZ;

    @SerializedName("bgm_sync_threshold")
    public long LIZ = 80;

    @SerializedName("vice_bgm_seek_interval")
    public long LIZIZ = 500;

    @SerializedName("play_time_sync_offset")
    public long LIZJ = 250;

    @SerializedName("bgm_stream_sync_interval")
    public long LIZLLL = 100;

    @SerializedName("midi_report_count")
    public long LJ = 3;

    @SerializedName("continue_push_on_pause")
    public boolean LJFF = true;

    @SerializedName("up_link_band_width")
    public long LJI = 200;

    @SerializedName("down_link_audio_select_count")
    public long LJIIIIZZ = 5;

    @SerializedName("room_ex_need_mute")
    public boolean LJIIJ = true;

    @SerializedName("enable_start_interact_un_publish")
    public boolean LJIIJJI = true;

    @SerializedName("local_network_detect")
    public boolean LJIIL = true;

    @SerializedName("rts_seek_interval")
    public long LJIILIIL = 2000;

    @SerializedName("lead_singer_sei_interval")
    public long LJIILJJIL = 2000;

    @SerializedName("cdn_bgm_sync_threshold")
    public long LJIILL = 1200;

    @SerializedName("cdn_vice_bgm_seek_interval")
    public long LJIILLIIL = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("cdn_vice_bgm_seek_back")
    public boolean LJIIZILJ = true;

    @SerializedName("chorus_remote_origin_disable")
    public boolean LJIJ = true;

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LJIILL;
    }

    public final boolean LIZLLL() {
        return this.LJIIZILJ;
    }

    public final long LJ() {
        return this.LJIILLIIL;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public final long LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJII;
    }

    public final long LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    public final long LJIIIZ() {
        return this.LJ;
    }

    public final boolean LJIIJ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIJJI() {
        return this.LJIIL;
    }

    public final long LJIIL() {
        return this.LJIILIIL;
    }

    public final long LJIILIIL() {
        return this.LJI;
    }

    public final long LJIILJJIL() {
        return this.LIZIZ;
    }

    public final boolean LJIILL() {
        return this.LJIIJJI;
    }

    public final boolean getRoomExNeedMute() {
        return this.LJIIJ;
    }
}
