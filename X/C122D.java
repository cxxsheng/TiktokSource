package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.122D, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C122D {

    @SerializedName("start_limit_download_rate")
    public final boolean LIZ;

    @SerializedName("check_performance_interval")
    public final long LIZIZ;

    @SerializedName("default_rate_under_good_net")
    public final long LIZJ;

    @SerializedName("default_rate_under_bad_net")
    public final long LIZLLL;

    @SerializedName("fluctuate_count_max")
    public final int LJ;

    @SerializedName("up_ratio")
    public final float LJFF;

    @SerializedName("down_ratio")
    public final float LJI;

    @SerializedName("max_block_ratio")
    public final float LJII;

    @SerializedName("experiment_mode")
    public final int LJIIIIZZ;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final float LJI() {
        return this.LJII;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public final float LJIIIIZZ() {
        return this.LJFF;
    }

    public C122D() {
        this(false, 2500L, 1500000L, 500000L, 3, 1.2f, 0.7f, 0.05f, 0);
    }

    public C122D(boolean z, long j, long j2, long j3, int i, float f, float f2, float f3, int i2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = i;
        this.LJFF = f;
        this.LJI = f2;
        this.LJII = f3;
        this.LJIIIIZZ = i2;
    }
}
