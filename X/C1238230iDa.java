package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0iDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238230iDa {

    @SerializedName("strategy")
    public int LIZ;

    @SerializedName("degrade_strategy")
    public int LIZIZ;

    @SerializedName("second_phase_delay")
    public long LIZJ;

    @SerializedName("recommend_delay")
    public long LIZLLL;

    @SerializedName("first_frame_delay")
    public long LJ;

    @SerializedName("foreground_config")
    public int LJFF;

    @SerializedName("focus_delay")
    public long LJI;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public C1238230iDa() {
        this(0, 0, 0L, 0L, 0L, 0, 0L);
    }

    public C1238230iDa(int i, int i2, long j, long j2, long j3, int i3, long j4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = i3;
        this.LJI = j4;
    }
}
