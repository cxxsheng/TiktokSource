package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0yYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866420yYn {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("max_memory_type")
    public int LIZIZ;

    @SerializedName("start_report_min")
    public int LIZJ;

    @SerializedName("interval_min")
    public int LIZLLL;

    @SerializedName("max_rig_times")
    public long LJ;

    @SerializedName("sample_rate")
    public float LJFF;

    public final void LJI() {
        this.LIZ = true;
    }

    public final void LJII() {
        this.LIZLLL = 5;
    }

    public final void LJIIIZ() {
        this.LIZJ = 0;
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final float LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final void LJIIIIZZ() {
        this.LJFF = 0.005f;
    }

    public C1866420yYn() {
        this(false, 0, 0, 0, 0L, 0.0f);
    }

    public C1866420yYn(boolean z, int i, int i2, int i3, long j, float f) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = j;
        this.LJFF = f;
    }
}
