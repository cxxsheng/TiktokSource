package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0olX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489920olX {

    @SerializedName("poiId")
    public final String LIZ;

    @SerializedName("poiName")
    public final String LIZIZ;

    @SerializedName("simpleAddr")
    public final String LIZJ;

    @SerializedName("isCommerceIntention")
    public final boolean LIZLLL;

    @SerializedName("isCps")
    public final boolean LJ;

    @SerializedName("searchRightConf")
    public final String LJFF;

    @SerializedName("isMallPoi")
    public final boolean LJI;

    @SerializedName("spuCount")
    public final int LJII;

    @SerializedName("cpsSpuCount")
    public final int LJIIIIZZ;

    @SerializedName("poiBackendTypeCode")
    public final String LJIIIZ;

    @SerializedName("videoSpuLynxUrl")
    public final String LJIIJ;

    @SerializedName("cpsInfo")
    public final String LJIIJJI;

    @SerializedName("poiContentExtra")
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1489920olX)) {
            return false;
        }
        C1489920olX c1489920olX = (C1489920olX) obj;
        return Intrinsics.areEqual(this.LIZ, c1489920olX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1489920olX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1489920olX.LIZJ) && this.LIZLLL == c1489920olX.LIZLLL && this.LJ == c1489920olX.LJ && Intrinsics.areEqual(this.LJFF, c1489920olX.LJFF) && this.LJI == c1489920olX.LJI && this.LJII == c1489920olX.LJII && this.LJIIIIZZ == c1489920olX.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1489920olX.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1489920olX.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1489920olX.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1489920olX.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIL;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return O.C("PoiListItem(poiId=", this.LIZ, ", poiName=", this.LIZIZ, ", simpleAddr=", this.LIZJ, ", isCommerceIntention=", Boolean.valueOf(this.LIZLLL), ", isCps=", Boolean.valueOf(this.LJ), ", searchRightConf=", this.LJFF, ", isMallPoi=", Boolean.valueOf(this.LJI), ", spuCount=", Integer.valueOf(this.LJII), ", cpsSpuCount=", Integer.valueOf(this.LJIIIIZZ), ", poiBackendTypeCode=", this.LJIIIZ, ", videoSpuLynxUrl=", this.LJIIJ, ", cpsInfo=", this.LJIIJJI, ", poiContentExtra=", this.LJIIL, ')');
    }

    public final String LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZIZ() {
        return this.LJIIL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C1489920olX(String str, String str2, String str3, boolean z, boolean z2, String searchRightConf, boolean z3, int i, int i2, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(searchRightConf, "searchRightConf");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = searchRightConf;
        this.LJI = z3;
        this.LJII = i;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
    }
}
