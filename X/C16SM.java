package X;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16SM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16SM {

    @SerializedName("btns")
    public final List<C20688115qe> LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("backgroundColor")
    public final String LIZJ;

    @SerializedName("title_content_style")
    public final String LIZLLL;

    @SerializedName("title_tabs")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final List<C20818816Rz> LJ;

    @SerializedName("force_bottom_elevator")
    public final Boolean LJFF;

    @SerializedName("adjust_content_height")
    public final Boolean LJI;

    @SerializedName("gd_half_screen_stable_btn")
    public final Integer LJII;

    @SerializedName("view_info")
    public final C20817516Rm LJIIIIZZ;

    @SerializedName("share_panel_request_params")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LJIIIZ;

    @SerializedName("share_bubble_info")
    public final C16SS LJIIJ;

    @SerializedName("share_tag_info")
    public final C16SY LJIIJJI;

    @SerializedName("marketing_share_info")
    public final C16SW LJIIL;

    @SerializedName("tabMode")
    public final Boolean LJIILIIL;

    @SerializedName("multiSkuInfo")
    public final Object LJIILJJIL;

    @SerializedName("multiSkuTabUrl")
    public final String LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16SM)) {
            return false;
        }
        C16SM c16sm = (C16SM) obj;
        return Intrinsics.areEqual(this.LIZ, c16sm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16sm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16sm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16sm.LIZLLL) && Intrinsics.areEqual(this.LJ, c16sm.LJ) && Intrinsics.areEqual(this.LJFF, c16sm.LJFF) && Intrinsics.areEqual(this.LJI, c16sm.LJI) && Intrinsics.areEqual(this.LJII, c16sm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c16sm.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c16sm.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c16sm.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c16sm.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c16sm.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c16sm.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c16sm.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c16sm.LJIILL);
    }

    public final int hashCode() {
        List<C20688115qe> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C20818816Rz> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        C20817516Rm c20817516Rm = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c20817516Rm == null ? 0 : c20817516Rm.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C16SS c16ss = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c16ss == null ? 0 : c16ss.hashCode())) * 31;
        C16SY c16sy = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c16sy == null ? 0 : c16sy.hashCode())) * 31;
        C16SW c16sw = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (c16sw == null ? 0 : c16sw.hashCode())) * 31;
        Boolean bool3 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Object obj = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str5 = this.LJIILL;
        return iHashCode15 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "HeaderData(buttons=" + this.LIZ + ", title=" + this.LIZIZ + ", backgroundColor=" + this.LIZJ + ", titleContentStyle=" + this.LIZLLL + ", titleTabs=" + this.LJ + ", forceBottomElevator=" + this.LJFF + ", adjustContentHeight=" + this.LJI + ", iconDisplayType=" + this.LJII + ", viewInfo=" + this.LJIIIIZZ + ", sharePanelRequestParams=" + this.LJIIIZ + ", couponShareBubbleInfo=" + this.LJIIJ + ", couponShareTagInfo=" + this.LJIIJJI + ", marketingShareInfo=" + this.LJIIL + ", tabMode=" + this.LJIILIIL + ", multiSkuInfo=" + this.LJIILJJIL + ", multiSkuTabUrl=" + this.LJIILL + ')';
    }

    public final Boolean LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final List<C20688115qe> LIZJ() {
        return this.LIZ;
    }

    public final C16SS LIZLLL() {
        return this.LJIIJ;
    }

    public final C16SY LJ() {
        return this.LJIIJJI;
    }

    public final Boolean LJFF() {
        return this.LJFF;
    }

    public final Integer LJI() {
        return this.LJII;
    }

    public final C16SW LJII() {
        return this.LJIIL;
    }

    public final Object LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    public final String LJIIIZ() {
        return this.LJIILL;
    }

    public final String LJIIJ() {
        return this.LJIIIZ;
    }

    public final Boolean LJIIJJI() {
        return this.LJIILIIL;
    }

    public final String LJIIL() {
        return this.LIZIZ;
    }

    public final String LJIILIIL() {
        return this.LIZLLL;
    }

    public final List<C20818816Rz> LJIILJJIL() {
        return this.LJ;
    }

    public final C20817516Rm LJIILL() {
        return this.LJIIIIZZ;
    }

    public C16SM() {
        this(null, null, null, null, null, null, null, 0, null, null, null, null, null, Boolean.FALSE, null, null);
    }

    public C16SM(List<C20688115qe> list, String str, String str2, String str3, List<C20818816Rz> list2, Boolean bool, Boolean bool2, Integer num, C20817516Rm c20817516Rm, String str4, C16SS c16ss, C16SY c16sy, C16SW c16sw, Boolean bool3, Object obj, String str5) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = list2;
        this.LJFF = bool;
        this.LJI = bool2;
        this.LJII = num;
        this.LJIIIIZZ = c20817516Rm;
        this.LJIIIZ = str4;
        this.LJIIJ = c16ss;
        this.LJIIJJI = c16sy;
        this.LJIIL = c16sw;
        this.LJIILIIL = bool3;
        this.LJIILJJIL = obj;
        this.LJIILL = str5;
    }
}
