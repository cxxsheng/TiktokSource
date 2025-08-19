package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600090NYu {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public Drawable LJI = null;
    public Drawable LJII = null;
    public final Integer LJIIIIZZ = null;
    public final Integer LJIIIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C600090NYu)) {
            return false;
        }
        C600090NYu c600090NYu = (C600090NYu) obj;
        return this.LIZ == c600090NYu.LIZ && this.LIZIZ == c600090NYu.LIZIZ && this.LIZJ == c600090NYu.LIZJ && this.LIZLLL == c600090NYu.LIZLLL && Intrinsics.areEqual(this.LJ, c600090NYu.LJ) && Intrinsics.areEqual(this.LJFF, c600090NYu.LJFF) && Intrinsics.areEqual(this.LJI, c600090NYu.LJI) && Intrinsics.areEqual(this.LJII, c600090NYu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c600090NYu.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c600090NYu.LJIIIZ);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Integer num = this.LJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Drawable drawable = this.LJI;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.LJII;
        int iHashCode4 = (iHashCode3 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Integer num3 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIIIZ;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GradientColorConfig(fullyExpandBackgroundColor=");
        sb.append(this.LIZ);
        sb.append(", fullyCollapseBackgroundColor=");
        sb.append(this.LIZIZ);
        sb.append(", fullyExpandTextColor=");
        sb.append(this.LIZJ);
        sb.append(", fullyCollapseTextColor=");
        sb.append(this.LIZLLL);
        sb.append(", fullyExpandSearchTextColor=");
        sb.append(this.LJ);
        sb.append(", fullyCollapseSearchTextColor=");
        sb.append(this.LJFF);
        sb.append(", fullyExpandSearchBtnBgDrawable=");
        sb.append(this.LJI);
        sb.append(", fullyCollapseSearchBtnBgDrawable=");
        sb.append(this.LJII);
        sb.append(", fullyExpandSearchIconColor=");
        sb.append(this.LJIIIIZZ);
        sb.append(", fullyCollapseSearchIconColor=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C600090NYu(int i, int i2, int i3, int i4, Integer num, Integer num2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = num;
        this.LJFF = num2;
    }
}
