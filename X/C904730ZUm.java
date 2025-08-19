package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0ZUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904730ZUm {

    @SerializedName("enable_preview")
    public boolean LIZ;

    @SerializedName("enable_draw")
    public boolean LIZIZ;

    @SerializedName("enable_float_window")
    public boolean LIZJ;

    @SerializedName("threshold_start_contrast")
    public float LJIIIZ;

    @SerializedName("target_brightness")
    public int LIZLLL = -1;

    @SerializedName("target_contrast")
    public int LJ = -1;

    @SerializedName("target_saturation")
    public int LJFF = -1;

    @SerializedName("gop_time")
    public int LJI = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @SerializedName("threshold_start_brightness")
    public float LJII = -0.1f;

    @SerializedName("threshold_end_brightness")
    public float LJIIIIZZ = 0.2f;

    @SerializedName("threshold_end_contrast")
    public float LJIIJ = 0.2f;

    @SerializedName("threshold_start_saturation")
    public float LJIIJJI = -0.2f;

    @SerializedName("threshold_end_saturation")
    public float LJIIL = 0.2f;

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final float LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final float LJIIIZ() {
        return this.LJIIJ;
    }

    public final float LJIIJ() {
        return this.LJIIL;
    }

    public final float LJIIJJI() {
        return this.LJII;
    }

    public final float LJIIL() {
        return this.LJIIIZ;
    }

    public final float LJIILIIL() {
        return this.LJIIJJI;
    }

    public final boolean LIZ() {
        if (!this.LIZ && !this.LIZIZ && !this.LIZJ) {
            return false;
        }
        return true;
    }
}
