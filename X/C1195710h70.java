package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0h70, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195710h70 {

    @SerializedName("xmin")
    public float LIZ;

    @SerializedName("ymin")
    public float LIZIZ;

    @SerializedName("xmax")
    public float LIZJ;

    @SerializedName("ymax")
    public float LIZLLL;

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZLLL;
    }

    public final float LJ() {
        return this.LIZIZ;
    }

    public final RectF LJIIIZ() {
        return new RectF(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public final C1195710h70 LIZ() {
        C1195710h70 c1195710h70 = new C1195710h70();
        c1195710h70.LIZ = this.LIZ;
        c1195710h70.LIZIZ = this.LIZIZ;
        c1195710h70.LIZJ = this.LIZJ;
        c1195710h70.LIZLLL = this.LIZLLL;
        return c1195710h70;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BoxDetection(xmin=");
        sb.append(this.LIZ);
        sb.append(", ymin=");
        sb.append(this.LIZIZ);
        sb.append(", xmax=");
        sb.append(this.LIZJ);
        sb.append(", ymax=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJFF(float f) {
        this.LIZJ = f;
    }

    public final void LJI(float f) {
        this.LIZ = f;
    }

    public final void LJII(float f) {
        this.LIZLLL = f;
    }

    public final void LJIIIIZZ(float f) {
        this.LIZIZ = f;
    }
}
