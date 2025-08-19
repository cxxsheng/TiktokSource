package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IWJ, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IWJ {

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
    public final UrlModel LJI;

    @SerializedName("button_border_radius")
    public final int LJII;

    @SerializedName("image_placeholder_color")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1IWJ)) {
            return false;
        }
        C1IWJ c1iwj = (C1IWJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1iwj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1iwj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1iwj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1iwj.LIZLLL) && this.LJ == c1iwj.LJ && Intrinsics.areEqual(this.LJFF, c1iwj.LJFF) && Intrinsics.areEqual(this.LJI, c1iwj.LJI) && this.LJII == c1iwj.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1iwj.LJIIIIZZ);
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
        UrlModel urlModel = this.LJI;
        int iHashCode6 = (((iHashCode5 + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + this.LJII) * 31;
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

    public final UrlModel LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public C1IWJ() {
        this("", "", "", "", -1, "", null, -1, "");
    }

    public C1IWJ(String str, String str2, String str3, String str4, int i, String str5, UrlModel urlModel, int i2, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = str5;
        this.LJI = urlModel;
        this.LJII = i2;
        this.LJIIIIZZ = str6;
    }
}
