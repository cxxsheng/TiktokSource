package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hT2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209370hT2 {

    @SerializedName("abstract")
    public String LIZ;

    @SerializedName("aweme_id")
    public String LIZIZ;

    @SerializedName("bottom_source_info")
    public C960440azX LIZJ;

    @SerializedName("digg_count")
    public Integer LIZLLL;

    @SerializedName("doc_type")
    public String LJ;

    @SerializedName("id")
    public String LJFF;

    @SerializedName("is_filtered")
    public Boolean LJI;

    @SerializedName("schema")
    public String LJII;

    @SerializedName("site_name")
    public String LJIIIIZZ;

    @SerializedName("structured_showing_summary")
    public String LJIIIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJIIJ;

    @SerializedName("ref")
    public C390201Wv LJIIJJI;

    @SerializedName("text")
    public C412750G0g LJIIL;

    @SerializedName("type")
    public Integer LJIILIIL;

    @SerializedName("rich_media_meta")
    public C409240FuR LJIILJJIL;

    @SerializedName("meta_status")
    public C404470Fmk LJIILL;

    @SerializedName("user_icon_url")
    public String LJIILLIIL;

    @SerializedName("user_nick_name")
    public String LJIIZILJ;

    @SerializedName("url_struct")
    public C01RY LJIJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LJIJI;

    @SerializedName("user_auth")
    public C960450azY LJIJJ;

    @SerializedName("card_name")
    public String LJIJJLI;

    @SerializedName("ala_src")
    public String LJIL;

    @SerializedName("reference_inline")
    public final C1209440hT9 LJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209370hT2)) {
            return false;
        }
        C1209370hT2 c1209370hT2 = (C1209370hT2) obj;
        return Intrinsics.areEqual(this.LIZ, c1209370hT2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1209370hT2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1209370hT2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1209370hT2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1209370hT2.LJ) && Intrinsics.areEqual(this.LJFF, c1209370hT2.LJFF) && Intrinsics.areEqual(this.LJI, c1209370hT2.LJI) && Intrinsics.areEqual(this.LJII, c1209370hT2.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1209370hT2.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1209370hT2.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1209370hT2.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1209370hT2.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1209370hT2.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1209370hT2.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1209370hT2.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1209370hT2.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1209370hT2.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1209370hT2.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1209370hT2.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1209370hT2.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1209370hT2.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1209370hT2.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c1209370hT2.LJIL) && Intrinsics.areEqual(this.LJJ, c1209370hT2.LJJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C960440azX c960440azX = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c960440azX == null ? 0 : c960440azX.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        C390201Wv c390201Wv = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c390201Wv == null ? 0 : c390201Wv.hashCode())) * 31;
        C412750G0g c412750G0g = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (c412750G0g == null ? 0 : c412750G0g.hashCode())) * 31;
        Integer num2 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C409240FuR c409240FuR = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (c409240FuR == null ? 0 : c409240FuR.hashCode())) * 31;
        C404470Fmk c404470Fmk = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (c404470Fmk == null ? 0 : c404470Fmk.hashCode())) * 31;
        String str9 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        C01RY c01ry = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (c01ry == null ? 0 : c01ry.hashCode())) * 31;
        String str11 = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (str11 == null ? 0 : str11.hashCode())) * 31;
        C960450azY c960450azY = this.LJIJJ;
        int iHashCode21 = (iHashCode20 + (c960450azY == null ? 0 : c960450azY.hashCode())) * 31;
        String str12 = this.LJIJJLI;
        int iHashCode22 = (iHashCode21 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIL;
        int iHashCode23 = (iHashCode22 + (str13 == null ? 0 : str13.hashCode())) * 31;
        C1209440hT9 c1209440hT9 = this.LJJ;
        return iHashCode23 + (c1209440hT9 != null ? c1209440hT9.hashCode() : 0);
    }

    public final String toString() {
        return "GenerationSpan(abstract=" + this.LIZ + ", awemeId=" + this.LIZIZ + ", bottomSourceInfo=" + this.LIZJ + ", diggCount=" + this.LIZLLL + ", docType=" + this.LJ + ", id=" + this.LJFF + ", isFiltered=" + this.LJI + ", schema=" + this.LJII + ", siteName=" + this.LJIIIIZZ + ", structuredShowingSummary=" + this.LJIIIZ + ", title=" + this.LJIIJ + ", ref=" + this.LJIIJJI + ", text=" + this.LJIIL + ", type=" + this.LJIILIIL + ", richMediaMeta=" + this.LJIILJJIL + ", metaStatus=" + this.LJIILL + ", userIconUrl=" + this.LJIILLIIL + ", userNickName=" + this.LJIIZILJ + ", urlStruct=" + this.LJIJ + ", content=" + this.LJIJI + ", userAuth=" + this.LJIJJ + ", cardName=" + this.LJIJJLI + ", alaSrc=" + this.LJIL + ", referenceInline=" + this.LJJ + ')';
    }

    public final C404470Fmk LIZ() {
        return this.LJIILL;
    }

    public final C1209440hT9 LIZIZ() {
        return this.LJJ;
    }

    public final C409240FuR LIZJ() {
        return this.LJIILJJIL;
    }

    public final C412750G0g LIZLLL() {
        return this.LJIIL;
    }

    public final Integer LJ() {
        return this.LJIILIIL;
    }

    public final Boolean LJFF() {
        return this.LJI;
    }

    public C1209370hT2() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1209370hT2(String str, String str2, C960440azX c960440azX, Integer num, String str3, String str4, Boolean bool, String str5, String str6, String str7, String str8, C390201Wv c390201Wv, C412750G0g c412750G0g, Integer num2, C409240FuR c409240FuR, C404470Fmk c404470Fmk, String str9, String str10, C01RY c01ry, String str11, C960450azY c960450azY, String str12, String str13, C1209440hT9 c1209440hT9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c960440azX;
        this.LIZLLL = num;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = bool;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
        this.LJIIJJI = c390201Wv;
        this.LJIIL = c412750G0g;
        this.LJIILIIL = num2;
        this.LJIILJJIL = c409240FuR;
        this.LJIILL = c404470Fmk;
        this.LJIILLIIL = str9;
        this.LJIIZILJ = str10;
        this.LJIJ = c01ry;
        this.LJIJI = str11;
        this.LJIJJ = c960450azY;
        this.LJIJJLI = str12;
        this.LJIL = str13;
        this.LJJ = c1209440hT9;
    }
}
