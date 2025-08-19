package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0X8A, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8A {

    @SerializedName("show_count")
    public final long LIZ;

    @SerializedName("require_user_click")
    public final long LIZIZ;

    @SerializedName("time_period")
    public final long LIZJ;

    @SerializedName("show_count_frequency")
    public final long LIZLLL;

    @SerializedName("time_period_frequency")
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0X8A) {
            return CheckNpe.checkEqual(((C0X8A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuideExitRules:%s,%s,%s,%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public C0X8A() {
        this(0L, 0L, 0L, 0L, 0L);
    }

    public final long LJI() {
        long j = 60;
        return this.LJ * 24 * j * j * 1000;
    }

    public final long LJII() {
        long j = 60;
        return this.LIZJ * 24 * j * j * 1000;
    }

    public C0X8A(long j, long j2, long j3, long j4, long j5) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
    }
}
