package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057940dWn {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final float LJI;
    public final float LJII;
    public final Drawable LJIIIIZZ;
    public final ImageView.ScaleType LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1057940dWn)) {
            return false;
        }
        C1057940dWn c1057940dWn = (C1057940dWn) obj;
        return this.LIZ == c1057940dWn.LIZ && this.LIZIZ == c1057940dWn.LIZIZ && Float.compare(this.LIZJ, c1057940dWn.LIZJ) == 0 && Float.compare(this.LIZLLL, c1057940dWn.LIZLLL) == 0 && this.LJ == c1057940dWn.LJ && this.LJFF == c1057940dWn.LJFF && Float.compare(this.LJI, c1057940dWn.LJI) == 0 && Float.compare(this.LJII, c1057940dWn.LJII) == 0 && Intrinsics.areEqual(this.LJIIIIZZ, c1057940dWn.LJIIIIZZ) && this.LJIIIZ == c1057940dWn.LJIIIZ;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ) * 31) + this.LJFF) * 31) + Float.floatToIntBits(this.LJI)) * 31) + Float.floatToIntBits(this.LJII)) * 31;
        Drawable drawable = this.LJIIIIZZ;
        int iHashCode = (iFloatToIntBits + (drawable == null ? 0 : drawable.hashCode())) * 31;
        ImageView.ScaleType scaleType = this.LJIIIZ;
        return iHashCode + (scaleType != null ? scaleType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchIconLocationData(flWidth=");
        sb.append(this.LIZ);
        sb.append(", flHeight=");
        sb.append(this.LIZIZ);
        sb.append(", flX=");
        sb.append(this.LIZJ);
        sb.append(", flY=");
        sb.append(this.LIZLLL);
        sb.append(", iconWidth=");
        sb.append(this.LJ);
        sb.append(", iconHeight=");
        sb.append(this.LJFF);
        sb.append(", iconX=");
        sb.append(this.LJI);
        sb.append(", iconY=");
        sb.append(this.LJII);
        sb.append(", iconDrawable=");
        sb.append(this.LJIIIIZZ);
        sb.append(", iconScaleType=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1057940dWn(int i, int i2, float f, float f2, int i3, int i4, float f3, float f4, Drawable drawable, ImageView.ScaleType scaleType) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = f3;
        this.LJII = f4;
        this.LJIIIIZZ = drawable;
        this.LJIIIZ = scaleType;
    }
}
