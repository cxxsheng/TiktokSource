package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m10, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384190m10 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Long LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1384190m10)) {
            return false;
        }
        C1384190m10 c1384190m10 = (C1384190m10) obj;
        return Intrinsics.areEqual(this.LIZ, c1384190m10.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1384190m10.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1384190m10.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1384190m10.LIZLLL) && Intrinsics.areEqual(this.LJ, c1384190m10.LJ) && this.LJFF == c1384190m10.LJFF && this.LJI == c1384190m10.LJI && this.LJII == c1384190m10.LJII && this.LJIIIIZZ == c1384190m10.LJIIIIZZ && this.LJIIIZ == c1384190m10.LJIIIZ && this.LJIIJ == c1384190m10.LJIIJ && this.LJIIJJI == c1384190m10.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.LJ;
        return ((((((((((((((iHashCode4 + (l != null ? l.hashCode() : 0)) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "BarrageRequestParam(awemeId=" + this.LIZ + ", addressBookAccess=" + this.LIZIZ + ", gpsAccess=" + this.LIZJ + ", forwardPageType=" + this.LIZLLL + ", adCreativeId=" + this.LJ + ", itemType=" + this.LJFF + ", needFavorite=" + this.LJI + ", needBrowseRecord=" + this.LJII + ", needCoin=" + this.LJIIIIZZ + ", needGoldLike=" + this.LJIIIZ + ", source=" + this.LJIIJ + ", is24Story=" + this.LJIIJJI + ')';
    }

    public C1384190m10(String awemeId, Integer num, Integer num2, Integer num3, Long l, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = l;
        this.LJFF = i;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        this.LJIIJ = 0;
        this.LJIIJJI = z5;
    }
}
