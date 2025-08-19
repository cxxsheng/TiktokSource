package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ECr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2281741ECr {
    public final float LIZ;
    public final float LIZIZ;
    public final int[] LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2281741ECr)) {
            return false;
        }
        C2281741ECr c2281741ECr = (C2281741ECr) obj;
        return Float.compare(this.LIZ, c2281741ECr.LIZ) == 0 && Float.compare(this.LIZIZ, c2281741ECr.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c2281741ECr.LIZJ) && this.LIZLLL == c2281741ECr.LIZLLL && this.LJ == c2281741ECr.LJ && this.LJFF == c2281741ECr.LJFF && this.LJI == c2281741ECr.LJI && this.LJII == c2281741ECr.LJII && this.LJIIIIZZ == c2281741ECr.LJIIIIZZ && this.LJIIIZ == c2281741ECr.LJIIIZ;
    }

    public final int hashCode() {
        return (((((((((((((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Arrays.hashCode(this.LIZJ)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomDot(defaultSize=");
        sb.append(this.LIZ);
        sb.append(", defaultSpacing=");
        sb.append(this.LIZIZ);
        sb.append(", styleableId=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", dotsSizeId=");
        sb.append(this.LIZLLL);
        sb.append(", dotsSpacingId=");
        sb.append(this.LJ);
        sb.append(", dotsColorId=");
        sb.append(this.LJFF);
        sb.append(", dotsCornerRadiusId=");
        sb.append(this.LJI);
        sb.append(", dotsClickableId=");
        sb.append(this.LJII);
        sb.append(", dotsStrokeColorId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", dotsStrokeWidthId=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2281741ECr(float f, float f2, int[] styleableId) {
        Intrinsics.checkNotNullParameter(styleableId, "styleableId");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = styleableId;
        this.LIZLLL = 1;
        this.LJ = 5;
        this.LJFF = 0;
        this.LJI = 4;
        this.LJII = 3;
        this.LJIIIIZZ = 6;
        this.LJIIIZ = 7;
    }
}
