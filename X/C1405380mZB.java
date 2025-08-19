package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405380mZB {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Long LJIIJ;
    public final Integer LJIIJJI;
    public final Integer LJIIL;
    public final Integer LJIILLIIL;
    public final Integer LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final String LJII = null;
    public Integer LJIILIIL = null;
    public Integer LJIILJJIL = null;
    public Long LJIILL = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1405380mZB)) {
            return false;
        }
        C1405380mZB c1405380mZB = (C1405380mZB) obj;
        return this.LIZ == c1405380mZB.LIZ && this.LIZIZ == c1405380mZB.LIZIZ && this.LIZJ == c1405380mZB.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1405380mZB.LIZLLL) && this.LJ == c1405380mZB.LJ && Intrinsics.areEqual(this.LJFF, c1405380mZB.LJFF) && Intrinsics.areEqual(this.LJI, c1405380mZB.LJI) && Intrinsics.areEqual(this.LJII, c1405380mZB.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1405380mZB.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1405380mZB.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1405380mZB.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1405380mZB.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1405380mZB.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1405380mZB.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1405380mZB.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1405380mZB.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1405380mZB.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1405380mZB.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1405380mZB.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1405380mZB.LJIJI);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZLLL;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.LJ;
        int i3 = (((i2 + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.LJFF;
        int iHashCode2 = (i3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJIIL;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIILIIL;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJIILJJIL;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Long l2 = this.LJIILL;
        int iHashCode12 = (iHashCode11 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num6 = this.LJIILLIIL;
        int iHashCode13 = (iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJIIZILJ;
        int iHashCode14 = (iHashCode13 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str6 = this.LJIJ;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIJI;
        return iHashCode15 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "ApiParams(source=" + this.LIZ + ", count=" + this.LIZIZ + ", maxTimeStamp=" + this.LIZJ + ", userId=" + this.LIZLLL + ", userTimeStamp=" + this.LJ + ", insertAwemeIds=" + this.LJFF + ", recentAuthorUids=" + this.LJI + ", recentStories=" + this.LJII + ", recentCfs=" + this.LJIIIIZZ + ", momentVersion=" + this.LJIIIZ + ", boardingTimestamp=" + this.LJIIJ + ", skPullType=" + this.LJIIJJI + ", showVisitor=" + this.LJIIL + ", colorRingFrom=" + this.LJIILIIL + ", innerSource=" + this.LJIILJJIL + ", insertCursor=" + this.LJIILL + ", dataSource=" + this.LJIILLIIL + ", needAggregation=" + this.LJIIZILJ + ", aggregationGidList=" + this.LJIJ + ", recentPublishIds=" + this.LJIJI + ')';
    }

    public C1405380mZB(int i, int i2, long j, String str, long j2, String str2, String str3, String str4, Integer num, Long l, Integer num2, Integer num3, Integer num4, Integer num5, String str5, String str6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = str;
        this.LJ = j2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = num;
        this.LJIIJ = l;
        this.LJIIJJI = num2;
        this.LJIIL = num3;
        this.LJIILLIIL = num4;
        this.LJIIZILJ = num5;
        this.LJIJ = str5;
        this.LJIJI = str6;
    }
}
