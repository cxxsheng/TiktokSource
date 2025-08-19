package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C1T, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C1T {
    public final String LIZ;
    public final String LIZIZ;
    public Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final long LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1C1T)) {
            return false;
        }
        C1C1T c1c1t = (C1C1T) obj;
        return Intrinsics.areEqual(this.LIZ, c1c1t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1c1t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1c1t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1c1t.LIZLLL) && Intrinsics.areEqual(this.LJ, c1c1t.LJ) && this.LJFF == c1c1t.LJFF && Intrinsics.areEqual(this.LJI, c1c1t.LJI) && Intrinsics.areEqual(this.LJII, c1c1t.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1c1t.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1c1t.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1c1t.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1c1t.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJ;
        int iHashCode5 = l3 == null ? 0 : l3.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJJI;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "GameGiftInfo(giftId=" + this.LIZ + ", giftType=" + this.LIZIZ + ", giftRemainDuration=" + this.LIZJ + ", giftTotalDuration=" + this.LIZLLL + ", giftPrice=" + this.LJ + ", giftAvailableStock=" + this.LJFF + ", giftIconUrl=" + this.LJI + ", giftTitleMain=" + this.LJII + ", giftTitleSub=" + this.LJIIIIZZ + ", iconBottomTips=" + this.LJIIIZ + ", giftSchemaUrl=" + this.LJIIJ + ", strategyId=" + this.LJIIJJI + ')';
    }

    public C1C1T(String str, String str2, Long l, Long l2, Long l3, long j, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = j;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
        this.LJIIJJI = str8;
    }
}
