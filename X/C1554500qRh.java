package X;

import O.O;
import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554500qRh {
    public static final /* synthetic */ int LJIILJJIL = 0;

    @SerializedName("web_url")
    public final String LIZ;

    @SerializedName("web_title")
    public final String LIZIZ;

    @SerializedName("open_url")
    public final String LIZJ;

    @SerializedName("mp_url")
    public final String LIZLLL;

    @SerializedName("type")
    public final String LJ;

    @SerializedName("creative_id")
    public final long LJFF;

    @SerializedName("log_extra")
    public final String LJI;

    @SerializedName("download_url")
    public final String LJII;

    @SerializedName("link_mode")
    public final int LJIIIIZZ;

    @SerializedName("download_mode")
    public final int LJIIIZ;

    @SerializedName(Constants.PACKAGE_NAME)
    public final String LJIIJ;

    @SerializedName("app_name")
    public final String LJIIJJI;

    @SerializedName("app_icon")
    public final String LJIIL;

    @SerializedName("wc_miniapp_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554500qRh)) {
            return false;
        }
        C1554500qRh c1554500qRh = (C1554500qRh) obj;
        return Intrinsics.areEqual(this.LIZ, c1554500qRh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554500qRh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1554500qRh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1554500qRh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1554500qRh.LJ) && this.LJFF == c1554500qRh.LJFF && Intrinsics.areEqual(this.LJI, c1554500qRh.LJI) && Intrinsics.areEqual(this.LJII, c1554500qRh.LJII) && this.LJIIIIZZ == c1554500qRh.LJIIIIZZ && this.LJIIIZ == c1554500qRh.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1554500qRh.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1554500qRh.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1554500qRh.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1554500qRh.LJIILIIL);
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
        String str5 = this.LJ;
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (i + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode7 = (((((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31;
        String str8 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILIIL;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        return O.C("SifRouterParams(webUrl=", this.LIZ, ", webTitle=", this.LIZIZ, ", openUrl=", this.LIZJ, ", mpUrl=", this.LIZLLL, ", type=", this.LJ, ", creativeId=", Long.valueOf(this.LJFF), ", logExtra=", this.LJI, ", downloadUrl=", this.LJII, ", linkMode=", Integer.valueOf(this.LJIIIIZZ), ", downloadMode=", Integer.valueOf(this.LJIIIZ), ", packageName=", this.LJIIJ, ", appName=", this.LJIIJJI, ", appIcon=", this.LJIIL, ", wcMiniAppInfo=", this.LJIILIIL, ')');
    }

    public C1554500qRh(String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, int i, int i2, String str8, String str9, String str10, String str11) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = j;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
        this.LJIIJ = str8;
        this.LJIIJJI = str9;
        this.LJIIL = str10;
        this.LJIILIIL = str11;
    }
}
