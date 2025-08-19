package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ulx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786180Ulx {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("main_thread_monitor_enable")
    public final boolean LIZIZ;

    @SerializedName("main_thread_monitor_threshold")
    public final long LIZJ;

    @SerializedName("cpu_monitor_enable")
    public final boolean LIZLLL;

    @SerializedName("cpu_monitor_interval")
    public final long LJ;

    @SerializedName("cpu_monitor_threshold")
    public final float LJFF;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C786180Ulx) {
            return CheckNpe.checkEqual(((C786180Ulx) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DistributorConfig:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final float LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public C786180Ulx() {
        this(false, false, 160L, false, 500L, 0.99f);
    }

    public C786180Ulx(boolean z, boolean z2, long j, boolean z3, long j2, float f) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = z3;
        this.LJ = j2;
        this.LJFF = f;
    }
}
