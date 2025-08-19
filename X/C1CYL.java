package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CYL, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYL {

    @SerializedName("first_delay_time")
    public final long LIZ;

    @SerializedName("running_time_window")
    public final long LIZIZ;

    @SerializedName("between_time_window")
    public final long LIZJ;

    @SerializedName("max_interval_time")
    public final long LIZLLL;

    @SerializedName("min_interval_time")
    public final long LJ;

    @SerializedName("static_interval_time")
    public final long LJFF;

    @SerializedName("delay_spread_type")
    public final int LJI;

    @SerializedName("enable_feedbind_first")
    public final boolean LJII;

    public final Object[] LJI() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYL) {
            return CheckNpe.checkEqual(((C1CYL) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DelaySpreadExpConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public final long LJII() {
        return this.LIZIZ;
    }

    public final long LJIIIIZZ() {
        return this.LJFF;
    }

    public C1CYL() {
        this(1000L, 30L, 50L, 100L, 30L, 1000L, 1, false);
    }

    public C1CYL(long j, long j2, long j3, long j4, long j5, long j6, int i, boolean z) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = j6;
        this.LJI = i;
        this.LJII = z;
    }
}
