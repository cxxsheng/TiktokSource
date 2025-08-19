package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993750brG {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final String LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public C989680bkh LJIIL;
    public final boolean LJIILIIL;
    public final int LJIILJJIL;
    public final NearbyPageType LJIILL;
    public final String LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C993750brG)) {
            return false;
        }
        C993750brG c993750brG = (C993750brG) obj;
        return Intrinsics.areEqual(this.LIZ, c993750brG.LIZ) && this.LIZIZ == c993750brG.LIZIZ && Intrinsics.areEqual(this.LIZJ, c993750brG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c993750brG.LIZLLL) && this.LJ == c993750brG.LJ && this.LJFF == c993750brG.LJFF && Intrinsics.areEqual(this.LJI, c993750brG.LJI) && this.LJII == c993750brG.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c993750brG.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c993750brG.LJIIIZ) && this.LJIIJ == c993750brG.LJIIJ && this.LJIIJJI == c993750brG.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c993750brG.LJIIL) && this.LJIILIIL == c993750brG.LJIILIIL && this.LJIILJJIL == c993750brG.LJIILJJIL && this.LJIILL == c993750brG.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c993750brG.LJIILLIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str = this.LJI;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJII) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
        C989680bkh c989680bkh = this.LJIIL;
        int iHashCode5 = (((((((iHashCode4 + (c989680bkh == null ? 0 : c989680bkh.hashCode())) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL) * 31) + this.LJIILL.hashCode()) * 31;
        String str4 = this.LJIILLIIL;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "NearbySettingRequestModel(cityCode=" + this.LIZ + ", source=" + this.LIZIZ + ", roamCityName=" + this.LIZJ + ", roamCityCode=" + this.LIZLLL + ", roamLevel=" + this.LJ + ", isColdStart=" + this.LJFF + ", nearbyDiamondMessage=" + this.LJI + ", firstPullScene=" + this.LJII + ", diamondTransInfo=" + this.LJIIIIZZ + ", guideParam=" + this.LJIIIZ + ", requestSource=" + this.LJIIJ + ", nearbyRequestMode=" + this.LJIIJJI + ", nearbyRefreshStruct=" + this.LJIIL + ", enableSwitchFeedStyle=" + this.LJIILIIL + ", switchPullType=" + this.LJIILJJIL + ", pageType=" + this.LJIILL + ", lynxRequestParam=" + this.LJIILLIIL + ')';
    }

    public C993750brG(String cityCode, int i, String roamCityName, String roamCityCode, int i2, boolean z, String str, int i3, String str2, String str3, int i4, int i5, C989680bkh c989680bkh, boolean z2, int i6, NearbyPageType pageType, String str4) {
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        Intrinsics.checkNotNullParameter(roamCityName, "roamCityName");
        Intrinsics.checkNotNullParameter(roamCityCode, "roamCityCode");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = cityCode;
        this.LIZIZ = i;
        this.LIZJ = roamCityName;
        this.LIZLLL = roamCityCode;
        this.LJ = i2;
        this.LJFF = z;
        this.LJI = str;
        this.LJII = i3;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = str3;
        this.LJIIJ = i4;
        this.LJIIJJI = i5;
        this.LJIIL = c989680bkh;
        this.LJIILIIL = z2;
        this.LJIILJJIL = i6;
        this.LJIILL = pageType;
        this.LJIILLIIL = str4;
    }
}
