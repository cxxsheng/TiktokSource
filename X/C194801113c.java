package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.113c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194801113c {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public final Long LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194801113c)) {
            return false;
        }
        C194801113c c194801113c = (C194801113c) obj;
        return Intrinsics.areEqual(this.LIZ, c194801113c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c194801113c.LIZIZ) && this.LIZJ == c194801113c.LIZJ && this.LIZLLL == c194801113c.LIZLLL && this.LJ == c194801113c.LJ && this.LJFF == c194801113c.LJFF && this.LJI == c194801113c.LJI && this.LJII == c194801113c.LJII && this.LJIIIIZZ == c194801113c.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c194801113c.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c194801113c.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c194801113c.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (((((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        String str = this.LJIIIZ;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LJIIJJI;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "FollowerListQueryParam(userId=" + this.LIZ + ", secUserId=" + this.LIZIZ + ", maxTime=" + this.LIZJ + ", count=" + this.LIZLLL + ", offset=" + this.LJ + ", sourceType=" + this.LJFF + ", addressBookAccess=" + this.LJI + ", gpsAccess=" + this.LJII + ", vcdCount=" + this.LJIIIIZZ + ", storePage=" + this.LJIIIZ + ", newFollowerNoticeCount=" + this.LJIIJ + ", newFollowerNoticeReadTime=" + this.LJIIJJI + ')';
    }

    public /* synthetic */ C194801113c(String str, String str2, long j, int i, int i2, int i3, int i4, int i5, String str3) {
        this(str, str2, j, i, i2, i3, i4, i5, str3, null, null);
    }

    public C194801113c(String userId, String secUserId, long j, int i, int i2, int i3, int i4, int i5, String str, Integer num, Long l) {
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
        this.LJIIIZ = str;
        this.LJIIJ = num;
        this.LJIIJJI = l;
    }
}
