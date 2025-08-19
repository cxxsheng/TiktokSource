package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0Q5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669030Q5y {

    @SerializedName("enable_result_check")
    public boolean LJIILJJIL;

    @SerializedName("disable_anchor_stream")
    public boolean LJIIZILJ;

    @SerializedName("aed_detection_time")
    public int LIZ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @SerializedName("aed_detection_enter_count")
    public int LIZIZ = 2;

    @SerializedName("aed_detection_quit_count")
    public int LIZJ = 3;

    @SerializedName("audio_cache_duration")
    public int LIZLLL = 15000;

    @SerializedName("audio_cache_duration_v2")
    public int LJ = 20000;

    @SerializedName("audio_retry_count")
    public int LJFF = 1;

    @SerializedName("origin_threshold")
    public int LJI = 70;

    @SerializedName("verify_threshold")
    public int LJII = 70;

    @SerializedName("enable_verify")
    public boolean LJIIIIZZ = true;

    @SerializedName("verify_interval")
    public long LJIIIZ = 60;

    @SerializedName("android_anchor_time_delay")
    public int LJIIJ = 300;

    @SerializedName("lyric_recognization_sei_interval")
    public int LJIIJJI = 1000;

    @SerializedName("cache_buffer_percentage")
    public float LJIIL = 0.75f;

    @SerializedName("enable_cover_priority")
    public boolean LJIILIIL = true;

    @SerializedName("aed_duration_time")
    public int LJIILL = 50;

    @SerializedName("enable_guest_stream")
    public boolean LJIILLIIL = true;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJIILL;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final float LJFF() {
        return this.LJIIL;
    }

    public final boolean LJI() {
        return this.LJIIZILJ;
    }

    public final boolean LJII() {
        return this.LJIILIIL;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIILLIIL;
    }

    public final boolean LJIIIZ() {
        return this.LJIILJJIL;
    }

    public final boolean LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJJI() {
        return this.LJI;
    }

    public final int LJIIL() {
        return this.LJIIJ;
    }

    public final int LJIILIIL() {
        return this.LJIIJJI;
    }

    public final int LJIILJJIL() {
        return this.LJII;
    }

    public final long LJIILL() {
        return this.LJIIIZ;
    }
}
