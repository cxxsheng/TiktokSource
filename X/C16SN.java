package X;

import com.bytedance.locallife.common.adapter.JsonToStringAdapter;
import com.bytedance.locallife.common.adapter.StringJsonAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16SN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16SN {

    @SerializedName("btns")
    public final List<C20688215qf> LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("backgroundColor")
    public final String LIZJ;

    @SerializedName("title_content_style")
    public final String LIZLLL;

    @SerializedName("title_tabs")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final List<C20818716Ry> LJ;

    @SerializedName("force_bottom_elevator")
    public final Boolean LJFF;

    @SerializedName("adjust_content_height")
    public final Boolean LJI;

    @SerializedName("gd_half_screen_stable_btn")
    public final Integer LJII;

    @SerializedName("view_info")
    public final C20817416Rl LJIIIIZZ;

    @SerializedName("share_panel_request_params")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LJIIIZ;

    @SerializedName("share_bubble_info")
    public final C16SR LJIIJ;

    @SerializedName("share_tag_info")
    public final C16SX LJIIJJI;

    @SerializedName("marketing_share_info")
    public final C16SV LJIIL;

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
        if (!(obj instanceof C16SN)) {
            return false;
        }
        C16SN c16sn = (C16SN) obj;
        return Intrinsics.areEqual(this.LIZ, c16sn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16sn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16sn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16sn.LIZLLL) && Intrinsics.areEqual(this.LJ, c16sn.LJ) && Intrinsics.areEqual(this.LJFF, c16sn.LJFF) && Intrinsics.areEqual(this.LJI, c16sn.LJI) && Intrinsics.areEqual(this.LJII, c16sn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c16sn.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c16sn.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c16sn.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c16sn.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c16sn.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c16sn.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c16sn.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c16sn.LJIILL);
    }

    public final int hashCode() {
        List<C20688215qf> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C20818716Ry> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        C20817416Rl c20817416Rl = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c20817416Rl == null ? 0 : c20817416Rl.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C16SR c16sr = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c16sr == null ? 0 : c16sr.hashCode())) * 31;
        C16SX c16sx = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c16sx == null ? 0 : c16sx.hashCode())) * 31;
        C16SV c16sv = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (c16sv == null ? 0 : c16sv.hashCode())) * 31;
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

    public final List<C20688215qf> LIZJ() {
        return this.LIZ;
    }

    public final C16SR LIZLLL() {
        return this.LJIIJ;
    }

    public final C16SX LJ() {
        return this.LJIIJJI;
    }

    public final Boolean LJFF() {
        return this.LJFF;
    }

    public final Integer LJI() {
        return this.LJII;
    }

    public final C16SV LJII() {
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

    public final List<C20818716Ry> LJIILJJIL() {
        return this.LJ;
    }

    public final C20817416Rl LJIILL() {
        return this.LJIIIIZZ;
    }

    public C16SN() {
        this(null, null, null, null, null, null, null, 0, null, null, null, null, null, Boolean.FALSE, null, null);
    }

    public C16SN(List<C20688215qf> list, String str, String str2, String str3, List<C20818716Ry> list2, Boolean bool, Boolean bool2, Integer num, C20817416Rl c20817416Rl, String str4, C16SR c16sr, C16SX c16sx, C16SV c16sv, Boolean bool3, Object obj, String str5) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = list2;
        this.LJFF = bool;
        this.LJI = bool2;
        this.LJII = num;
        this.LJIIIIZZ = c20817416Rl;
        this.LJIIIZ = str4;
        this.LJIIJ = c16sr;
        this.LJIIJJI = c16sx;
        this.LJIIL = c16sv;
        this.LJIILIIL = bool3;
        this.LJIILJJIL = obj;
        this.LJIILL = str5;
    }
}
