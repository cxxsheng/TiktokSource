package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.SheetAnimate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839570xrU {
    public final SheetAnimate LIZ;
    public Integer LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final boolean LJFF;
    public boolean LJI;
    public boolean LJII;

    public C1839570xrU() {
        this(null, null, false, false, false, false, false, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1839570xrU)) {
            return false;
        }
        C1839570xrU c1839570xrU = (C1839570xrU) obj;
        return this.LIZ == c1839570xrU.LIZ && Intrinsics.areEqual(this.LIZIZ, c1839570xrU.LIZIZ) && this.LIZJ == c1839570xrU.LIZJ && this.LIZLLL == c1839570xrU.LIZLLL && this.LJ == c1839570xrU.LJ && this.LJFF == c1839570xrU.LJFF && this.LJI == c1839570xrU.LJI && this.LJII == c1839570xrU.LJII;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        return ((((((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SheetStyle(animateStyle=");
        sb.append(this.LIZ);
        sb.append(", fragmentInitHeightPx=");
        sb.append(this.LIZIZ);
        sb.append(", expandOnce=");
        sb.append(this.LIZJ);
        sb.append(", forceLight=");
        sb.append(this.LIZLLL);
        sb.append(", isSupportLargeMode=");
        sb.append(this.LJ);
        sb.append(", clearWhenSelect=");
        sb.append(this.LJFF);
        sb.append(", clearWhenSelectAndKeepFocus=");
        sb.append(this.LJI);
        sb.append(", allowExpand=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1839570xrU(SheetAnimate animateStyle, Integer num, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        animateStyle = (i & 1) != 0 ? SheetAnimate.BottomInOut : animateStyle;
        num = (i & 2) != 0 ? Integer.valueOf(C1840650xtE.LIZ) : num;
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        z3 = (i & 16) != 0 ? false : z3;
        z4 = (i & 32) != 0 ? false : z4;
        z5 = (i & 128) != 0 ? true : z5;
        Intrinsics.checkNotNullParameter(animateStyle, "animateStyle");
        this.LIZ = animateStyle;
        this.LIZIZ = num;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = false;
        this.LJII = z5;
    }
}
