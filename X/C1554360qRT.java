package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554360qRT {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public String LJFF;
    public final String LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public final String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;

    public C1554360qRT() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554360qRT)) {
            return false;
        }
        C1554360qRT c1554360qRT = (C1554360qRT) obj;
        return Intrinsics.areEqual(this.LIZ, c1554360qRT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554360qRT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1554360qRT.LIZJ) && this.LIZLLL == c1554360qRT.LIZLLL && this.LJ == c1554360qRT.LJ && Intrinsics.areEqual(this.LJFF, c1554360qRT.LJFF) && Intrinsics.areEqual(this.LJI, c1554360qRT.LJI) && this.LJII == c1554360qRT.LJII && this.LJIIIIZZ == c1554360qRT.LJIIIIZZ && this.LJIIIZ == c1554360qRT.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1554360qRT.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1554360qRT.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1554360qRT.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1554360qRT.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1554360qRT.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1554360qRT.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1554360qRT.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1554360qRT.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1554360qRT.LJIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31;
        String str = this.LJIILIIL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIILJJIL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIILLIIL;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIZILJ;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIJ;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return O.C("DownloadData(downloadUrl=", this.LIZ, ", packageName=", this.LIZIZ, ", quickAppUrl=", this.LIZJ, ", disableDownloadingDialog=", Boolean.valueOf(this.LIZLLL), ", isFromAppAd=", Boolean.valueOf(this.LJ), ", appName=", this.LJFF, ", appIcon=", this.LJI, ", downloadMode=", Integer.valueOf(this.LJII), ", linkMode=", Integer.valueOf(this.LJIIIIZZ), ", isSupportMultiple=", Boolean.valueOf(this.LJIIIZ), ", webUrl=", this.LJIIJ, ", webTitle=", this.LJIIJJI, ", openUrl=", this.LJIIL, ", complianceData=", this.LJIILIIL, ", nonAdDownloadUrl=", this.LJIILJJIL, ", bizId=", this.LJIILL, ", enterFrom=", this.LJIILLIIL, ", groupId=", this.LJIIZILJ, ", token=", this.LJIJ, ')');
    }

    public C1554360qRT(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = "";
        this.LJI = "";
        this.LJII = 0;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = false;
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = null;
    }
}
