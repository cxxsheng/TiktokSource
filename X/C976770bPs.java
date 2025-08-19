package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976770bPs {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C976770bPs)) {
            return false;
        }
        C976770bPs c976770bPs = (C976770bPs) obj;
        return Intrinsics.areEqual(this.LIZ, c976770bPs.LIZ) && this.LIZIZ == c976770bPs.LIZIZ && Intrinsics.areEqual(this.LIZJ, c976770bPs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c976770bPs.LIZLLL) && this.LJ == c976770bPs.LJ && this.LJFF == c976770bPs.LJFF && Intrinsics.areEqual(this.LJI, c976770bPs.LJI) && this.LJII == c976770bPs.LJII && this.LJIIIIZZ == c976770bPs.LJIIIIZZ && this.LJIIIZ == c976770bPs.LJIIIZ && this.LJIIJ == c976770bPs.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c976770bPs.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c976770bPs.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c976770bPs.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c976770bPs.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c976770bPs.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c976770bPs.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c976770bPs.LJIIZILJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31;
        String str = this.LJIILL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIILLIIL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIZILJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return O.C("CommonResourceRequestModel(cityCode=", this.LIZ, ", source=", Integer.valueOf(this.LIZIZ), ", roamCityName=", this.LIZJ, ", roamCityCode=", this.LIZLLL, ", roamToLevel=", Integer.valueOf(this.LJ), ", firstPullScene=", Integer.valueOf(this.LJFF), ", diamondTransInfo=", this.LJI, ", requestMode=", Integer.valueOf(this.LJII), ", pageType=", Integer.valueOf(this.LJIIIIZZ), ", hasGroupOn=", Boolean.valueOf(this.LJIIIZ), ", isColdStart=", Boolean.valueOf(this.LJIIJ), ", guideParam=", this.LJIIJJI, ", diamondMsg=", this.LJIIL, ", resourceTransInfo=", this.LJIILIIL, ", customTransParam=", this.LJIILJJIL, ", requestResourceType=", this.LJIILL, ", floatInfo=", this.LJIILLIIL, ", lynxRequestParam=", this.LJIIZILJ, ')');
    }

    public C976770bPs(String cityCode, int i, String roamCityName, String roamCityCode, int i2, int i3, String diamondTransInfo, int i4, int i5, boolean z, boolean z2, String guideParam, String diamondMsg, String resourceTransInfo, String customTransParam, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        Intrinsics.checkNotNullParameter(roamCityName, "roamCityName");
        Intrinsics.checkNotNullParameter(roamCityCode, "roamCityCode");
        Intrinsics.checkNotNullParameter(diamondTransInfo, "diamondTransInfo");
        Intrinsics.checkNotNullParameter(guideParam, "guideParam");
        Intrinsics.checkNotNullParameter(diamondMsg, "diamondMsg");
        Intrinsics.checkNotNullParameter(resourceTransInfo, "resourceTransInfo");
        Intrinsics.checkNotNullParameter(customTransParam, "customTransParam");
        this.LIZ = cityCode;
        this.LIZIZ = i;
        this.LIZJ = roamCityName;
        this.LIZLLL = roamCityCode;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = diamondTransInfo;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = z;
        this.LJIIJ = z2;
        this.LJIIJJI = guideParam;
        this.LJIIL = diamondMsg;
        this.LJIILIIL = resourceTransInfo;
        this.LJIILJJIL = customTransParam;
        this.LJIILL = str;
        this.LJIILLIIL = str2;
        this.LJIIZILJ = str3;
    }
}
