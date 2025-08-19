package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0oQP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476820oQP {

    @SerializedName("refresh_frequency")
    public int LIZ = 1;

    @SerializedName("collect_frequency")
    public int LIZIZ = 5;

    @SerializedName("overload_tips_frequency")
    public int LIZJ = 60;

    @SerializedName("overload_encode_fps_threshold")
    public int LIZLLL = 13;

    @SerializedName("overload_anr_threshold")
    public final float LJ = 233.0f;

    @SerializedName("overload_temperature_threshold")
    public final int LJFF = 50;

    @SerializedName("overload_thermal_threshold")
    public final String LJI = "serious";

    @SerializedName("overload_detecting_mode")
    public final int LJII = 1;

    public final int LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final float LJ() {
        return this.LJ / 100.0f;
    }

    public final boolean LJI() {
        if (this.LJII == 1) {
            return true;
        }
        return false;
    }

    public final int LIZLLL() {
        if (this.LIZIZ <= 0) {
            this.LIZIZ = 5;
        }
        return this.LIZIZ;
    }

    public final int LJFF() {
        if (this.LIZJ <= 0) {
            this.LIZJ = 60;
        }
        return this.LIZJ;
    }
}
