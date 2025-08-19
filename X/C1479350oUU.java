package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0oUU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479350oUU {

    @SerializedName("top")
    public float LIZ;

    @SerializedName("left")
    public float LIZIZ;

    @SerializedName("right")
    public float LIZJ;

    @SerializedName("bottom")
    public float LIZLLL;

    @SerializedName("width")
    public float LJ;

    @SerializedName("height")
    public float LJFF;
    public transient long LJI;

    public final int hashCode() {
        return (((((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF);
    }

    public final float LIZIZ() {
        return this.LIZLLL;
    }

    public final float LIZJ() {
        return this.LJFF;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public final float LJ() {
        return this.LIZJ;
    }

    public final float LJFF() {
        return this.LIZ;
    }

    public final float LJI() {
        return this.LJ;
    }

    public C1479350oUU() {
        this(0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{top:(");
        sb.append(this.LIZ);
        sb.append("), left:(");
        sb.append(this.LIZIZ);
        sb.append("), right:(");
        sb.append(this.LIZJ);
        sb.append("), bottom:(");
        sb.append(this.LIZLLL);
        sb.append("), widthPercent:(");
        sb.append(this.LJ);
        sb.append("), heightPercent:(");
        sb.append(this.LJFF);
        sb.append(")}");
        return StringBuilderCache.release(sb);
    }

    public final void LJII(float f) {
        this.LIZLLL = f;
    }

    public final void LJIIIIZZ(float f) {
        this.LJFF = f;
    }

    public final void LJIIIZ(float f) {
        this.LIZIZ = f;
    }

    public final void LJIIJ(float f) {
        this.LIZJ = f;
    }

    public final void LJIIJJI(float f) {
        this.LIZ = f;
    }

    public final void LJIIL(float f) {
        this.LJ = f;
    }

    public static C1479350oUU LIZ(C1479350oUU c1479350oUU) {
        return new C1479350oUU(c1479350oUU.LIZ, c1479350oUU.LIZIZ, c1479350oUU.LIZJ, c1479350oUU.LIZLLL, c1479350oUU.LJ, c1479350oUU.LJFF);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1479340oUT)) {
            return false;
        }
        C1479340oUT c1479340oUT = (C1479340oUT) obj;
        if (this.LIZ != c1479340oUT.LJ() || this.LIZIZ != c1479340oUT.LIZJ() || this.LIZJ != c1479340oUT.LIZLLL() || this.LIZ != c1479340oUT.LJ() || this.LIZLLL != c1479340oUT.LIZ() || this.LJ != c1479340oUT.LJFF() || this.LJFF != c1479340oUT.LIZIZ()) {
            return false;
        }
        long j = this.LJI;
        c1479340oUT.getClass();
        if (j != 0) {
            return false;
        }
        return true;
    }

    public C1479350oUU(float f, float f2, float f3, float f4, float f5, float f6) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
    }
}
