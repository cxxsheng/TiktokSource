package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* renamed from: X.0ZN8, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZN8 {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("crop_x")
    public int LIZ;

    @SerializedName("crop_y")
    public int LIZIZ;

    @SerializedName("crop_w")
    public int LIZJ;

    @SerializedName("crop_h")
    public int LIZLLL;

    @SerializedName("stride_w")
    public int LJ;

    @SerializedName("stride_h")
    public int LJFF;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.LIZLLL;
        if (i6 <= 0 || (i = this.LIZJ) <= 0 || (i2 = this.LJ) <= 0 || (i3 = this.LJFF) <= 0 || (i4 = this.LIZ) < 0 || i4 > i2 || (i5 = this.LIZIZ) < 0 || i5 > i3 || i > i2 || i6 > i3) {
            return false;
        }
        if (i6 >= i3 && i >= i2) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new int[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF});
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevCropSeiData{cropX=");
        sb.append(this.LIZ);
        sb.append(", cropY=");
        sb.append(this.LIZIZ);
        sb.append(", cropW=");
        sb.append(this.LIZJ);
        sb.append(", cropH=");
        sb.append(this.LIZLLL);
        sb.append(", strideW=");
        sb.append(this.LJ);
        sb.append(", strideH=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJII(int i) {
        this.LIZLLL = i;
    }

    public final void LJIIIIZZ(int i) {
        this.LIZJ = i;
    }

    public final void LJIIIZ(int i) {
        this.LIZ = i;
    }

    public final void LJIIJ(int i) {
        this.LIZIZ = i;
    }

    public final void LJIIJJI(int i) {
        this.LJFF = i;
    }

    public final void LJIIL(int i) {
        this.LJ = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0ZN8.class != obj.getClass()) {
            return false;
        }
        C0ZN8 c0zn8 = (C0ZN8) obj;
        if (this.LIZ == c0zn8.LIZ && this.LIZIZ == c0zn8.LIZIZ && this.LIZJ == c0zn8.LIZJ && this.LIZLLL == c0zn8.LIZLLL && this.LJ == c0zn8.LJ && this.LJFF == c0zn8.LJFF) {
            return true;
        }
        return false;
    }
}
