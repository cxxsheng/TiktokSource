package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Q4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668730Q4u {

    @SerializedName("z")
    public int LIZ;

    @SerializedName("p")
    public int LIZIZ;

    @SerializedName("x")
    public double LIZJ;

    @SerializedName("y")
    public double LIZLLL;

    @SerializedName("w")
    public double LJ;

    @SerializedName("h")
    public double LJFF;

    public final double LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final double LIZLLL() {
        return this.LJ;
    }

    public final double LJ() {
        return this.LIZJ;
    }

    public final double LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public final C668730Q4u LIZ() {
        C668730Q4u c668730Q4u = new C668730Q4u();
        c668730Q4u.LIZ = this.LIZ;
        c668730Q4u.LIZIZ = this.LIZIZ;
        c668730Q4u.LIZJ = this.LIZJ;
        c668730Q4u.LIZLLL = this.LIZLLL;
        c668730Q4u.LJ = this.LJ;
        c668730Q4u.LJFF = this.LJFF;
        return c668730Q4u;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{zOrder = ");
        sb.append(this.LIZ);
        sb.append(", position = ");
        sb.append(this.LIZIZ);
        sb.append(", region = [");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZLLL);
        sb.append(", ");
        sb.append(this.LJ);
        sb.append(", ");
        sb.append(this.LJFF);
        sb.append("]}");
        return StringBuilderCache.release(sb);
    }

    public final void LJII(double d) {
        this.LJFF = d;
    }

    public final void LJIIIIZZ(int i) {
        this.LIZIZ = i;
    }

    public final void LJIIIZ(double d) {
        this.LJ = d;
    }

    public final void LJIIJ(double d) {
        this.LIZJ = d;
    }

    public final void LJIIJJI(double d) {
        this.LIZLLL = d;
    }

    public final void LJIIL(int i) {
        this.LIZ = i;
    }
}
