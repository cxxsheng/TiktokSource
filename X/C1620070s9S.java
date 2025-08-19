package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0s9S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620070s9S {

    @SerializedName("multiply_num")
    public double LJFF;

    @SerializedName("exponent_num")
    public double LJI;

    @SerializedName("p_min")
    public double LJIIIIZZ;

    @SerializedName("factor")
    public String LIZ = "";

    @SerializedName("mapping_type")
    public String LIZIZ = "";

    @SerializedName("expression")
    public String LIZJ = "";

    @SerializedName("is_multiply")
    public boolean LIZLLL = true;

    @SerializedName("plus_num")
    public double LJ = 1.0d;

    @SerializedName("p_max")
    public double LJII = 1.0d;

    public final double LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final double LJ() {
        return this.LJFF;
    }

    public final double LJFF() {
        return this.LJII;
    }

    public final double LJI() {
        return this.LJIIIIZZ;
    }

    public final double LJII() {
        return this.LJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormulaRule(factor='");
        sb.append(this.LIZ);
        sb.append("', mappingType='");
        sb.append(this.LIZIZ);
        sb.append("', expression='");
        sb.append(this.LIZJ);
        sb.append("', isMultiply=");
        sb.append(this.LIZLLL);
        sb.append(", plusNum=");
        sb.append(this.LJ);
        sb.append(", multiplyNum=");
        sb.append(this.LJFF);
        sb.append(", exponentNum=");
        sb.append(this.LJI);
        sb.append(", pMax=");
        sb.append(this.LJII);
        sb.append(", pMin=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
