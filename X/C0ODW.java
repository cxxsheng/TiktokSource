package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ODW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ODW {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final float LJI;
    public final float LJII;
    public final int[] LJIIIIZZ;
    public final int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ODW)) {
            return false;
        }
        C0ODW c0odw = (C0ODW) obj;
        return this.LIZ == c0odw.LIZ && this.LIZIZ == c0odw.LIZIZ && this.LIZJ == c0odw.LIZJ && this.LIZLLL == c0odw.LIZLLL && this.LJ == c0odw.LJ && this.LJFF == c0odw.LJFF && Float.compare(this.LJI, c0odw.LJI) == 0 && Float.compare(this.LJII, c0odw.LJII) == 0 && Intrinsics.areEqual(this.LJIIIIZZ, c0odw.LJIIIIZZ) && this.LJIIIZ == c0odw.LJIIIZ;
    }

    public final int hashCode() {
        return (((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + Float.floatToIntBits(this.LJI)) * 31) + Float.floatToIntBits(this.LJII)) * 31) + Arrays.hashCode(this.LJIIIIZZ)) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SectionInfo(startIndex=");
        sb.append(this.LIZ);
        sb.append(", endIndex=");
        sb.append(this.LIZIZ);
        sb.append(", startMarginPx=");
        sb.append(this.LIZJ);
        sb.append(", endMarginPx=");
        sb.append(this.LIZLLL);
        sb.append(", startPaddingPx=");
        sb.append(this.LJ);
        sb.append(", endPaddingPx=");
        sb.append(this.LJFF);
        sb.append(", cornerRadius=");
        sb.append(this.LJI);
        sb.append(", strokeWidth=");
        sb.append(this.LJII);
        sb.append(", gradientColors=");
        sb.append(Arrays.toString(this.LJIIIIZZ));
        sb.append(", backgroundColor=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ODW(float f, float f2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int[] gradientColors) {
        Intrinsics.checkNotNullParameter(gradientColors, "gradientColors");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = f;
        this.LJII = f2;
        this.LJIIIIZZ = gradientColors;
        this.LJIIIZ = i7;
    }
}
