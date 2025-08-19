package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17Ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21039717Ey {

    @SerializedName("left")
    public int LIZ;

    @SerializedName("left_ratio")
    public float LIZIZ;

    @SerializedName("top")
    public int LIZJ;

    @SerializedName("top_ratio")
    public float LIZLLL;

    @SerializedName("right")
    public int LJ;

    @SerializedName("right_ratio")
    public float LJFF;

    @SerializedName("bottom")
    public int LJI;

    @SerializedName("bottom_ratio")
    public float LJII;

    public final int LIZ() {
        return this.LJI;
    }

    public final float LIZIZ() {
        return this.LJII;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final float LJFF() {
        return this.LJFF;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public final float LJII() {
        return this.LIZLLL;
    }

    public final void LJIIJJI() {
        this.LIZJ = 134;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIContainer={left=");
        sb.append(this.LIZ);
        sb.append(",leftRatio=");
        sb.append(this.LIZIZ);
        sb.append(",top=");
        sb.append(this.LIZJ);
        sb.append(",topRatio=");
        sb.append(this.LIZLLL);
        sb.append(",right=");
        sb.append(this.LJ);
        sb.append("rightRatio=");
        sb.append(this.LJFF);
        sb.append("bottom=");
        sb.append(this.LJI);
        sb.append("bottomRatio=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIIZZ(float f) {
        this.LJII = f;
    }

    public final void LJIIIZ(float f) {
        this.LIZIZ = f;
    }

    public final void LJIIJ(float f) {
        this.LJFF = f;
    }

    public final void LJIIL(float f) {
        this.LIZLLL = f;
    }
}
