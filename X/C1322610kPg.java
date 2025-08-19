package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322610kPg {

    @SerializedName("gecko_channel_id")
    public final String LIZ;

    @SerializedName("image_name")
    public final String LIZIZ;

    @SerializedName("lottie_name")
    public final String LIZJ;

    @SerializedName("titles")
    public final List<C1316830kGM> LIZLLL;

    @SerializedName("left_button_title")
    public final String LJ;

    @SerializedName("right_button_title")
    public final String LJFF;

    @SerializedName("options")
    public final List<Integer> LJI;

    @SerializedName("default_option")
    public final Integer LJII;

    @SerializedName("option_text_color")
    public final String LJIIIIZZ;

    @SerializedName("background_color")
    public final String LJIIIZ;

    @SerializedName("slider_color")
    public final List<String> LJIIJ;

    @SerializedName("option_bg_color")
    public final List<String> LJIIJJI;

    @SerializedName("link_text")
    public final String LJIIL;

    @SerializedName("link_text_keyword")
    public final String LJIILIIL;

    @SerializedName("link_text_schema")
    public final String LJIILJJIL;

    @SerializedName("video_name")
    public final String LJIILL;

    @SerializedName("background_image")
    public final String LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1322610kPg)) {
            return false;
        }
        C1322610kPg c1322610kPg = (C1322610kPg) obj;
        return Intrinsics.areEqual(this.LIZ, c1322610kPg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1322610kPg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1322610kPg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1322610kPg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1322610kPg.LJ) && Intrinsics.areEqual(this.LJFF, c1322610kPg.LJFF) && Intrinsics.areEqual(this.LJI, c1322610kPg.LJI) && Intrinsics.areEqual(this.LJII, c1322610kPg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1322610kPg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1322610kPg.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1322610kPg.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1322610kPg.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1322610kPg.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1322610kPg.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1322610kPg.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1322610kPg.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1322610kPg.LJIILLIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C1316830kGM> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<Integer> list2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<String> list3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str8 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIILLIIL;
        return iHashCode16 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        return "HalfPopupStyle(geckoChannelId=" + this.LIZ + ", imageName=" + this.LIZIZ + ", lottieName=" + this.LIZJ + ", titles=" + this.LIZLLL + ", leftButtonTitle=" + this.LJ + ", rightButtonTitle=" + this.LJFF + ", options=" + this.LJI + ", defaultOption=" + this.LJII + ", optionTextColor=" + this.LJIIIIZZ + ", backgroundColor=" + this.LJIIIZ + ", sliderColors=" + this.LJIIJ + ", optionBgColors=" + this.LJIIJJI + ", linkText=" + this.LJIIL + ", linkTextKeyword=" + this.LJIILIIL + ", linkTextSchema=" + this.LJIILJJIL + ", videoName=" + this.LJIILL + ", backgroundImage=" + this.LJIILLIIL + ')';
    }

    public final String LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIILLIIL;
    }

    public final Integer LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJIIL;
    }

    public final String LJII() {
        return this.LJIILIIL;
    }

    public final String LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public final List<String> LJIIJ() {
        return this.LJIIJJI;
    }

    public final String LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final List<Integer> LJIIL() {
        return this.LJI;
    }

    public final String LJIILIIL() {
        return this.LJFF;
    }

    public final List<String> LJIILJJIL() {
        return this.LJIIJ;
    }

    public final List<C1316830kGM> LJIILL() {
        return this.LIZLLL;
    }

    public final String LJIILLIIL() {
        return this.LJIILL;
    }

    public C1322610kPg() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1322610kPg(String str, String str2, String str3, List<C1316830kGM> list, String str4, String str5, List<Integer> list2, Integer num, String str6, String str7, List<String> list3, List<String> list4, String str8, String str9, String str10, String str11, String str12) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = list2;
        this.LJII = num;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = list3;
        this.LJIIJJI = list4;
        this.LJIIL = str8;
        this.LJIILIIL = str9;
        this.LJIILJJIL = str10;
        this.LJIILL = str11;
        this.LJIILLIIL = str12;
    }
}
