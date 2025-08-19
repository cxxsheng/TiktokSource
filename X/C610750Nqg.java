package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.window.shop.repository.dto.WindowCategoryConfigDTO;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610750Nqg {

    @SerializedName("front_category_name")
    public final String LIZ;

    @SerializedName("back_category_ids")
    public final String LIZIZ;

    @SerializedName("category_config")
    public final WindowCategoryConfigDTO LIZJ;

    @SerializedName("category_type")
    public final Integer LIZLLL;

    @SerializedName(alternate = {"selected_icon_transparent_url"}, value = "selected_icon_url")
    public final ECUrlModel LJ;

    @SerializedName(alternate = {"unselected_icon_transparent_url"}, value = "unselected_icon_url")
    public final ECUrlModel LJFF;

    @SerializedName("selected_color")
    public final String LJI;

    @SerializedName("unselected_color")
    public final String LJII;

    @SerializedName("selected_background_color")
    public final String LJIIIIZZ;

    @SerializedName("selected_indicator_color")
    public final String LJIIIZ;

    @SerializedName("tab_background_color")
    public final C0IS6 LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C610750Nqg)) {
            return false;
        }
        C610750Nqg c610750Nqg = (C610750Nqg) obj;
        return Intrinsics.areEqual(this.LIZ, c610750Nqg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c610750Nqg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c610750Nqg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c610750Nqg.LIZLLL) && Intrinsics.areEqual(this.LJ, c610750Nqg.LJ) && Intrinsics.areEqual(this.LJFF, c610750Nqg.LJFF) && Intrinsics.areEqual(this.LJI, c610750Nqg.LJI) && Intrinsics.areEqual(this.LJII, c610750Nqg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c610750Nqg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c610750Nqg.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c610750Nqg.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        WindowCategoryConfigDTO windowCategoryConfigDTO = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (windowCategoryConfigDTO == null ? 0 : windowCategoryConfigDTO.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        C0IS6 c0is6 = this.LJIIJ;
        return iHashCode10 + (c0is6 != null ? c0is6.hashCode() : 0);
    }

    public final String toString() {
        return "WindowCategoryDTO(name=" + this.LIZ + ", id=" + this.LIZIZ + ", categoryConfig=" + this.LIZJ + ", type=" + this.LIZLLL + ", selectedIconUrl=" + this.LJ + ", unSelectedIconUrl=" + this.LJFF + ", selectedColor=" + this.LJI + ", unSelectedColor=" + this.LJII + ", selectBackgroundColor=" + this.LJIIIIZZ + ", selectedIndicatorColor=" + this.LJIIIZ + ", tabBackgroundColor=" + this.LJIIJ + ')';
    }

    public final WindowCategoryConfigDTO LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final ECUrlModel LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJIIIZ;
    }

    public final C0IS6 LJII() {
        return this.LJIIJ;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final String LJIIIZ() {
        return this.LJII;
    }

    public final ECUrlModel LJIIJ() {
        return this.LJFF;
    }

    public C610750Nqg() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C610750Nqg(String str, String str2, WindowCategoryConfigDTO windowCategoryConfigDTO, Integer num, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, String str3, String str4, String str5, String str6, C0IS6 c0is6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = windowCategoryConfigDTO;
        this.LIZLLL = num;
        this.LJ = eCUrlModel;
        this.LJFF = eCUrlModel2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = c0is6;
    }
}
