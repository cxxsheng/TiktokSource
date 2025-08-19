package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.19P7, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19P7 {

    @SerializedName("enable")
    public int LIZ;

    @SerializedName("probability_a")
    public double LIZIZ;

    @SerializedName("probability_b")
    public double LIZJ;

    @SerializedName("is_long_video")
    public int LIZLLL;

    @SerializedName("video_length_threshold")
    public int LJ;

    @SerializedName("is_hot_scene")
    public int LJFF;

    @SerializedName("delay_time")
    public double LJI;

    @SerializedName("enable_begin_2_move_tracker")
    public int LJII;

    @SerializedName("enable_begin_2_cancel_tracker")
    public int LJIIIIZZ;

    @SerializedName("sensitivity_factor")
    public double LJIIIZ;

    @SerializedName("enable_begin_2_did_tracker")
    public int LJIIJ;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Double.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Double.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19P7) {
            return CheckNpe.checkEqual(((C19P7) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HotSpotYellowBarPreloadConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final double LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJIIIIZZ;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final double LJFF() {
        return this.LIZIZ;
    }

    public final double LJI() {
        return this.LIZJ;
    }

    public final double LJII() {
        return this.LJIIIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJ;
    }

    public final int LJIIIZ() {
        return this.LJFF;
    }

    public final int LJIIJ() {
        return this.LIZLLL;
    }

    public C19P7() {
        this(0, 0.0d, 0.0d, 0, 0, 0, 0.0d, 0, 0, 1.0d, 0);
    }

    public C19P7(int i, double d, double d2, int i2, int i3, int i4, double d3, int i5, int i6, double d4, int i7) {
        this.LIZ = i;
        this.LIZIZ = d;
        this.LIZJ = d2;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = d3;
        this.LJII = i5;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = d4;
        this.LJIIJ = i7;
    }
}
