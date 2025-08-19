package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13FE, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FE {
    public static final C13FE LJIIIIZZ = new C13FE(false, 0, false, false, 45.0f, 15, 45.0f, 15);

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("device_score_type")
    public final int LIZIZ;

    @SerializedName("high_device_enable")
    public final boolean LIZJ;

    @SerializedName("low_device_enable")
    public final boolean LIZLLL;

    @SerializedName("high_device_score_threshold")
    public final float LJ;

    @SerializedName("high_device_run_period")
    public final long LJFF;

    @SerializedName("low_device_score_threshold")
    public final float LJI;

    @SerializedName("low_device_run_period")
    public final long LJII;

    public final Object[] LJIIIIZZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Long.valueOf(this.LJFF), Float.valueOf(this.LJI), Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13FE) {
            return CheckNpe.checkEqual(((C13FE) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedPitayaReRankRunPeriodConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final float LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public final long LJI() {
        return this.LJII;
    }

    public final float LJII() {
        return this.LJI;
    }

    public C13FE() {
        this(false, 0, false, false, 45.0f, 15L, 45.0f, 15L);
    }

    public C13FE(boolean z, int i, boolean z2, boolean z3, float f, long j, float f2, long j2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = f;
        this.LJFF = j;
        this.LJI = f2;
        this.LJII = j2;
    }
}
