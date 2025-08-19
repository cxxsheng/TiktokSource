package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0rk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604300rk1 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("continue_duration")
    public final long LIZIZ;

    @SerializedName("high_level_enter_anim_interval")
    public final long LIZJ;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public C1604300rk1() {
        this(false, 5000L, 500L);
    }

    public C1604300rk1(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
