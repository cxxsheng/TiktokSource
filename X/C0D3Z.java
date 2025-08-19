package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0D3Z, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D3Z {

    @SerializedName("enable_opt")
    public final boolean LIZ;

    @SerializedName("enable_opt_main_thread")
    public final boolean LIZIZ;

    @SerializedName("enable_delay_on_stop")
    public final boolean LIZJ;

    @SerializedName("end_task_delay_duration")
    public final long LIZLLL;

    @SerializedName("enable_opt_v2")
    public final boolean LJ;

    @SerializedName("enable_opt_launch_state")
    public final Boolean LJFF;

    @SerializedName("enable_opt_launch_frame")
    public final Boolean LJI;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LJI;
    }

    public final Boolean LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LIZLLL;
    }

    public C0D3Z() {
        this(false, false, false, 300L, false, null, null);
    }

    public C0D3Z(boolean z, boolean z2, boolean z3, long j, boolean z4, Boolean bool, Boolean bool2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = z4;
        this.LJFF = bool;
        this.LJI = bool2;
    }
}
