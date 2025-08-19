package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m1Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384540m1Z {
    public final int LIZ = 23;
    public final float LIZIZ = 0.7826087f;
    public final float LIZJ;
    public final Drawable LIZLLL;
    public final Drawable LJ;
    public final Typeface LJFF;
    public final int LJI;
    public final int[] LJII;
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1384540m1Z)) {
            return false;
        }
        C1384540m1Z c1384540m1Z = (C1384540m1Z) obj;
        return this.LIZ == c1384540m1Z.LIZ && Float.compare(this.LIZIZ, c1384540m1Z.LIZIZ) == 0 && Float.compare(this.LIZJ, c1384540m1Z.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c1384540m1Z.LIZLLL) && Intrinsics.areEqual(this.LJ, c1384540m1Z.LJ) && Intrinsics.areEqual(this.LJFF, c1384540m1Z.LJFF) && this.LJI == c1384540m1Z.LJI && Intrinsics.areEqual(this.LJII, c1384540m1Z.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1384540m1Z.LJIIIIZZ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((this.LIZ * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        Drawable drawable = this.LIZLLL;
        int iHashCode = (iFloatToIntBits + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.LJ;
        int iHashCode2 = (iHashCode + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Typeface typeface = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (typeface == null ? 0 : typeface.hashCode())) * 31) + this.LJI) * 31;
        int[] iArr = this.LJII;
        int iHashCode4 = (iHashCode3 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        Integer num = this.LJIIIIZZ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerExtraStyle(textSize=");
        sb.append(this.LIZ);
        sb.append(", iconToTextSizeRatio=");
        sb.append(this.LIZIZ);
        sb.append(", iconHeightToWidth=");
        sb.append(this.LIZJ);
        sb.append(", iconDrawable=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundDrawable=");
        sb.append(this.LJ);
        sb.append(", textTypeface=");
        sb.append(this.LJFF);
        sb.append(", textStyle=");
        sb.append(this.LJI);
        sb.append(", textShaderColors=");
        sb.append(Arrays.toString(this.LJII));
        sb.append(", textColor=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1384540m1Z(float f, Drawable drawable, Drawable drawable2, Typeface typeface, int i, int[] iArr, Integer num) {
        this.LIZJ = f;
        this.LIZLLL = drawable;
        this.LJ = drawable2;
        this.LJFF = typeface;
        this.LJI = i;
        this.LJII = iArr;
        this.LJIIIIZZ = num;
    }
}
