package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0oUT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479340oUT {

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

    public final int hashCode() {
        return (((((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF);
    }

    public final float LIZ() {
        return this.LIZLLL;
    }

    public final float LIZIZ() {
        return this.LJFF;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public final float LJ() {
        return this.LIZ;
    }

    public final float LJFF() {
        return this.LJ;
    }

    public C1479340oUT() {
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

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1479340oUT)) {
            return false;
        }
        float f = this.LIZ;
        C1479340oUT c1479340oUT = (C1479340oUT) obj;
        float f2 = c1479340oUT.LIZ;
        if (f != f2 || this.LIZIZ != c1479340oUT.LIZIZ || this.LIZJ != c1479340oUT.LIZJ || f != f2 || this.LIZLLL != c1479340oUT.LIZLLL || this.LJ != c1479340oUT.LJ || this.LJFF != c1479340oUT.LJFF) {
            return false;
        }
        c1479340oUT.getClass();
        return true;
    }

    public C1479340oUT(float f, float f2, float f3, float f4, float f5, float f6) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
    }
}
