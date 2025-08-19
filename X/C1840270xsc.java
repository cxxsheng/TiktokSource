package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.picker.LOCATION;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840270xsc {
    public final LOCATION LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Integer LJI;
    public final Integer LJII;

    public C1840270xsc() {
        this(null, null, false, false, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840270xsc)) {
            return false;
        }
        C1840270xsc c1840270xsc = (C1840270xsc) obj;
        return this.LIZ == c1840270xsc.LIZ && Intrinsics.areEqual(this.LIZIZ, c1840270xsc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1840270xsc.LIZJ) && this.LIZLLL == c1840270xsc.LIZLLL && this.LJ == c1840270xsc.LJ && this.LJFF == c1840270xsc.LJFF && Intrinsics.areEqual(this.LJI, c1840270xsc.LJI) && Intrinsics.areEqual(this.LJII, c1840270xsc.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (((((((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Integer num3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJII;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CellStyleConfig(avatarLc=");
        sb.append(this.LIZ);
        sb.append(", titleTextColor=");
        sb.append(this.LIZIZ);
        sb.append(", subTitleTextColor=");
        sb.append(this.LIZJ);
        sb.append(", subTitleDouble=");
        sb.append(this.LIZLLL);
        sb.append(", subTagIsTop=");
        sb.append(this.LJ);
        sb.append(", showDivider=");
        sb.append(this.LJFF);
        sb.append(", cellPaddingTB=");
        sb.append(this.LJI);
        sb.append(", minButtonWidth=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1840270xsc(LOCATION avatarLc, Integer num, boolean z, boolean z2, Integer num2, int i) {
        boolean z3;
        avatarLc = (i & 1) != 0 ? LOCATION.DEFAULT : avatarLc;
        num = (i & 4) != 0 ? null : num;
        z = (i & 8) != 0 ? false : z;
        if ((i & 16) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z2 = (i & 32) != 0 ? false : z2;
        num2 = (i & 64) != 0 ? null : num2;
        Intrinsics.checkNotNullParameter(avatarLc, "avatarLc");
        this.LIZ = avatarLc;
        this.LIZIZ = null;
        this.LIZJ = num;
        this.LIZLLL = z;
        this.LJ = z3;
        this.LJFF = z2;
        this.LJI = num2;
        this.LJII = null;
    }
}
