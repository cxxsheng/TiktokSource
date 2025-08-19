package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0U07, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U07 {

    @SerializedName("drive_start_time")
    public final long LIZ;

    @SerializedName("drive_frame_count")
    public final long LIZIZ;

    @SerializedName("drive_frame_rate")
    public final float LIZJ;

    @SerializedName("drive_sydney_carton_rate")
    public final float LIZLLL;

    @SerializedName("drive_carton_rate")
    public final float LJ;

    @SerializedName("draw_start_time")
    public final long LJFF;

    @SerializedName("draw_frame_count")
    public final long LJI;

    @SerializedName("draw_frame_rate")
    public final float LJII;

    @SerializedName("draw_sydney_carton_rate")
    public final float LJIIIIZZ;

    @SerializedName("draw_carton_rate")
    public final float LJIIIZ;

    @SerializedName("time_diff")
    public final int LJIIJ;

    public final Object[] LJIIJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0U07) {
            return CheckNpe.checkEqual(((C0U07) obj).LJIIJ(), LJIIJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VERefreshFpsInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIJ());
    }

    public final float LIZ() {
        return this.LJIIIZ;
    }

    public final long LIZIZ() {
        return this.LJI;
    }

    public final float LIZJ() {
        return this.LJII;
    }

    public final long LIZLLL() {
        return this.LJFF;
    }

    public final float LJ() {
        return this.LJIIIIZZ;
    }

    public final float LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LIZIZ;
    }

    public final float LJII() {
        return this.LIZJ;
    }

    public final long LJIIIIZZ() {
        return this.LIZ;
    }

    public final float LJIIIZ() {
        return this.LIZLLL;
    }

    public final int LJIIJJI() {
        return this.LJIIJ;
    }

    public C0U07() {
        this(0L, 0L, 0.0f, 0.0f, 0.0f, 0L, 0L, 0.0f, 0.0f, 0.0f, 0);
    }

    public C0U07(long j, long j2, float f, float f2, float f3, long j3, long j4, float f4, float f5, float f6, int i) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = j3;
        this.LJI = j4;
        this.LJII = f4;
        this.LJIIIIZZ = f5;
        this.LJIIIZ = f6;
        this.LJIIJ = i;
    }
}
