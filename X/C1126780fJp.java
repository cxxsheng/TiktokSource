package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126780fJp {
    public final int LIZ;
    public final C1135130fXI LIZIZ;
    public final C1126820fJt LIZJ;
    public final C1132900fTh LIZLLL;
    public final C1132900fTh LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;

    public C1126780fJp() {
        this(null, null, null, null, 0, 0, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1126780fJp)) {
            return false;
        }
        C1126780fJp c1126780fJp = (C1126780fJp) obj;
        return this.LIZ == c1126780fJp.LIZ && Intrinsics.areEqual(this.LIZIZ, c1126780fJp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1126780fJp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1126780fJp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1126780fJp.LJ) && this.LJFF == c1126780fJp.LJFF && this.LJI == c1126780fJp.LJI && this.LJII == c1126780fJp.LJII && this.LJIIIIZZ == c1126780fJp.LJIIIIZZ && this.LJIIIZ == c1126780fJp.LJIIIZ && this.LJIIJ == c1126780fJp.LJIIJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1135130fXI c1135130fXI = this.LIZIZ;
        int iHashCode = (i + (c1135130fXI == null ? 0 : c1135130fXI.hashCode())) * 31;
        C1126820fJt c1126820fJt = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1126820fJt == null ? 0 : c1126820fJt.hashCode())) * 31;
        C1132900fTh c1132900fTh = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1132900fTh == null ? 0 : c1132900fTh.hashCode())) * 31;
        C1132900fTh c1132900fTh2 = this.LJ;
        return ((((((((((((iHashCode3 + (c1132900fTh2 != null ? c1132900fTh2.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ;
    }

    public final String toString() {
        return "SingleIconToastData(toastDuration=" + this.LIZ + ", background=" + this.LIZIZ + ", iconData=" + this.LIZJ + ", title=" + this.LIZLLL + ", subTitle=" + this.LJ + ", marginFromIconToTitle=" + this.LJFF + ", marginFromTitleToSubTitle=" + this.LJI + ", paddingLeft=" + this.LJII + ", paddingRight=" + this.LJIIIIZZ + ", paddingTop=" + this.LJIIIZ + ", paddingBottom=" + this.LJIIJ + ')';
    }

    public C1126780fJp(C1135130fXI c1135130fXI, C1126820fJt c1126820fJt, C1132900fTh c1132900fTh, C1132900fTh c1132900fTh2, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        if ((i3 & 1) != 0) {
            i4 = 3000;
        } else {
            i4 = 0;
        }
        c1135130fXI = (i3 & 2) != 0 ? null : c1135130fXI;
        c1126820fJt = (i3 & 4) != 0 ? null : c1126820fJt;
        c1132900fTh = (i3 & 8) != 0 ? null : c1132900fTh;
        c1132900fTh2 = (i3 & 16) != 0 ? null : c1132900fTh2;
        i = (i3 & 32) != 0 ? 2 : i;
        i2 = (i3 & 64) != 0 ? 2 : i2;
        if ((i3 & 128) != 0) {
            i5 = 16;
        } else {
            i5 = 0;
        }
        int i7 = (i3 & 256) == 0 ? 0 : 16;
        if ((i3 & 512) != 0) {
            i6 = 12;
        } else {
            i6 = 0;
        }
        int i8 = (i3 & 1024) != 0 ? 12 : 0;
        this.LIZ = i4;
        this.LIZIZ = c1135130fXI;
        this.LIZJ = c1126820fJt;
        this.LIZLLL = c1132900fTh;
        this.LJ = c1132900fTh2;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = i5;
        this.LJIIIIZZ = i7;
        this.LJIIIZ = i6;
        this.LJIIJ = i8;
    }
}
