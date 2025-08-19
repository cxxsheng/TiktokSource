package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiActivityInfo;
import com.ss.android.ugc.aweme.poi.model.PoiCommodity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1615, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1615 {

    @SerializedName("poi_id")
    public final String LIZ;

    @SerializedName("poi_name")
    public final String LIZIZ;

    @SerializedName("cover")
    public final UrlModel LIZJ;

    @SerializedName("longitude")
    public final String LIZLLL;

    @SerializedName("latitude")
    public final String LJ;

    @SerializedName("rating")
    public final double LJFF;

    @SerializedName("cost")
    public final double LJI;

    @SerializedName("subtitle")
    public final String LJII;

    @SerializedName("subtitle_type")
    public final int LJIIIIZZ;

    @SerializedName("collect_stat")
    public int LJIIIZ;

    @SerializedName("poi_activity_info")
    public final PoiActivityInfo LJIIJ;

    @SerializedName("cover_type")
    public final int LJIIJJI;

    @SerializedName("telephone")
    public final String LJIIL;

    @SerializedName("biz_src")
    public final int LJIILIIL;

    @SerializedName("commodity")
    public final PoiCommodity LJIILJJIL;

    @SerializedName("backend_type_name")
    public final String LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1615)) {
            return false;
        }
        AnonymousClass1615 anonymousClass1615 = (AnonymousClass1615) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1615.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1615.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1615.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1615.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1615.LJ) && Double.compare(this.LJFF, anonymousClass1615.LJFF) == 0 && Double.compare(this.LJI, anonymousClass1615.LJI) == 0 && Intrinsics.areEqual(this.LJII, anonymousClass1615.LJII) && this.LJIIIIZZ == anonymousClass1615.LJIIIIZZ && this.LJIIIZ == anonymousClass1615.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, anonymousClass1615.LJIIJ) && this.LJIIJJI == anonymousClass1615.LJIIJJI && Intrinsics.areEqual(this.LJIIL, anonymousClass1615.LJIIL) && this.LJIILIIL == anonymousClass1615.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, anonymousClass1615.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, anonymousClass1615.LJIILL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJFF);
        int i = (iHashCode4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.LJI);
        int i2 = (i + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        String str3 = this.LJII;
        int iHashCode5 = (((((i2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31;
        PoiActivityInfo poiActivityInfo = this.LJIIJ;
        int iHashCode6 = (((iHashCode5 + (poiActivityInfo == null ? 0 : poiActivityInfo.hashCode())) * 31) + this.LJIIJJI) * 31;
        String str4 = this.LJIIL;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIILIIL) * 31;
        PoiCommodity poiCommodity = this.LJIILJJIL;
        int iHashCode8 = (iHashCode7 + (poiCommodity == null ? 0 : poiCommodity.hashCode())) * 31;
        String str5 = this.LJIILL;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "PoiHalfCardInfoStruct(poiId=" + this.LIZ + ", poiName=" + this.LIZIZ + ", cover=" + this.LIZJ + ", longitude=" + this.LIZLLL + ", latitude=" + this.LJ + ", rating=" + this.LJFF + ", cost=" + this.LJI + ", poiSubtitle=" + this.LJII + ", poiSubtitleType=" + this.LJIIIIZZ + ", collectStat=" + this.LJIIIZ + ", poiActivityInfo=" + this.LJIIJ + ", coverType=" + this.LJIIJJI + ", telephone=" + this.LJIIL + ", source=" + this.LJIILIIL + ", poiCommodity=" + this.LJIILJJIL + ", backendTypeName=" + this.LJIILL + ')';
    }

    public AnonymousClass1615(String poiId, String poiName, UrlModel urlModel, String str, String str2, double d, double d2, String str3, int i, int i2, PoiActivityInfo poiActivityInfo, int i3, String str4, int i4, PoiCommodity poiCommodity, String str5) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(poiName, "poiName");
        this.LIZ = poiId;
        this.LIZIZ = poiName;
        this.LIZJ = urlModel;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = d;
        this.LJI = d2;
        this.LJII = str3;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
        this.LJIIJ = poiActivityInfo;
        this.LJIIJJI = i3;
        this.LJIIL = str4;
        this.LJIILIIL = i4;
        this.LJIILJJIL = poiCommodity;
        this.LJIILL = str5;
    }
}
