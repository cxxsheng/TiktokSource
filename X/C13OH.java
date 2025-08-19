package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13OH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13OH {
    public String LIZ = null;
    public String LIZIZ = null;
    public double LIZJ = 0.0d;
    public double LIZLLL = 0.0d;
    public double LJ = 0.0d;
    public double LJFF = -1.0d;
    public double LJI = -1.0d;
    public double LJII = -1.0d;
    public int LJIIIIZZ = 0;
    public int LJIIIZ = -9999;
    public int LJIIJ = -1;
    public int LJIIJJI = -1;
    public int LJIIL = 1;
    public int LJIILIIL = -1;
    public double LJIILJJIL = -9999.0d;
    public int LJIILL = -1;
    public int LJIILLIIL = -999;
    public int LJIIZILJ = 0;
    public String LJIJ = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13OH)) {
            return false;
        }
        C13OH c13oh = (C13OH) obj;
        return Intrinsics.areEqual(this.LIZ, c13oh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c13oh.LIZIZ) && Double.compare(this.LIZJ, c13oh.LIZJ) == 0 && Double.compare(this.LIZLLL, c13oh.LIZLLL) == 0 && Double.compare(this.LJ, c13oh.LJ) == 0 && Double.compare(this.LJFF, c13oh.LJFF) == 0 && Double.compare(this.LJI, c13oh.LJI) == 0 && Double.compare(this.LJII, c13oh.LJII) == 0 && this.LJIIIIZZ == c13oh.LJIIIIZZ && this.LJIIIZ == c13oh.LJIIIZ && this.LJIIJ == c13oh.LJIIJ && this.LJIIJJI == c13oh.LJIIJJI && this.LJIIL == c13oh.LJIIL && this.LJIILIIL == c13oh.LJIILIIL && Double.compare(this.LJIILJJIL, c13oh.LJIILJJIL) == 0 && this.LJIILL == c13oh.LJIILL && this.LJIILLIIL == c13oh.LJIILLIIL && this.LJIIZILJ == c13oh.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c13oh.LJIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZJ);
        int i = (iHashCode2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.LIZLLL);
        int i2 = (i + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.LJ);
        int i3 = (i2 + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.LJFF);
        int i4 = (i3 + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)))) * 31;
        long jDoubleToLongBits5 = Double.doubleToLongBits(this.LJI);
        int i5 = (i4 + ((int) (jDoubleToLongBits5 ^ (jDoubleToLongBits5 >>> 32)))) * 31;
        long jDoubleToLongBits6 = Double.doubleToLongBits(this.LJII);
        int i6 = (((((((((((((i5 + ((int) (jDoubleToLongBits6 ^ (jDoubleToLongBits6 >>> 32)))) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + this.LJIILIIL) * 31;
        long jDoubleToLongBits7 = Double.doubleToLongBits(this.LJIILJJIL);
        return ((((((((i6 + ((int) (jDoubleToLongBits7 ^ (jDoubleToLongBits7 >>> 32)))) * 31) + this.LJIILL) * 31) + this.LJIILLIIL) * 31) + this.LJIIZILJ) * 31) + this.LJIJ.hashCode();
    }

    public final String toString() {
        return "VisionSelectRecord(mpcInfo=" + this.LIZ + ", mediaListPortraitInfo=" + this.LIZIZ + ", qualityWeight=" + this.LIZJ + ", businessWeight=" + this.LIZLLL + ", smoothWeight=" + this.LJ + ", lightScore=" + this.LJFF + ", qualityScore=" + this.LJI + ", smoothScore=" + this.LJII + ", errorCode=" + this.LJIIIIZZ + ", visionReason=" + this.LJIIIZ + ", selectAlgoType=" + this.LJIIJ + ", selectType=" + this.LJIIJJI + ", selectMode=" + this.LJIIL + ", selectNetSpeed=" + this.LJIILIIL + ", maxReward=" + this.LJIILJJIL + ", selectHighestBitrate=" + this.LJIILL + ", selectOffsetIndex=" + this.LJIILLIIL + ", selectPlayListLength=" + this.LJIIZILJ + ", messgae=" + this.LJIJ + ')';
    }
}
