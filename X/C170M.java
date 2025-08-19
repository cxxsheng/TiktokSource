package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.170M, reason: invalid class name */
/* loaded from: classes39.dex */
public class C170M {

    @SerializedName("x")
    public float LIZ;

    @SerializedName("y")
    public float LIZIZ;

    @SerializedName("w")
    public float LIZJ;

    @SerializedName("h")
    public float LIZLLL;

    @SerializedName("p")
    public int LJ;

    @SerializedName("z_order")
    public int LJFF;

    @SerializedName("type")
    public int LJI;

    @SerializedName("visible")
    public boolean LJII = true;

    public final void LJIIJJI() {
        this.LJII = false;
    }

    public final void LJIILL() {
        this.LJFF = 1;
    }

    public final float LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final boolean LIZLLL() {
        return this.LJII;
    }

    public final float LJ() {
        return this.LIZJ;
    }

    public final float LJFF() {
        return this.LIZ;
    }

    public final float LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasePosition(x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", w=");
        sb.append(this.LIZJ);
        sb.append(", h=");
        sb.append(this.LIZLLL);
        sb.append(", position=");
        sb.append(this.LJ);
        sb.append(", zOrder=");
        sb.append(this.LJFF);
        sb.append(", visible=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIIZZ(float f) {
        this.LIZLLL = f;
    }

    public final void LJIIIZ(int i) {
        this.LJ = i;
    }

    public final void LJIIJ(int i) {
        this.LJI = i;
    }

    public final void LJIIL(float f) {
        this.LIZJ = f;
    }

    public final void LJIILIIL(float f) {
        this.LIZ = f;
    }

    public final void LJIILJJIL(float f) {
        this.LIZIZ = f;
    }
}
