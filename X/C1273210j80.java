package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0j80, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273210j80 {

    @SerializedName("dump_stack_interval")
    public final long LIZ;

    @SerializedName("dump_stack_max_count")
    public final int LIZIZ;

    @SerializedName("max_activity_create_to_focus_time_limit")
    public final long LIZJ;

    @SerializedName("max_application_time_limit")
    public final long LIZLLL;

    @SerializedName("min_binder_time_cost")
    public final long LJ;

    @SerializedName("min_lock_time_cost")
    public final long LJFF;

    public final Object[] LJI() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1273210j80) {
            return CheckNpe.checkEqual(((C1273210j80) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlowLaunchConfig:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final long LJFF() {
        return this.LJFF;
    }

    public C1273210j80() {
        this(100L, 5, 4000L, PageSessionHandleDelay.DEFAULT, 1L, 2L);
    }

    public C1273210j80(long j, int i, long j2, long j3, long j4, long j5) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = j5;
    }
}
