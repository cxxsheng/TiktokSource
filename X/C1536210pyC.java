package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0pyC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536210pyC {

    @SerializedName("is_check_enable")
    public final boolean LIZ;

    @SerializedName("is_pure_blank_check_enable")
    public final boolean LIZIZ;

    @SerializedName("is_partial_blank_check_enable")
    public final boolean LIZJ;

    @SerializedName("check_timeout_ms")
    public final long LIZLLL = PageSessionHandleDelay.DEFAULT;

    @SerializedName("snap_shot_timeout_ms")
    public final long LJ = 1000;

    @SerializedName("snap_shot_max_quality")
    public final float LJFF = 360.0f;

    @SerializedName("pure_color_check_threshold")
    public final float LJI = 0.9f;

    @SerializedName("pure_color_check_timeout_ms")
    public final long LJII = 1000;

    @SerializedName("partial_blank_check_timeout_ms")
    public final long LJIIIIZZ = 1000;

    @SerializedName("detect_frequency_internal")
    public final long LJIIIZ = 60000;

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LJIIIZ;
    }

    public final long LIZJ() {
        return this.LJIIIIZZ;
    }

    public final float LIZLLL() {
        return this.LJI;
    }

    public final long LJ() {
        return this.LJII;
    }

    public final float LJFF() {
        return this.LJFF;
    }

    public final long LJI() {
        return this.LJ;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public final boolean LJIIIZ() {
        return this.LIZIZ;
    }
}
