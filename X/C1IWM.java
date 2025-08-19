package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IWM, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IWM {

    @SerializedName("module_title_icon")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final UrlModel LIZ;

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
    public final UrlModel LJFF;

    @SerializedName("like_icon_face")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final UrlModel LJI;

    @SerializedName("like_icon_finger")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final UrlModel LJII;

    @SerializedName("like_lottie_face")
    public final String LJIIIIZZ;

    @SerializedName("like_lottie_finger")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1IWM)) {
            return false;
        }
        C1IWM c1iwm = (C1IWM) obj;
        return Intrinsics.areEqual(this.LIZ, c1iwm.LIZ) && this.LIZIZ == c1iwm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1iwm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1iwm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1iwm.LJ) && Intrinsics.areEqual(this.LJFF, c1iwm.LJFF) && Intrinsics.areEqual(this.LJI, c1iwm.LJI) && Intrinsics.areEqual(this.LJII, c1iwm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1iwm.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1iwm.LJIIIZ);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (((urlModel == null ? 0 : urlModel.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.LJI;
        int iHashCode6 = (iHashCode5 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        UrlModel urlModel4 = this.LJII;
        int iHashCode7 = (iHashCode6 + (urlModel4 == null ? 0 : urlModel4.hashCode())) * 31;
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

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final UrlModel LIZLLL() {
        return this.LJI;
    }

    public final UrlModel LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LJIIIZ;
    }

    public final UrlModel LJII() {
        return this.LIZ;
    }

    public final UrlModel LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LJ;
    }

    public C1IWM() {
        this(null, 0, "", "", "", null, null, null, "", "");
    }

    public C1IWM(UrlModel urlModel, int i, String str, String str2, String str3, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4, String str4, String str5) {
        this.LIZ = urlModel;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = urlModel2;
        this.LJI = urlModel3;
        this.LJII = urlModel4;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
    }
}
