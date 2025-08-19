package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405370mZA {
    public String LIZ;
    public String LIZIZ;
    public Integer LIZJ;
    public String LIZLLL;
    public Long LJ;
    public int LJFF;
    public String LJI;
    public Integer LJII;
    public Long LJIIIIZZ;
    public Integer LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public Integer LJIIL;
    public String LJIILIIL;

    public C1405370mZA() {
        this(null, null, null, null, null, null, null, null, null, 16383);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1405370mZA)) {
            return false;
        }
        C1405370mZA c1405370mZA = (C1405370mZA) obj;
        return Intrinsics.areEqual(this.LIZ, c1405370mZA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1405370mZA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1405370mZA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1405370mZA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1405370mZA.LJ) && this.LJFF == c1405370mZA.LJFF && Intrinsics.areEqual(this.LJI, c1405370mZA.LJI) && Intrinsics.areEqual(this.LJII, c1405370mZA.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1405370mZA.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1405370mZA.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1405370mZA.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1405370mZA.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1405370mZA.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1405370mZA.LJIILIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (((iHashCode4 + (l == null ? 0 : l.hashCode())) * 31) + this.LJFF) * 31;
        String str4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.LJII;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num3 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num4 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.LJIILIIL;
        return iHashCode12 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "MomentRequestParams(paramsEnterFrom=" + this.LIZ + ", paramsEnterType=" + this.LIZIZ + ", paramsSource=" + this.LIZJ + ", paramsUserId=" + this.LIZLLL + ", paramsUserTimeStamp=" + this.LJ + ", paramsSkPullType=" + this.LJFF + ", paramsInsertedAwemeId=" + this.LJI + ", paramsInnerSource=" + this.LJII + ", momentInsertCursor=" + this.LJIIIIZZ + ", needAggregation=" + this.LJIIIZ + ", aggregationGidList=" + this.LJIIJ + ", aggregationAuthorUidList=" + this.LJIIJJI + ", aggregationDataSource=" + this.LJIIL + ", recentPublishIds=" + this.LJIILIIL + ')';
    }

    public C1405370mZA(String str, String str2, Integer num, String str3, Long l, String str4, Integer num2, Long l2, Integer num3, int i) {
        int i2;
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        num = (i & 4) != 0 ? null : num;
        str3 = (i & 8) != 0 ? null : str3;
        l = (i & 16) != 0 ? null : l;
        if ((i & 32) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        str4 = (i & 64) != 0 ? null : str4;
        num2 = (i & 128) != 0 ? null : num2;
        l2 = (i & 256) != 0 ? null : l2;
        num3 = (i & 512) != 0 ? null : num3;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
        this.LJ = l;
        this.LJFF = i2;
        this.LJI = str4;
        this.LJII = num2;
        this.LJIIIIZZ = l2;
        this.LJIIIZ = num3;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
    }
}
