package X;

import com.bytedance.locallife.common.adapter.StringJsonAdapterFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IWK, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IWK {

    @SerializedName("primary_color")
    public final String LIZ;

    @SerializedName("text_inverse_color")
    public final String LIZIZ;

    @SerializedName("font")
    public final String LIZJ;

    @SerializedName("bold_font")
    public final String LIZLLL;

    @SerializedName("card_border_radius")
    public final int LJ;

    @SerializedName("background_color")
    public final String LJFF;

    @SerializedName("background_texture_url")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final PoiImageUrlModel LJI;

    @SerializedName("button_border_radius")
    public final int LJII;

    @SerializedName("image_placeholder_color")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1IWK)) {
            return false;
        }
        C1IWK c1iwk = (C1IWK) obj;
        return Intrinsics.areEqual(this.LIZ, c1iwk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1iwk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1iwk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1iwk.LIZLLL) && this.LJ == c1iwk.LJ && Intrinsics.areEqual(this.LJFF, c1iwk.LJFF) && Intrinsics.areEqual(this.LJI, c1iwk.LJI) && this.LJII == c1iwk.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1iwk.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJ) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PoiImageUrlModel poiImageUrlModel = this.LJI;
        int iHashCode6 = (((iHashCode5 + (poiImageUrlModel == null ? 0 : poiImageUrlModel.hashCode())) * 31) + this.LJII) * 31;
        String str6 = this.LJIIIIZZ;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageSkinConfig(primaryColor=");
        sb.append(this.LIZ);
        sb.append(", textInverseColor=");
        sb.append(this.LIZIZ);
        sb.append(", font=");
        sb.append(this.LIZJ);
        sb.append(", boldFont=");
        sb.append(this.LIZLLL);
        sb.append(", cardBorderRadius=");
        sb.append(this.LJ);
        sb.append(", backgroundColor=");
        sb.append(this.LJFF);
        sb.append(", backgroundTexture=");
        sb.append(this.LJI);
        sb.append(", buttonBorderRadius=");
        sb.append(this.LJII);
        sb.append(", imagePlaceholderColor=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final PoiImageUrlModel LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C1IWK() {
        this("", "", "", "", -1, "", null, -1, "");
    }

    public C1IWK(String str, String str2, String str3, String str4, int i, String str5, PoiImageUrlModel poiImageUrlModel, int i2, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = str5;
        this.LJI = poiImageUrlModel;
        this.LJII = i2;
        this.LJIIIIZZ = str6;
    }
}
