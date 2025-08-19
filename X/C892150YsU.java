package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0YsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892150YsU {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("click_recommend_enable")
    public final boolean LIZIZ;

    @SerializedName("play_time_recommend_enable")
    public final boolean LIZJ;

    @SerializedName("recommend_play_time_mils")
    public final long LIZLLL;

    @SerializedName("recommend_play_time_percent")
    public final int LJ;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJ;
    }

    public C892150YsU() {
        this(false, false, false, -1L, -1);
    }

    public C892150YsU(boolean z, boolean z2, boolean z3, long j, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = i;
    }
}
