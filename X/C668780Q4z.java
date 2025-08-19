package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Q4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668780Q4z {

    @SerializedName("top")
    public int LIZ;

    @SerializedName("left")
    public int LIZIZ;

    @SerializedName("bottom")
    public int LIZJ;

    @SerializedName("right")
    public int LIZLLL;

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final C668780Q4z LIZ() {
        C668780Q4z c668780Q4z = new C668780Q4z();
        c668780Q4z.LIZ = this.LIZ;
        c668780Q4z.LIZLLL = this.LIZLLL;
        c668780Q4z.LIZJ = this.LIZJ;
        c668780Q4z.LIZIZ = this.LIZIZ;
        return c668780Q4z;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZLLL);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void LJFF(int i) {
        this.LIZJ = i;
    }

    public final void LJI(int i) {
        this.LIZIZ = i;
    }

    public final void LJII(int i) {
        this.LIZLLL = i;
    }

    public final void LJIIIIZZ(int i) {
        this.LIZ = i;
    }
}
