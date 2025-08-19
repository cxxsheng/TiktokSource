package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.113a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194799113a {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final long LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final int LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194799113a)) {
            return false;
        }
        C194799113a c194799113a = (C194799113a) obj;
        return Intrinsics.areEqual(this.LIZ, c194799113a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c194799113a.LIZIZ) && this.LIZJ == c194799113a.LIZJ && this.LIZLLL == c194799113a.LIZLLL && this.LJ == c194799113a.LJ && this.LJFF == c194799113a.LJFF && this.LJI == c194799113a.LJI && this.LJII == c194799113a.LJII && this.LJIIIIZZ == c194799113a.LJIIIIZZ && this.LJIIIZ == c194799113a.LJIIIZ && this.LJIIJ == c194799113a.LJIIJ && this.LJIIJJI == c194799113a.LJIIJJI && this.LJIIL == c194799113a.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c194799113a.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c194799113a.LJIILJJIL) && this.LJIILL == c194799113a.LJIILL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (((((((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31;
        long j2 = this.LJIIJ;
        int i2 = (((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31;
        String str = this.LJIILIIL;
        int iHashCode2 = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIILJJIL;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJIILL;
    }

    public final String toString() {
        return "FollowingListQueryParam(userId=" + this.LIZ + ", secUserId=" + this.LIZIZ + ", maxTime=" + this.LIZJ + ", count=" + this.LIZLLL + ", offset=" + this.LJ + ", sourceType=" + this.LJFF + ", addressBookAccess=" + this.LJI + ", gpsAccess=" + this.LJII + ", vcdCount=" + this.LJIIIIZZ + ", afterVcdAuthorize=" + this.LJIIIZ + ", minTime=" + this.LJIIJ + ", relationFilterType=" + this.LJIIJJI + ", scene=" + this.LJIIL + ", storePage=" + this.LJIILIIL + ", insertUnreadUids=" + this.LJIILJJIL + ", filterType=" + this.LJIILL + ')';
    }

    public C194799113a(String userId, String secUserId, long j, int i, int i2, int i3, int i4, int i5, int i6, long j2, int i7, String str, String str2, int i8, int i9) {
        long j3 = j2;
        int i10 = i8;
        String str3 = str;
        int i11 = i7;
        int i12 = (i9 & 512) != 0 ? 0 : i6;
        j3 = (i9 & 1024) != 0 ? 0L : j3;
        i11 = (i9 & 2048) != 0 ? 0 : i11;
        str3 = (i9 & 8192) != 0 ? null : str3;
        String str4 = (i9 & 16384) == 0 ? str2 : null;
        i10 = (i9 & 32768) != 0 ? 0 : i10;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.LIZ = userId;
        this.LIZIZ = secUserId;
        this.LIZJ = j;
        this.LIZLLL = 20;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = i12;
        this.LJIIJ = j3;
        this.LJIIJJI = i11;
        this.LJIIL = 0;
        this.LJIILIIL = str3;
        this.LJIILJJIL = str4;
        this.LJIILL = i10;
    }
}
