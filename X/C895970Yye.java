package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895970Yye {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;

    public C895970Yye() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C895970Yye)) {
            return false;
        }
        C895970Yye c895970Yye = (C895970Yye) obj;
        return Intrinsics.areEqual(this.LIZ, c895970Yye.LIZ) && Intrinsics.areEqual(this.LIZIZ, c895970Yye.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c895970Yye.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c895970Yye.LIZLLL) && Intrinsics.areEqual(this.LJ, c895970Yye.LJ) && Intrinsics.areEqual(this.LJFF, c895970Yye.LJFF) && Intrinsics.areEqual(this.LJI, c895970Yye.LJI) && Intrinsics.areEqual(this.LJII, c895970Yye.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c895970Yye.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c895970Yye.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c895970Yye.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c895970Yye.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c895970Yye.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c895970Yye.LJIILIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIILIIL;
        return iHashCode13 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        return "SearchLoadMoreCommerceRequestParam(query=" + this.LIZ + ", searchId=" + this.LIZIZ + ", preSearchId=" + this.LIZJ + ", shownEcomDocIds=" + this.LIZLLL + ", cursor=" + this.LJ + ", count=" + this.LJFF + ", searchSource=" + this.LJI + ", searchChannel=" + this.LJII + ", preNewSource=" + this.LJIIIIZZ + ", preDocId=" + this.LJIIIZ + ", fromCardType=" + this.LJIIJ + ", historySendBackDocs=" + this.LJIIJJI + ", searchSessionId=" + this.LJIIL + ", preRsType=" + this.LJIILIIL + ')';
    }

    public C895970Yye(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
    }
}
