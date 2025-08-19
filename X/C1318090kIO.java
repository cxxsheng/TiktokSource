package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kIO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318090kIO {

    @SerializedName("live_time_workday")
    public final long LIZ;

    @SerializedName("fatigue_value_workday")
    public final double LIZIZ;

    @SerializedName("live_time_weekend")
    public final long LIZJ;

    @SerializedName("fatigue_value_weekend")
    public final double LIZLLL;

    @SerializedName("time_range")
    public final long LJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1318090kIO) {
            return CheckNpe.checkEqual(((C1318090kIO) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseThresholdAddictionStrategy:%s,%s,%s,%s,%s", LIZJ());
    }

    public final double LIZ() {
        return this.LIZLLL;
    }

    public final double LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public C1318090kIO() {
        this(Long.MIN_VALUE, Double.MIN_VALUE, Long.MIN_VALUE, Double.MIN_VALUE, 5000500L);
    }

    public final boolean LJI() {
        if (this.LIZ == Long.MIN_VALUE || this.LIZIZ == Double.MIN_VALUE || this.LIZJ == Long.MIN_VALUE || this.LIZLLL == Double.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public C1318090kIO(long j, double d, long j2, double d2, long j3) {
        this.LIZ = j;
        this.LIZIZ = d;
        this.LIZJ = j2;
        this.LIZLLL = d2;
        this.LJ = j3;
    }
}
