package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0PN9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PN9 {

    @SerializedName("mouth_enable")
    public boolean LIZ = true;

    @SerializedName("vad_enable")
    public boolean LIZIZ = true;

    @SerializedName("vad_interval")
    public int LIZJ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("aed_interval")
    public int LIZLLL = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @SerializedName("audio_delay_enable")
    public boolean LJ = true;

    @SerializedName("audio_delay_check_interval")
    public long LJFF = 180000;

    @SerializedName("xplay_max_retry_count")
    public int LJI = 2;

    @SerializedName("xplay_use_surface_view")
    public boolean LJII = true;

    @SerializedName("avatar_load_retry_count")
    public int LJIIIIZZ = 2;

    @SerializedName("set_live_core_surface_view_null")
    public boolean LJIIIZ = true;

    @SerializedName("hamlet_app_log_enable")
    public boolean LJIIJ = true;

    @SerializedName("aed_enable")
    public boolean LJIIJJI = true;

    @SerializedName("audio_stream_info_send_interaval")
    public long LJIIL = 200;

    @SerializedName("audience_sei_send_interval")
    public long LJIILIIL = 1000;

    public final boolean LIZ() {
        return this.LJIIJJI;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LJIILIIL;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LJIIL;
    }

    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJIIJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZ;
    }

    public final boolean LJIIIZ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIJ() {
        return this.LJII;
    }

    public final boolean LJIIJJI() {
        return this.LIZIZ;
    }

    public final int LJIIL() {
        return this.LIZJ;
    }

    public final int LJIILIIL() {
        return this.LJI;
    }
}
