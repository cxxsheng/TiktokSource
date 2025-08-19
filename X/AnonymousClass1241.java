package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1241, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1241 {

    @SerializedName("enable_fluency_monitor")
    public final boolean LIZ;

    @SerializedName("enable_memory_delta_monitor")
    public final boolean LIZIZ;

    @SerializedName("enable_power_monitor")
    public final boolean LIZJ;

    @SerializedName("memory_delta_report_delay")
    public final long LIZLLL;

    @SerializedName("enable_live_monitor")
    public final boolean LJ;

    @SerializedName("enable_live_delta_monitor")
    public final boolean LJFF;

    @SerializedName("live_performance_delta_collect_interval")
    public final long LJI;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1241) {
            return CheckNpe.checkEqual(((AnonymousClass1241) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloudGamePerformanceMonitorConfig:%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LJI;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public AnonymousClass1241() {
        this(false, false, false, 300L, false, false, 16000L);
    }

    public AnonymousClass1241(boolean z, boolean z2, boolean z3, long j, boolean z4, boolean z5, long j2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = j2;
    }
}
