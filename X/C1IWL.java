package X;

import com.bytedance.locallife.common.adapter.StringJsonAdapterFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IWL, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IWL {

    @SerializedName("module_title_icon")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final PoiImageUrlModel LIZ;

    @SerializedName("desc_font_size")
    public final int LIZIZ;

    @SerializedName("impression_selected_background_color")
    public final String LIZJ;

    @SerializedName("folded_button_background_color")
    public final String LIZLLL;

    @SerializedName("ugc_bottom_bar_border_color")
    public final String LJ;

    @SerializedName("more_icon_url")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final PoiImageUrlModel LJFF;

    @SerializedName("like_icon_face")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final PoiImageUrlModel LJI;

    @SerializedName("like_icon_finger")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final PoiImageUrlModel LJII;

    @SerializedName("like_lottie_face")
    public final String LJIIIIZZ;

    @SerializedName("like_lottie_finger")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1IWL)) {
            return false;
        }
        C1IWL c1iwl = (C1IWL) obj;
        return Intrinsics.areEqual(this.LIZ, c1iwl.LIZ) && this.LIZIZ == c1iwl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1iwl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1iwl.LIZLLL) && Intrinsics.areEqual(this.LJ, c1iwl.LJ) && Intrinsics.areEqual(this.LJFF, c1iwl.LJFF) && Intrinsics.areEqual(this.LJI, c1iwl.LJI) && Intrinsics.areEqual(this.LJII, c1iwl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1iwl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1iwl.LJIIIZ);
    }

    public final int hashCode() {
        PoiImageUrlModel poiImageUrlModel = this.LIZ;
        int iHashCode = (((poiImageUrlModel == null ? 0 : poiImageUrlModel.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PoiImageUrlModel poiImageUrlModel2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (poiImageUrlModel2 == null ? 0 : poiImageUrlModel2.hashCode())) * 31;
        PoiImageUrlModel poiImageUrlModel3 = this.LJI;
        int iHashCode6 = (iHashCode5 + (poiImageUrlModel3 == null ? 0 : poiImageUrlModel3.hashCode())) * 31;
        PoiImageUrlModel poiImageUrlModel4 = this.LJII;
        int iHashCode7 = (iHashCode6 + (poiImageUrlModel4 == null ? 0 : poiImageUrlModel4.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgcModuleSkinConfig(moduleTitleIcon=");
        sb.append(this.LIZ);
        sb.append(", descFontSize=");
        sb.append(this.LIZIZ);
        sb.append(", impressionSelectedBackgroundColor=");
        sb.append(this.LIZJ);
        sb.append(", foldedButtonBackgroundColor=");
        sb.append(this.LIZLLL);
        sb.append(", ugcBottomBarBorderColor=");
        sb.append(this.LJ);
        sb.append(", moreIconUrl=");
        sb.append(this.LJFF);
        sb.append(", likeIconFace=");
        sb.append(this.LJI);
        sb.append(", likeIconFinger=");
        sb.append(this.LJII);
        sb.append(", likeLottieFace=");
        sb.append(this.LJIIIIZZ);
        sb.append(", likeLottieFinger=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public C1IWL() {
        this(null, 0, "", "", "", null, null, null, "", "");
    }

    public C1IWL(PoiImageUrlModel poiImageUrlModel, int i, String str, String str2, String str3, PoiImageUrlModel poiImageUrlModel2, PoiImageUrlModel poiImageUrlModel3, PoiImageUrlModel poiImageUrlModel4, String str4, String str5) {
        this.LIZ = poiImageUrlModel;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = poiImageUrlModel2;
        this.LJI = poiImageUrlModel3;
        this.LJII = poiImageUrlModel4;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
    }
}
