package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20517315Aa {
    public final long LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Integer LJ;
    public final Integer LJI;
    public final Integer LJII;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final long LJIJJ;
    public final int LJIJJLI;
    public final Integer LJIL;
    public final int LJJ;
    public final int LJFF = 1;
    public final int LJIIIIZZ = 1;
    public final int LJIILJJIL = 0;
    public final String LJIILL = "";
    public final String LJIJ = null;
    public final int LJIJI = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20517315Aa)) {
            return false;
        }
        C20517315Aa c20517315Aa = (C20517315Aa) obj;
        return this.LIZ == c20517315Aa.LIZ && this.LIZIZ == c20517315Aa.LIZIZ && this.LIZJ == c20517315Aa.LIZJ && this.LIZLLL == c20517315Aa.LIZLLL && Intrinsics.areEqual(this.LJ, c20517315Aa.LJ) && this.LJFF == c20517315Aa.LJFF && Intrinsics.areEqual(this.LJI, c20517315Aa.LJI) && Intrinsics.areEqual(this.LJII, c20517315Aa.LJII) && this.LJIIIIZZ == c20517315Aa.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c20517315Aa.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20517315Aa.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20517315Aa.LJIIJJI) && this.LJIIL == c20517315Aa.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c20517315Aa.LJIILIIL) && this.LJIILJJIL == c20517315Aa.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c20517315Aa.LJIILL) && this.LJIILLIIL == c20517315Aa.LJIILLIIL && this.LJIIZILJ == c20517315Aa.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c20517315Aa.LJIJ) && this.LJIJI == c20517315Aa.LJIJI && this.LJIJJ == c20517315Aa.LJIJJ && this.LJIJJLI == c20517315Aa.LJIJJLI && Intrinsics.areEqual(this.LJIL, c20517315Aa.LJIL) && this.LJJ == c20517315Aa.LJJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Integer num = this.LJ;
        int iHashCode = (((i2 + (num == null ? 0 : num.hashCode())) * 31) + this.LJFF) * 31;
        Integer num2 = this.LJI;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode3 = (((iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        String str = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJIIL) * 31;
        String str4 = this.LJIILIIL;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIILJJIL) * 31;
        String str5 = this.LJIILL;
        int iHashCode8 = (((((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIILLIIL) * 31) + this.LJIIZILJ) * 31;
        String str6 = this.LJIJ;
        int iHashCode9 = (((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJIJI) * 31;
        long j3 = this.LJIJJ;
        int i3 = (((iHashCode9 + ((int) ((j3 >>> 32) ^ j3))) * 31) + this.LJIJJLI) * 31;
        Integer num4 = this.LJIL;
        return ((i3 + (num4 != null ? num4.hashCode() : 0)) * 31) + this.LJJ;
    }

    public final String toString() {
        return "PreFetchParams(maxTime=" + this.LIZ + ", minTime=" + this.LIZIZ + ", count=" + this.LIZJ + ", noticeGroup=" + this.LIZLLL + ", topGroup=" + this.LJ + ", markRead=" + this.LJFF + ", addressBookAccess=" + this.LJI + ", gpsAccess=" + this.LJII + ", isNewNotice=" + this.LJIIIIZZ + ", userAvatarShrink=" + this.LJIIIZ + ", userCoverShrink=" + this.LJIIJ + ", pinNoticeId=" + this.LJIIJJI + ", subType=" + this.LJIIL + ", scene=" + this.LJIILIIL + ", interactiveDisableStyle=" + this.LJIILJJIL + ", topNoticeIds=" + this.LJIILL + ", unreadCount=" + this.LJIILLIIL + ", currentUnreadCount=" + this.LJIIZILJ + ", delNoticeId=" + this.LJIJ + ", preload=" + this.LJIJI + ", taskKey=" + this.LJIJJ + ", enableOfficialDisable=" + this.LJIJJLI + ", noticeType=" + this.LJIL + ", enableTypeFilter=" + this.LJJ + ')';
    }

    public C20517315Aa(long j, long j2, int i, int i2, Integer num, Integer num2, Integer num3, String str, String str2, String str3, int i3, String str4, int i4, int i5, long j3, int i6, Integer num4, int i7) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = num;
        this.LJI = num2;
        this.LJII = num3;
        this.LJIIIZ = str;
        this.LJIIJ = str2;
        this.LJIIJJI = str3;
        this.LJIIL = i3;
        this.LJIILIIL = str4;
        this.LJIILLIIL = i4;
        this.LJIIZILJ = i5;
        this.LJIJJ = j3;
        this.LJIJJLI = i6;
        this.LJIL = num4;
        this.LJJ = i7;
    }
}
