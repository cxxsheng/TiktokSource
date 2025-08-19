package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852410XPg {
    public final int LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;
    public final C853280XSp LIZLLL;
    public final int LJ;
    public final Integer LJFF;
    public final C1021060cZJ LJI;
    public final Function1<Integer, Unit> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C852410XPg)) {
            return false;
        }
        C852410XPg c852410XPg = (C852410XPg) obj;
        return this.LIZ == c852410XPg.LIZ && Intrinsics.areEqual(this.LIZIZ, c852410XPg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c852410XPg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c852410XPg.LIZLLL) && this.LJ == c852410XPg.LJ && Intrinsics.areEqual(this.LJFF, c852410XPg.LJFF) && Intrinsics.areEqual(this.LJI, c852410XPg.LJI) && Intrinsics.areEqual(this.LJII, c852410XPg.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode = (((i + (bool == null ? 0 : bool.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        C853280XSp c853280XSp = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (c853280XSp == null ? 0 : c853280XSp.hashCode())) * 31) + this.LJ) * 31;
        Integer num = this.LJFF;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C1021060cZJ c1021060cZJ = this.LJI;
        int iHashCode4 = (iHashCode3 + (c1021060cZJ == null ? 0 : c1021060cZJ.hashCode())) * 31;
        Function1<Integer, Unit> function1 = this.LJII;
        return iHashCode4 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarRefreshDotInfo(tipType=");
        sb.append(this.LIZ);
        sb.append(", isHide=");
        sb.append(this.LIZIZ);
        sb.append(", fromBizId=");
        sb.append(this.LIZJ);
        sb.append(", guideComponentParams=");
        sb.append(this.LIZLLL);
        sb.append(", originTipType=");
        sb.append(this.LJ);
        sb.append(", cause=");
        sb.append(this.LJFF);
        sb.append(", msgReachEntity=");
        sb.append(this.LJI);
        sb.append(", showBadgeCallback=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        int i = this.LJ;
        int i2 = this.LIZ;
        if (i != i2 && i2 == 1) {
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C852410XPg(int i, Boolean bool, String fromBizId, C853280XSp c853280XSp, int i2, Integer num, C1021060cZJ c1021060cZJ, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(fromBizId, "fromBizId");
        this.LIZ = i;
        this.LIZIZ = bool;
        this.LIZJ = fromBizId;
        this.LIZLLL = c853280XSp;
        this.LJ = i2;
        this.LJFF = num;
        this.LJI = c1021060cZJ;
        this.LJII = function1;
    }
}
