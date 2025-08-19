package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ZZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906060ZZp {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("hurry_speed")
    public final float LIZIZ;

    @SerializedName("hurry_time")
    public final int LIZJ;

    @SerializedName("slow_speed")
    public final float LIZLLL;

    @SerializedName("slow_time")
    public final int LJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJ;
    }

    public C906060ZZp() {
        this(true, 1.1f, 7, 0.9f, 3);
    }

    public C906060ZZp(boolean z, float f, int i, float f2, int i2) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = i;
        this.LIZLLL = f2;
        this.LJ = i2;
    }
}
