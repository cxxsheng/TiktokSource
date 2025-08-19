package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ET, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11ET {

    @SerializedName("title_content")
    public final String LIZ;

    @SerializedName("sub_title_content")
    public final String LIZIZ;

    @SerializedName("jump_url")
    public final String LIZJ;

    @SerializedName("button_text")
    public final String LIZLLL;

    @SerializedName("icon")
    public final UrlModel LJ;

    @SerializedName("background_picture")
    public final UrlModel LJFF;

    @SerializedName("guide_id")
    public final Long LJI;

    @SerializedName("hot_jump_url")
    public final String LJII;

    @SerializedName("dark_icon")
    public final UrlModel LJIIIIZZ;

    @SerializedName("sub_title_content_light")
    public final String LJIIIZ;

    @SerializedName("sub_title_content_dark")
    public final String LJIIJ;

    @SerializedName("publish_guide_tip_button_action_type")
    public final int LJIIJJI;

    @SerializedName("half_screen_popup_info")
    public final C368280EPf LJIIL;

    @SerializedName("guide_type")
    public final String LJIILIIL;

    @SerializedName("task_info")
    public final C19501111Be LJIILJJIL;

    @SerializedName("event_tracking")
    public final String LJIILL;

    @SerializedName("event_key")
    public final String LJIILLIIL;

    @SerializedName("client_control")
    public final C368260EPd LJIIZILJ;

    @SerializedName("transparent_transmission_data")
    public final String LJIJ;

    @SerializedName("hit_exit_optimize")
    public final Boolean LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11ET)) {
            return false;
        }
        C11ET c11et = (C11ET) obj;
        return Intrinsics.areEqual(this.LIZ, c11et.LIZ) && Intrinsics.areEqual(this.LIZIZ, c11et.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c11et.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c11et.LIZLLL) && Intrinsics.areEqual(this.LJ, c11et.LJ) && Intrinsics.areEqual(this.LJFF, c11et.LJFF) && Intrinsics.areEqual(this.LJI, c11et.LJI) && Intrinsics.areEqual(this.LJII, c11et.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c11et.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c11et.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c11et.LJIIJ) && this.LJIIJJI == c11et.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c11et.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c11et.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c11et.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c11et.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c11et.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c11et.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c11et.LJIJ) && Intrinsics.areEqual(this.LJIJI, c11et.LJIJI);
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
        UrlModel urlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UrlModel urlModel3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJ;
        int iHashCode11 = (((iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.LJIIJJI) * 31;
        C368280EPf c368280EPf = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (c368280EPf == null ? 0 : c368280EPf.hashCode())) * 31;
        String str8 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        C19501111Be c19501111Be = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (c19501111Be == null ? 0 : c19501111Be.hashCode())) * 31;
        String str9 = this.LJIILL;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILLIIL;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        C368260EPd c368260EPd = this.LJIIZILJ;
        int iHashCode17 = (iHashCode16 + (c368260EPd == null ? 0 : c368260EPd.hashCode())) * 31;
        String str11 = this.LJIJ;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool = this.LJIJI;
        return iHashCode18 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "PublishGuideTip(titleContent=" + this.LIZ + ", subTitleContent=" + this.LIZIZ + ", jumpUrl=" + this.LIZJ + ", buttonText=" + this.LIZLLL + ", icon=" + this.LJ + ", backgroundPicture=" + this.LJFF + ", guideId=" + this.LJI + ", jumpUrl2=" + this.LJII + ", darkIcon=" + this.LJIIIIZZ + ", subTitleContentLight=" + this.LJIIIZ + ", subTitleContentDark=" + this.LJIIJ + ", buttonActionType=" + this.LJIIJJI + ", halfScreenPopupInfo=" + this.LJIIL + ", guideType=" + this.LJIILIIL + ", taskInfo=" + this.LJIILJJIL + ", eventTracking=" + this.LJIILL + ", eventKey=" + this.LJIILLIIL + ", clientControl=" + this.LJIIZILJ + ", transparentTransmissionData=" + this.LJIJ + ", hitExitOptimize=" + this.LJIJI + ')';
    }

    public final UrlModel LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJIIJJI;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final C368260EPd LIZLLL() {
        return this.LJIIZILJ;
    }

    public final UrlModel LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJIILL;
    }

    public final Long LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LJIILIIL;
    }

    public final C368280EPf LJIIIIZZ() {
        return this.LJIIL;
    }

    public final Boolean LJIIIZ() {
        return this.LJIJI;
    }

    public final UrlModel LJIIJ() {
        return this.LJ;
    }

    public final String LJIIJJI() {
        return this.LIZJ;
    }

    public final String LJIIL() {
        return this.LJII;
    }

    public final String LJIILIIL() {
        return this.LIZIZ;
    }

    public final String LJIILJJIL() {
        return this.LJIIJ;
    }

    public final String LJIILL() {
        return this.LJIIIZ;
    }

    public final C19501111Be LJIILLIIL() {
        return this.LJIILJJIL;
    }

    public final String LJIIZILJ() {
        return this.LIZ;
    }

    public final String LJIJ() {
        return this.LJIJ;
    }

    public C11ET() {
        this(null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null);
    }

    public C11ET(String str, String str2, String str3, String str4, UrlModel urlModel, UrlModel urlModel2, Long l, String str5, UrlModel urlModel3, String str6, String str7, int i, C368280EPf c368280EPf, String str8, C19501111Be c19501111Be, String str9, String str10, C368260EPd c368260EPd, String str11, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = urlModel;
        this.LJFF = urlModel2;
        this.LJI = l;
        this.LJII = str5;
        this.LJIIIIZZ = urlModel3;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
        this.LJIIJJI = i;
        this.LJIIL = c368280EPf;
        this.LJIILIIL = str8;
        this.LJIILJJIL = c19501111Be;
        this.LJIILL = str9;
        this.LJIILLIIL = str10;
        this.LJIIZILJ = c368260EPd;
        this.LJIJ = str11;
        this.LJIJI = bool;
    }
}
