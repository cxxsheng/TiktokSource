package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165L, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C165L {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("should_add_gradient")
    public final boolean LIZIZ;

    @SerializedName("show_head_image")
    public final boolean LIZJ;

    @SerializedName("lynx_url")
    public final String LIZLLL;

    @SerializedName("lynx_data")
    public final JsonObject LJ;

    @SerializedName("album_bottom_bar_params")
    public final JsonObject LJFF;

    @SerializedName("trip_head_image_expand_opt")
    public final Integer LJI;

    @SerializedName("head_image_tag_opt")
    public final Boolean LJII;

    @SerializedName("show_album_text")
    public final Boolean LJIIIIZZ;

    @SerializedName("show_share_icon")
    public final Boolean LJIIIZ;

    @SerializedName("show_tag_lab")
    public final Boolean LJIIJ;

    @SerializedName("show_more_icon_only")
    public final Boolean LJIIJJI;

    @SerializedName("show_multi_pager")
    public final Boolean LJIIL;

    @SerializedName("anchor_pager_type")
    public final String LJIILIIL;

    @SerializedName("should_force_show")
    public final Boolean LJIILJJIL;

    @SerializedName("photo_page_tab_list")
    public final List<AlbumTabListModel> LJIILL;

    @SerializedName("poi_ui_enhance_content_style")
    public final Integer LJIILLIIL;

    @SerializedName("use_content_container")
    public final boolean LJIIZILJ;

    @SerializedName("tab_list")
    public final List<C20646115js> LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C165L)) {
            return false;
        }
        C165L c165l = (C165L) obj;
        return this.LIZ == c165l.LIZ && this.LIZIZ == c165l.LIZIZ && this.LIZJ == c165l.LIZJ && Intrinsics.areEqual(this.LIZLLL, c165l.LIZLLL) && Intrinsics.areEqual(this.LJ, c165l.LJ) && Intrinsics.areEqual(this.LJFF, c165l.LJFF) && Intrinsics.areEqual(this.LJI, c165l.LJI) && Intrinsics.areEqual(this.LJII, c165l.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c165l.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c165l.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c165l.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c165l.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c165l.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c165l.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c165l.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c165l.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c165l.LJIILLIIL) && this.LJIIZILJ == c165l.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c165l.LJIJ);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        JsonObject jsonObject = this.LJ;
        int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        JsonObject jsonObject2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LJII;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str2 = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool7 = this.LJIILJJIL;
        int iHashCode12 = (iHashCode11 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        List<AlbumTabListModel> list = this.LJIILL;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LJIILLIIL;
        int iHashCode14 = (((iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        List<C20646115js> list2 = this.LJIJ;
        return iHashCode14 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "PoiHeadImageData(type=" + this.LIZ + ", shouldAddGradient=" + this.LIZIZ + ", showHeadImage=" + this.LIZJ + ", lynxUrl=" + this.LIZLLL + ", lynxData=" + this.LJ + ", bottomBarParams=" + this.LJFF + ", tripHeadImageExpandOpt=" + this.LJI + ", headImageTagOpt=" + this.LJII + ", showAlbumText=" + this.LJIIIIZZ + ", showShareIcon=" + this.LJIIIZ + ", showTagLab=" + this.LJIIJ + ", showMoreIconOnly=" + this.LJIIJJI + ", showMultiPager=" + this.LJIIL + ", anchorPagerType=" + this.LJIILIIL + ", shouldForceShow=" + this.LJIILJJIL + ", photoTabList=" + this.LJIILL + ", poiUiEnhanceContentStyle=" + this.LJIILLIIL + ", useContentContainer=" + this.LJIIZILJ + ", contentTabList=" + this.LJIJ + ')';
    }

    public final JsonObject LIZ() {
        return this.LJFF;
    }

    public final List<C20646115js> LIZIZ() {
        return this.LJIJ;
    }

    public final Boolean LIZJ() {
        return this.LJII;
    }

    public final JsonObject LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final List<AlbumTabListModel> LJFF() {
        return this.LJIILL;
    }

    public final Integer LJI() {
        return this.LJIILLIIL;
    }

    public final boolean LJII() {
        return this.LIZIZ;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    public final Boolean LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJ() {
        return this.LIZJ;
    }

    public final Boolean LJIIJJI() {
        return this.LJIIIZ;
    }

    public final Boolean LJIIL() {
        return this.LJIIJ;
    }

    public final Integer LJIILIIL() {
        return this.LJI;
    }

    public final int LJIILJJIL() {
        return this.LIZ;
    }

    public final boolean LJIILL() {
        return this.LJIIZILJ;
    }

    public C165L() {
        this(0, false, true, null, null, null, null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, null, 1, false, null);
    }

    public C165L(int i, boolean z, boolean z2, String str, JsonObject jsonObject, JsonObject jsonObject2, Integer num, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str2, Boolean bool7, List<AlbumTabListModel> list, Integer num2, boolean z3, List<C20646115js> list2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = str;
        this.LJ = jsonObject;
        this.LJFF = jsonObject2;
        this.LJI = num;
        this.LJII = bool;
        this.LJIIIIZZ = bool2;
        this.LJIIIZ = bool3;
        this.LJIIJ = bool4;
        this.LJIIJJI = bool5;
        this.LJIIL = bool6;
        this.LJIILIIL = str2;
        this.LJIILJJIL = bool7;
        this.LJIILL = list;
        this.LJIILLIIL = num2;
        this.LJIIZILJ = z3;
        this.LJIJ = list2;
    }
}
