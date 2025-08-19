package X;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ylv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874560ylv {
    public static final C1873010yjQ LJFF = new C1873010yjQ();
    public final double LIZ;
    public final int[] LIZIZ;
    public final float[] LIZJ;
    public final Paint LIZLLL;
    public C1874570ylw LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1874560ylv)) {
            return false;
        }
        C1874560ylv c1874560ylv = (C1874560ylv) obj;
        return Double.compare(this.LIZ, c1874560ylv.LIZ) == 0 && Intrinsics.areEqual(this.LIZIZ, c1874560ylv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1874560ylv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1874560ylv.LIZLLL) && Intrinsics.areEqual(this.LJ, c1874560ylv.LJ);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZ);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        int[] iArr = this.LIZIZ;
        int iHashCode = (i + (iArr != null ? Arrays.hashCode(iArr) : 0)) * 31;
        float[] fArr = this.LIZJ;
        int iHashCode2 = (iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31;
        Paint paint = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (paint != null ? paint.hashCode() : 0)) * 31;
        C1874570ylw c1874570ylw = this.LJ;
        return iHashCode3 + (c1874570ylw != null ? c1874570ylw.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LineaGradientDrawer(angle=");
        sb.append(this.LIZ);
        sb.append(", colorList=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", offset=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", paint=");
        sb.append(this.LIZLLL);
        sb.append(", cacheData=");
        sb.append(this.LJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final LinearGradient LIZ(double d, double d2) {
        C1874570ylw c1874570ylw = this.LJ;
        if (c1874570ylw != null && c1874570ylw.LIZIZ == d && c1874570ylw.LIZJ == d2) {
            return c1874570ylw.LIZ;
        }
        double radians = Math.toRadians((-this.LIZ) + 90);
        double d3 = 2;
        double d4 = d / d3;
        double d5 = d2 / d3;
        double d6 = -d4;
        double[] dArr = {((Math.cos(radians) * d6) - (Math.sin(radians) * d5)) + d4, (-((d6 * Math.sin(radians)) + (Math.cos(radians) * d5))) + d5, ((Math.cos(radians) * d4) - (Math.sin(radians) * d5)) + d4, (-((Math.sin(radians) * d4) + (Math.cos(radians) * d5))) + d5};
        LinearGradient linearGradient = new LinearGradient((float) dArr[0], (float) dArr[1], (float) dArr[2], (float) dArr[3], this.LIZIZ, this.LIZJ, Shader.TileMode.CLAMP);
        this.LJ = new C1874570ylw(linearGradient, d, d2);
        return linearGradient;
    }

    public C1874560ylv(double d, int[] colorList, float[] offset) {
        Paint paint = new Paint();
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.LIZ = d;
        this.LIZIZ = colorList;
        this.LIZJ = offset;
        this.LIZLLL = paint;
        this.LJ = null;
    }
}
