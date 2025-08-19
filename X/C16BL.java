package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16BL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16BL {
    public final String LIZ;
    public final Number LIZIZ;
    public final Number LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Number LJFF;
    public final Number LJI;
    public final Number LJII;
    public final Number LJIIIIZZ;
    public final String LJIIIZ;
    public final Number LJIIJ;
    public final Object LJIIJJI;
    public final Object LJIIL;
    public final String LJIILIIL;
    public final Number LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final Number LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16BL)) {
            return false;
        }
        C16BL c16bl = (C16BL) obj;
        return Intrinsics.areEqual(this.LIZ, c16bl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16bl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16bl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16bl.LIZLLL) && Intrinsics.areEqual(this.LJ, c16bl.LJ) && Intrinsics.areEqual(this.LJFF, c16bl.LJFF) && Intrinsics.areEqual(this.LJI, c16bl.LJI) && Intrinsics.areEqual(this.LJII, c16bl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c16bl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c16bl.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c16bl.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c16bl.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c16bl.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c16bl.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c16bl.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c16bl.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c16bl.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c16bl.LJIIZILJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Number number = this.LIZIZ;
        int iHashCode2 = (iHashCode + (number == null ? 0 : number.hashCode())) * 31;
        Number number2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (number2 == null ? 0 : number2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Number number3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (number3 == null ? 0 : number3.hashCode())) * 31;
        Number number4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (number4 == null ? 0 : number4.hashCode())) * 31;
        Number number5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (number5 == null ? 0 : number5.hashCode())) * 31;
        Number number6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (number6 == null ? 0 : number6.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Number number7 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (number7 == null ? 0 : number7.hashCode())) * 31;
        Object obj = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        String str5 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Number number8 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (number8 == null ? 0 : number8.hashCode())) * 31;
        String str6 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Number number9 = this.LJIIZILJ;
        return iHashCode17 + (number9 != null ? number9.hashCode() : 0);
    }

    public final String toString() {
        return "SaasOpenPoiFeedModel(awemeId=" + this.LIZ + ", initialTime=" + this.LIZIZ + ", videoStyle=" + this.LIZJ + ", poiInfo=" + this.LIZLLL + ", poiId=" + this.LJ + ", initialCursor=" + this.LJFF + ", sceneType=" + this.LJI + ", initialCount=" + this.LJII + ", pageCount=" + this.LJIIIIZZ + ", awemeList=" + this.LJIIIZ + ", videoCount=" + this.LJIIJ + ", extraParams=" + this.LJIIJJI + ", trackerData=" + this.LJIIL + ", reactId=" + this.LJIILIIL + ", index=" + this.LJIILJJIL + ", sessionId=" + this.LJIILL + ", poiFeedTrackParams=" + this.LJIILLIIL + ", disableSliderPoiDetail=" + this.LJIIZILJ + ')';
    }

    public C16BL(String str, Number number, Number number2, String str2, String str3, Number number3, Number number4, Number number5, Number number6, String str4, Number number7, Object obj, Object obj2, String str5, Number number8, String str6, String str7, Number number9) {
        this.LIZ = str;
        this.LIZIZ = number;
        this.LIZJ = number2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = number3;
        this.LJI = number4;
        this.LJII = number5;
        this.LJIIIIZZ = number6;
        this.LJIIIZ = str4;
        this.LJIIJ = number7;
        this.LJIIJJI = obj;
        this.LJIIL = obj2;
        this.LJIILIIL = str5;
        this.LJIILJJIL = number8;
        this.LJIILL = str6;
        this.LJIILLIIL = str7;
        this.LJIIZILJ = number9;
    }
}
