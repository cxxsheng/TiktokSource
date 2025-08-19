package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19BU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19BU {

    @SerializedName("video_id")
    public String LIZ;

    @SerializedName("image_id")
    public String LIZIZ;

    @SerializedName("room_id")
    public String LIZJ;

    @SerializedName("ad_id")
    public String LIZLLL;

    @SerializedName("adv_id")
    public String LJ;

    @SerializedName("aweme_advertiser_uid")
    public String LJFF;

    @SerializedName("cust_id")
    public String LJI;

    @SerializedName("ad_third_industry_id")
    public String LJII;

    @SerializedName("app_name")
    public String LJIIIIZZ;

    @SerializedName("pkg_name")
    public String LJIIIZ;

    @SerializedName("product_id")
    public String LJIIJ;

    @SerializedName("a_id")
    public String LJIIJJI;

    @SerializedName("list_index")
    public String LJIIL;

    @SerializedName("system_origin")
    public String LJIILIIL;

    public final void LJII() {
        this.LIZIZ = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19BU)) {
            return false;
        }
        C19BU c19bu = (C19BU) obj;
        return Intrinsics.areEqual(this.LIZ, c19bu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19bu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19bu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19bu.LIZLLL) && Intrinsics.areEqual(this.LJ, c19bu.LJ) && Intrinsics.areEqual(this.LJFF, c19bu.LJFF) && Intrinsics.areEqual(this.LJI, c19bu.LJI) && Intrinsics.areEqual(this.LJII, c19bu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19bu.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19bu.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19bu.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19bu.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19bu.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19bu.LJIILIIL);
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIILIIL;
        return iHashCode13 + (str14 != null ? str14.hashCode() : 0);
    }

    public final String toString() {
        return O.C("AdItemData(video_id=", this.LIZ, ", image_id=", this.LIZIZ, ", room_id=", this.LIZJ, ", ad_id=", this.LIZLLL, ", adv_id=", this.LJ, ", aweme_advertiser_uid=", this.LJFF, ", cust_id=", this.LJI, ", ad_third_industry_id=", this.LJII, ", app_name=", this.LJIIIIZZ, ", pkg_name=", this.LJIIIZ, ", product_id=", this.LJIIJ, ", a_id=", this.LJIIJJI, ", list_index=", this.LJIIL, ", system_origin=", this.LJIILIIL, ')');
    }

    public C19BU() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LIZ(String str) {
        this.LJIIJJI = str;
    }

    public final void LIZIZ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZJ(String str) {
        this.LJII = str;
    }

    public final void LIZLLL(String str) {
        this.LJ = str;
    }

    public final void LJ(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJFF(String str) {
        this.LJFF = str;
    }

    public final void LJI(String str) {
        this.LJI = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LJIIIZ = str;
    }

    public final void LJIIIZ(String str) {
        this.LJIIJ = str;
    }

    public final void LJIIJ(String str) {
        this.LIZJ = str;
    }

    public final void LJIIJJI(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIIL(String str) {
        this.LIZ = str;
    }

    public C19BU(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = str11;
        this.LJIIJJI = str12;
        this.LJIIL = str13;
        this.LJIILIIL = str14;
    }
}
