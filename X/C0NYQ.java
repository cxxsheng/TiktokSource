package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYQ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NYQ {

    @SerializedName("header_background_img")
    public final ECUrlModel LIZ;

    @SerializedName("header_card_img")
    public final ECUrlModel LIZIZ;

    @SerializedName("primary_color")
    public final String LIZJ;

    @SerializedName("secondary_color")
    public final String LIZLLL;

    @SerializedName("transparency")
    public final Double LJ;

    @SerializedName("shop_ui_theme")
    public final Integer LJFF;

    @SerializedName("tab_text_color")
    public final String LJI;

    @SerializedName("nav_search_color")
    public final String LJII;

    @SerializedName("tab_selected_indicator_color")
    public final String LJIIIIZZ;

    @SerializedName("mask_alpha")
    public final Double LJIIIZ;

    @SerializedName("split_radius")
    public final Integer LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NYQ)) {
            return false;
        }
        C0NYQ c0nyq = (C0NYQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0nyq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nyq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nyq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nyq.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c0nyq.LJ) && Intrinsics.areEqual(this.LJFF, c0nyq.LJFF) && Intrinsics.areEqual(this.LJI, c0nyq.LJI) && Intrinsics.areEqual(this.LJII, c0nyq.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0nyq.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c0nyq.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0nyq.LJIIJ);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        ECUrlModel eCUrlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.LJ;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d2 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num2 = this.LJIIJ;
        return iHashCode10 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "ECStoreHeaderStyleInfoDTO(headerBackgroundImg=" + this.LIZ + ", headerCardImg=" + this.LIZIZ + ", primaryColor=" + this.LIZJ + ", secondaryColor=" + this.LIZLLL + ", transparency=" + this.LJ + ", shopUiTheme=" + this.LJFF + ", tabTextColor=" + this.LJI + ", navSearchColor=" + this.LJII + ", tabIndicatorColor=" + this.LJIIIIZZ + ", maskAlpha=" + this.LJIIIZ + ", splitRadius=" + this.LJIIJ + ')';
    }

    public final ECUrlModel LIZ() {
        return this.LIZ;
    }

    public final Double LIZIZ() {
        return this.LJIIIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final Double LJII() {
        return this.LJ;
    }

    public C0NYQ() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C0NYQ(ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, String str, String str2, Double d, Integer num, String str3, String str4, String str5, Double d2, Integer num2) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = eCUrlModel2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = d;
        this.LJFF = num;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = d2;
        this.LJIIJ = num2;
    }
}
