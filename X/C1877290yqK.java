package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877290yqK {
    public final boolean LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final String LJFF;
    public final C1877270yqI LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1877290yqK)) {
            return false;
        }
        C1877290yqK c1877290yqK = (C1877290yqK) obj;
        return this.LIZ == c1877290yqK.LIZ && this.LIZIZ == c1877290yqK.LIZIZ && Float.compare(this.LIZJ, c1877290yqK.LIZJ) == 0 && Float.compare(this.LIZLLL, c1877290yqK.LIZLLL) == 0 && Float.compare(this.LJ, c1877290yqK.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c1877290yqK.LJFF) && Intrinsics.areEqual(this.LJI, c1877290yqK.LJI);
    }

    public final int hashCode() {
        int iFloatToIntBits = (((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        String str = this.LJFF;
        int iHashCode = (iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31;
        C1877270yqI c1877270yqI = this.LJI;
        return iHashCode + (c1877270yqI != null ? c1877270yqI.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorRingUIState(visible=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", circleStrokeWidth=");
        sb.append(this.LIZJ);
        sb.append(", startAngle=");
        sb.append(this.LIZLLL);
        sb.append(", sweepAngle=");
        sb.append(this.LJ);
        sb.append(", lottieAnim=");
        sb.append(this.LJFF);
        sb.append(", shaderConfig=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        if (this.LIZ) {
            if ((this.LIZIZ != 0 || this.LJI != null) && this.LIZJ > 0.0f) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1877290yqK(boolean z, int i, float f, float f2, float f3, String str, C1877270yqI c1877270yqI, int i2) {
        f2 = (i2 & 8) != 0 ? 0.0f : f2;
        f3 = (i2 & 16) != 0 ? 360.0f : f3;
        str = (i2 & 32) != 0 ? null : str;
        c1877270yqI = (i2 & 64) != 0 ? null : c1877270yqI;
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = str;
        this.LJI = c1877270yqI;
    }
}
