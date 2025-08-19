package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ZF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZF {

    @SerializedName("link_type")
    public final Integer LIZ;

    @SerializedName("uri")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("sub_title")
    public final String LIZLLL;

    @SerializedName("image")
    public final String LJ;

    @SerializedName("url")
    public final String LJFF;

    @SerializedName("price")
    public final String LJI;

    @SerializedName("create_time")
    public final Long LJII;

    @SerializedName("data")
    public final String LJIIIIZZ;

    @SerializedName("origin_price")
    public final String LJIIIZ;

    @SerializedName("unique_key")
    public final String LJIIJ;

    @SerializedName("is_common_tool")
    public final Boolean LJIIJJI;

    @SerializedName("dark_icon_url")
    public final String LJIIL;

    @SerializedName("dark_selected_icon_url")
    public final String LJIILIIL;

    @SerializedName("light_icon_url")
    public final String LJIILJJIL;

    @SerializedName("light_selected_icon_url")
    public final String LJIILL;

    @SerializedName("post_aweme_data")
    public String LJIILLIIL;

    @SerializedName("menu_key")
    public final String LJIIZILJ;
    public transient Integer LJIJ;

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l = this.LJII;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str10 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.LJIIZILJ;
        return iHashCode17 + (str15 != null ? str15.hashCode() : 0);
    }

    public final String toString() {
        return "MarketingToolStruct(linkType=" + this.LIZ + ", uri=" + this.LIZIZ + ", title=" + this.LIZJ + ", subTitle=" + this.LIZLLL + ", image=" + this.LJ + ", url=" + this.LJFF + ", price=" + this.LJI + ", createTime=" + this.LJII + ", data=" + this.LJIIIIZZ + ", originPrice=" + this.LJIIIZ + ", uniqueKey=" + this.LJIIJ + ", isCommonTool=" + this.LJIIJJI + ", darkIconUrl=" + this.LJIIL + ", darkSelectedIconUrl=" + this.LJIILIIL + ", lightIconUrl=" + this.LJIILJJIL + ", lightSelectedIconUrl=" + this.LJIILL + ", postAwemeData=" + this.LJIILLIIL + ", menuKey=" + this.LJIIZILJ + ')';
    }

    public final String LIZ() {
        return this.LJIIL;
    }

    public final String LIZIZ() {
        return this.LJIILIIL;
    }

    public final String LIZJ() {
        return this.LJIILJJIL;
    }

    public final String LIZLLL() {
        return this.LJIILL;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJIIZILJ;
    }

    public final String LJI() {
        return this.LJIILLIIL;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    public final String LJIIIZ() {
        return this.LIZIZ;
    }

    public final Boolean LJIIJ() {
        return this.LJIIJJI;
    }

    public final void LJIIJJI(String str) {
        this.LJIILLIIL = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C16ZF) {
            return Intrinsics.areEqual(this.LJIIJ, ((C16ZF) obj).LJIIJ);
        }
        return super.equals(obj);
    }

    public C16ZF(Integer num, String str, String str2, String str3, String str4, String str5, String str6, Long l, String str7, String str8, String str9, Boolean bool, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = l;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
        this.LJIIJ = str9;
        this.LJIIJJI = bool;
        this.LJIIL = str10;
        this.LJIILIIL = str11;
        this.LJIILJJIL = str12;
        this.LJIILL = str13;
        this.LJIILLIIL = str14;
        this.LJIIZILJ = str15;
    }
}
