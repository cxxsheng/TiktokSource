package X;

import com.bytedance.locallife.model.poi.resp.PoiDistanceModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1640, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1640 {

    @SerializedName("left_items")
    public final List<Object> LIZ;

    @SerializedName("right_items")
    public final List<Object> LIZIZ;

    @SerializedName("rich_info")
    public final C19906812nv LIZJ;

    @SerializedName("more_option_items")
    public final List<C0WZ5> LIZLLL;

    @SerializedName("more_option_pop_schema")
    public final String LJ;

    @SerializedName("poi_feedback_icon")
    public final C20209713vg LJFF;

    @SerializedName("poi_image_upload_icon")
    public final C20209713vg LJI;

    @SerializedName("user_type")
    public final String LJII;

    @SerializedName("navi_action_group")
    public final JsonObject LJIIIIZZ;

    @SerializedName("navi_bg_start_offset")
    public final PoiDistanceModel LJIIIZ;

    @SerializedName("navi_bg_end_offset")
    public final PoiDistanceModel LJIIJ;

    @SerializedName("navi_icon_change_offset")
    public final PoiDistanceModel LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1640)) {
            return false;
        }
        AnonymousClass1640 anonymousClass1640 = (AnonymousClass1640) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1640.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1640.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1640.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1640.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1640.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass1640.LJFF) && Intrinsics.areEqual(this.LJI, anonymousClass1640.LJI) && Intrinsics.areEqual(this.LJII, anonymousClass1640.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, anonymousClass1640.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, anonymousClass1640.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, anonymousClass1640.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, anonymousClass1640.LJIIJJI);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Object> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C19906812nv c19906812nv = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19906812nv == null ? 0 : c19906812nv.hashCode())) * 31;
        List<C0WZ5> list3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        C20209713vg c20209713vg = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c20209713vg == null ? 0 : c20209713vg.hashCode())) * 31;
        C20209713vg c20209713vg2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c20209713vg2 == null ? 0 : c20209713vg2.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonObject jsonObject = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        PoiDistanceModel poiDistanceModel = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (poiDistanceModel == null ? 0 : poiDistanceModel.hashCode())) * 31;
        PoiDistanceModel poiDistanceModel2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (poiDistanceModel2 == null ? 0 : poiDistanceModel2.hashCode())) * 31;
        PoiDistanceModel poiDistanceModel3 = this.LJIIJJI;
        return iHashCode11 + (poiDistanceModel3 != null ? poiDistanceModel3.hashCode() : 0);
    }

    public final String toString() {
        return "PoiDetailNavigationData(leftItems=" + this.LIZ + ", rightItems=" + this.LIZIZ + ", richInfo=" + this.LIZJ + ", moreOptionItems=" + this.LIZLLL + ", morePopSchema=" + this.LJ + ", poiFeedbackIcon=" + this.LJFF + ", poiImageUploadIcon=" + this.LJI + ", userType=" + this.LJII + ", naviActionGroup=" + this.LJIIIIZZ + ", naviBgStartOffset=" + this.LJIIIZ + ", naviBgEndOffset=" + this.LJIIJ + ", naviIconChangeOffset=" + this.LJIIJJI + ')';
    }

    public final List<C0WZ5> LIZ() {
        return this.LIZLLL;
    }

    public final JsonObject LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final PoiDistanceModel LIZJ() {
        return this.LJIIJ;
    }

    public final PoiDistanceModel LIZLLL() {
        return this.LJIIIZ;
    }

    public final PoiDistanceModel LJ() {
        return this.LJIIJJI;
    }

    public final C20209713vg LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LJII;
    }

    public AnonymousClass1640() {
        this(null, null, null, null, null, new C20209713vg(Boolean.FALSE, null, null, null), new C20209713vg(Boolean.FALSE, null, null, null), null, null, null, null, null);
    }

    public AnonymousClass1640(List<Object> list, List<Object> list2, C19906812nv c19906812nv, List<C0WZ5> list3, String str, C20209713vg c20209713vg, C20209713vg c20209713vg2, String str2, JsonObject jsonObject, PoiDistanceModel poiDistanceModel, PoiDistanceModel poiDistanceModel2, PoiDistanceModel poiDistanceModel3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = c19906812nv;
        this.LIZLLL = list3;
        this.LJ = str;
        this.LJFF = c20209713vg;
        this.LJI = c20209713vg2;
        this.LJII = str2;
        this.LJIIIIZZ = jsonObject;
        this.LJIIIZ = poiDistanceModel;
        this.LJIIJ = poiDistanceModel2;
        this.LJIIJJI = poiDistanceModel3;
    }
}
