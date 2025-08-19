package X;

import com.bytedance.locallife.host.share.CollectExtraParams;
import com.bytedance.locallife.host.share.ImExtraParams;
import com.bytedance.locallife.host.share.QrCodeShareInfo;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20688215qf {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("innerUrl")
    public final String LIZJ;

    @SerializedName("command_share_params")
    public final String LIZLLL;

    @SerializedName("im_extra")
    public ImExtraParams LJ;

    @SerializedName("shareTitle")
    public final String LJFF;

    @SerializedName("shareImage")
    public final String LJI;

    @SerializedName("isCollected")
    public final Boolean LJII;

    @SerializedName("collectPopLinkUrl")
    public final String LJIIIIZZ;

    @SerializedName("collectPopLinkText")
    public final String LJIIIZ;

    @SerializedName("collectPopText")
    public final String LJIIJ;

    @SerializedName("awe_type")
    public final String LJIIJJI;

    @SerializedName("link_share_desc")
    public final String LJIIL;

    @SerializedName("report_url")
    public final String LJIILIIL;

    @SerializedName("search_entry_style")
    public final String LJIILJJIL;

    @SerializedName("search_schema_prefix")
    public final String LJIILL;

    @SerializedName("qrcode_share_info")
    public final QrCodeShareInfo LJIILLIIL;

    @SerializedName("unify_poi_goods_share_ab")
    public final int LJIIZILJ;

    @SerializedName("collect_extra")
    public CollectExtraParams LJIJ;

    @SerializedName("show_search_icon_in_x")
    public final int LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20688215qf)) {
            return false;
        }
        C20688215qf c20688215qf = (C20688215qf) obj;
        return Intrinsics.areEqual(this.LIZ, c20688215qf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20688215qf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20688215qf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20688215qf.LIZLLL) && Intrinsics.areEqual(this.LJ, c20688215qf.LJ) && Intrinsics.areEqual(this.LJFF, c20688215qf.LJFF) && Intrinsics.areEqual(this.LJI, c20688215qf.LJI) && Intrinsics.areEqual(this.LJII, c20688215qf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20688215qf.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20688215qf.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20688215qf.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20688215qf.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c20688215qf.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c20688215qf.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c20688215qf.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c20688215qf.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c20688215qf.LJIILLIIL) && this.LJIIZILJ == c20688215qf.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c20688215qf.LJIJ) && this.LJIJI == c20688215qf.LJIJI;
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
        ImExtraParams imExtraParams = this.LJ;
        int iHashCode5 = (iHashCode4 + (imExtraParams == null ? 0 : imExtraParams.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        QrCodeShareInfo qrCodeShareInfo = this.LJIILLIIL;
        int iHashCode17 = (((iHashCode16 + (qrCodeShareInfo == null ? 0 : qrCodeShareInfo.hashCode())) * 31) + this.LJIIZILJ) * 31;
        CollectExtraParams collectExtraParams = this.LJIJ;
        return ((iHashCode17 + (collectExtraParams != null ? collectExtraParams.hashCode() : 0)) * 31) + this.LJIJI;
    }

    public final String toString() {
        return "HeaderButtonInfo(type=" + this.LIZ + ", url=" + this.LIZIZ + ", innerUrl=" + this.LIZJ + ", commandShareParams=" + this.LIZLLL + ", imExtraParams=" + this.LJ + ", shareTitle=" + this.LJFF + ", shareImage=" + this.LJI + ", isCollected=" + this.LJII + ", collectPopLinkUrl=" + this.LJIIIIZZ + ", collectPopLinkText=" + this.LJIIIZ + ", collectPopText=" + this.LJIIJ + ", aweType=" + this.LJIIJJI + ", linkShareDesc=" + this.LJIIL + ", reportUrl=" + this.LJIILIIL + ", searchEntryStyle=" + this.LJIILJJIL + ", searchSchemaPrefix=" + this.LJIILL + ", qrCodeShareInfo=" + this.LJIILLIIL + ", unifyPoiGoodsShareAb=" + this.LJIIZILJ + ", collectExtraParams=" + this.LJIJ + ", showSearchButtonInX=" + this.LJIJI + ')';
    }

    public final String LIZ() {
        return this.LJIIJJI;
    }

    public final CollectExtraParams LIZIZ() {
        return this.LJIJ;
    }

    public final String LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LJIIJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final ImExtraParams LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LJIIL;
    }

    public final QrCodeShareInfo LJIIIIZZ() {
        return this.LJIILLIIL;
    }

    public final String LJIIIZ() {
        return this.LJIILIIL;
    }

    public final String LJIIJ() {
        return this.LJIILJJIL;
    }

    public final String LJIIJJI() {
        return this.LJIILL;
    }

    public final String LJIIL() {
        return this.LJI;
    }

    public final String LJIILIIL() {
        return this.LJFF;
    }

    public final int LJIILJJIL() {
        return this.LJIJI;
    }

    public final String LJIILL() {
        return this.LIZ;
    }

    public final String LJIILLIIL() {
        return this.LIZIZ;
    }

    public final Boolean LJIIZILJ() {
        return this.LJII;
    }

    public C20688215qf() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, 0);
    }

    public C20688215qf(String str, String str2, String str3, String str4, ImExtraParams imExtraParams, String str5, String str6, Boolean bool, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, QrCodeShareInfo qrCodeShareInfo, int i, CollectExtraParams collectExtraParams, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = imExtraParams;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = bool;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
        this.LJIIJ = str9;
        this.LJIIJJI = str10;
        this.LJIIL = str11;
        this.LJIILIIL = str12;
        this.LJIILJJIL = str13;
        this.LJIILL = str14;
        this.LJIILLIIL = qrCodeShareInfo;
        this.LJIIZILJ = i;
        this.LJIJ = collectExtraParams;
        this.LJIJI = i2;
    }
}
