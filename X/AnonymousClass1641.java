package X;

import com.bytedance.locallife.model.poi.resp.PoiDistanceModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1641, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1641 {

    @SerializedName("more_option_items")
    public final List<C0WZ5> LIZ;

    @SerializedName("rich_info")
    public final C19906812nv LIZIZ;

    @SerializedName("more_option_pop_schema")
    public final String LIZJ;

    @SerializedName("poi_feedback_icon")
    public final C20209713vg LIZLLL;

    @SerializedName("poi_image_upload_icon")
    public final C20209713vg LJ;

    @SerializedName("user_type")
    public final String LJFF;

    @SerializedName("navi_action_group")
    public final JsonObject LJI;

    @SerializedName("navi_start_offset")
    public final PoiDistanceModel LJII;

    @SerializedName("navi_end_offset")
    public final PoiDistanceModel LJIIIIZZ;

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
        if (!(obj instanceof AnonymousClass1641)) {
            return false;
        }
        AnonymousClass1641 anonymousClass1641 = (AnonymousClass1641) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1641.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1641.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1641.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1641.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1641.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass1641.LJFF) && Intrinsics.areEqual(this.LJI, anonymousClass1641.LJI) && Intrinsics.areEqual(this.LJII, anonymousClass1641.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, anonymousClass1641.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, anonymousClass1641.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, anonymousClass1641.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, anonymousClass1641.LJIIJJI);
    }

    public final int hashCode() {
        List<C0WZ5> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C19906812nv c19906812nv = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19906812nv == null ? 0 : c19906812nv.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        C20209713vg c20209713vg = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c20209713vg == null ? 0 : c20209713vg.hashCode())) * 31;
        C20209713vg c20209713vg2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c20209713vg2 == null ? 0 : c20209713vg2.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonObject jsonObject = this.LJI;
        int iHashCode7 = (iHashCode6 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        PoiDistanceModel poiDistanceModel = this.LJII;
        int iHashCode8 = (iHashCode7 + (poiDistanceModel == null ? 0 : poiDistanceModel.hashCode())) * 31;
        PoiDistanceModel poiDistanceModel2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (poiDistanceModel2 == null ? 0 : poiDistanceModel2.hashCode())) * 31;
        PoiDistanceModel poiDistanceModel3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (poiDistanceModel3 == null ? 0 : poiDistanceModel3.hashCode())) * 31;
        PoiDistanceModel poiDistanceModel4 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (poiDistanceModel4 == null ? 0 : poiDistanceModel4.hashCode())) * 31;
        PoiDistanceModel poiDistanceModel5 = this.LJIIJJI;
        return iHashCode11 + (poiDistanceModel5 != null ? poiDistanceModel5.hashCode() : 0);
    }

    public final String toString() {
        return "PoiHeaderData(moreOptionItems=" + this.LIZ + ", richInfo=" + this.LIZIZ + ", morePopSchema=" + this.LIZJ + ", poiFeedbackIcon=" + this.LIZLLL + ", poiImgUploadIcon=" + this.LJ + ", userType=" + this.LJFF + ", naviActionGroup=" + this.LJI + ", naviStartOffset=" + this.LJII + ", naviEndOffset=" + this.LJIIIIZZ + ", naviBgStartOffset=" + this.LJIIIZ + ", naviBgEndOffset=" + this.LJIIJ + ", naviIconChangeOffset=" + this.LJIIJJI + ')';
    }

    public final List<C0WZ5> LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LJI;
    }

    public final PoiDistanceModel LIZJ() {
        return this.LJIIJ;
    }

    public final PoiDistanceModel LIZLLL() {
        return this.LJIIIZ;
    }

    public final PoiDistanceModel LJ() {
        return this.LJIIIIZZ;
    }

    public final PoiDistanceModel LJFF() {
        return this.LJIIJJI;
    }

    public final PoiDistanceModel LJI() {
        return this.LJII;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public AnonymousClass1641() {
        this(null, null, null, new C20209713vg(Boolean.FALSE, null, null, null), new C20209713vg(Boolean.FALSE, null, null, null), null, null, null, null, null, null, null);
    }

    public AnonymousClass1641(List<C0WZ5> list, C19906812nv c19906812nv, String str, C20209713vg c20209713vg, C20209713vg c20209713vg2, String str2, JsonObject jsonObject, PoiDistanceModel poiDistanceModel, PoiDistanceModel poiDistanceModel2, PoiDistanceModel poiDistanceModel3, PoiDistanceModel poiDistanceModel4, PoiDistanceModel poiDistanceModel5) {
        this.LIZ = list;
        this.LIZIZ = c19906812nv;
        this.LIZJ = str;
        this.LIZLLL = c20209713vg;
        this.LJ = c20209713vg2;
        this.LJFF = str2;
        this.LJI = jsonObject;
        this.LJII = poiDistanceModel;
        this.LJIIIIZZ = poiDistanceModel2;
        this.LJIIIZ = poiDistanceModel3;
        this.LJIIJ = poiDistanceModel4;
        this.LJIIJJI = poiDistanceModel5;
    }
}
