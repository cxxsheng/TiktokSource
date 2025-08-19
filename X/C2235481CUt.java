package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2235481CUt {
    public final String LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final Drawable LJI;
    public final Drawable LJII;
    public final Typeface LJIIIIZZ;
    public final boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2235481CUt)) {
            return false;
        }
        C2235481CUt c2235481CUt = (C2235481CUt) obj;
        return Intrinsics.areEqual(this.LIZ, c2235481CUt.LIZ) && Float.compare(this.LIZIZ, c2235481CUt.LIZIZ) == 0 && this.LIZJ == c2235481CUt.LIZJ && this.LIZLLL == c2235481CUt.LIZLLL && this.LJ == c2235481CUt.LJ && this.LJFF == c2235481CUt.LJFF && Intrinsics.areEqual(this.LJI, c2235481CUt.LJI) && Intrinsics.areEqual(this.LJII, c2235481CUt.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2235481CUt.LJIIIIZZ) && this.LJIIIZ == c2235481CUt.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31;
        Drawable drawable = this.LJII;
        return ((((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileRankLabelConfig(content=");
        sb.append(this.LIZ);
        sb.append(", textSize=");
        sb.append(this.LIZIZ);
        sb.append(", textColorStart=");
        sb.append(this.LIZJ);
        sb.append(", textColorEnd=");
        sb.append(this.LIZLLL);
        sb.append(", bgColorStart=");
        sb.append(this.LJ);
        sb.append(", bgColorEnd=");
        sb.append(this.LJFF);
        sb.append(", icon=");
        sb.append(this.LJI);
        sb.append(", endIcon=");
        sb.append(this.LJII);
        sb.append(", typeface=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isBold=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2235481CUt(String content, float f, int i, int i2, int i3, int i4, Drawable icon, Drawable drawable, Typeface typeface) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        this.LIZ = content;
        this.LIZIZ = f;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = icon;
        this.LJII = drawable;
        this.LJIIIIZZ = typeface;
        this.LJIIIZ = true;
    }
}
