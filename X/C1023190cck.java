package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023190cck {
    public final String LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final int LJIIIIZZ;
    public final Long LJIIIZ;
    public final String LJIIJ;

    public C1023190cck() {
        this(null, null, null, null, null, null, null, 0, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1023190cck)) {
            return false;
        }
        C1023190cck c1023190cck = (C1023190cck) obj;
        return Intrinsics.areEqual(this.LIZ, c1023190cck.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1023190cck.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1023190cck.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1023190cck.LIZLLL) && Intrinsics.areEqual(this.LJ, c1023190cck.LJ) && Intrinsics.areEqual(this.LJFF, c1023190cck.LJFF) && Intrinsics.areEqual(this.LJI, c1023190cck.LJI) && Intrinsics.areEqual(this.LJII, c1023190cck.LJII) && this.LJIIIIZZ == c1023190cck.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1023190cck.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1023190cck.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (((iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        Long l3 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str4 = this.LJIIJ;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "StoryFeedRequest(toUid=" + this.LIZ + ", maxTimestamp=" + this.LIZIZ + ", minTimestamp=" + this.LIZJ + ", count=" + this.LIZLLL + ", source=" + this.LJ + ", insertIds=" + this.LJFF + ", recentGids=" + this.LJI + ", pullType=" + this.LJII + ", level=" + this.LJIIIIZZ + ", cfBoardingTimestamp=" + this.LJIIIZ + ", lastAuthorId=" + this.LJIIJ + ')';
    }

    public C1023190cck(String str, Long l, Integer num, Integer num2, String str2, String str3, Integer num3, int i, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        l = (i2 & 2) != 0 ? null : l;
        num = (i2 & 8) != 0 ? 20 : num;
        num2 = (i2 & 16) != 0 ? 0 : num2;
        str2 = (i2 & 32) != 0 ? null : str2;
        str3 = (i2 & 64) != 0 ? null : str3;
        num3 = (i2 & 128) != 0 ? 1 : num3;
        i = (i2 & 256) != 0 ? 1 : i;
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = null;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = num3;
        this.LJIIIIZZ = i;
        this.LJIIIZ = null;
        this.LJIIJ = null;
    }
}
