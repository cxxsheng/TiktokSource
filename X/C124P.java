package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.124P, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C124P {

    @SerializedName("ahead_reentry_check")
    public boolean LIZ;

    @SerializedName("anti_reentry_check_duration")
    public long LIZIZ;

    @SerializedName("lock_ahead_act_orientation")
    public boolean LIZJ;

    @SerializedName("ahead_act_next_resume_finish")
    public boolean LIZLLL;

    @SerializedName("ahead_init_act_launch_timeout")
    public long LJ;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public C124P() {
        this(true, 5000L, true, true, 2000L);
    }

    public C124P(boolean z, long j, boolean z2, boolean z3, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = j2;
    }
}
