package X;

import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStructV2;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339620DCz {

    @SerializedName("base_info")
    public final C0DD0 LIZ;

    @SerializedName("product_price")
    public final C0DDR LIZIZ;

    @SerializedName("product_price_v2")
    public final PromotionProductPriceStructV2 LIZJ;

    @SerializedName("product_title_tags")
    public final List<C0DDJ> LIZLLL;

    @SerializedName("sub_title_tags")
    public final List<C0DDJ> LJ;

    @SerializedName("sales")
    public final String LJFF;

    @SerializedName("detail_url")
    public final String LJI;

    @SerializedName("cart")
    public final C337690D5o LJII;

    @SerializedName("action_bar")
    public final C338960DAl LJIIIIZZ;

    @SerializedName("lamps")
    public final List<C0DGG> LJIIIZ;

    @SerializedName("search_schema")
    public final C0DD1 LJIIJ;

    @SerializedName("bottom_guide")
    public final C01YE LJIIJJI;

    @SerializedName("add_cart_param")
    public final C0D09 LJIIL;

    @SerializedName("campaign")
    public final C0DDT LJIILIIL;

    @SerializedName("girdle")
    public final C0DGD LJIILJJIL;

    @SerializedName("track_param")
    public final Map<String, String> LJIILL;
    public PromotionProductStruct LJIILLIIL;
    public boolean LJIIZILJ;
    public int LJIJ;
    public transient ProductCardViewModel LJIJI;
    public C0DE8 LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C339620DCz)) {
            return false;
        }
        C339620DCz c339620DCz = (C339620DCz) obj;
        return Intrinsics.areEqual(this.LIZ, c339620DCz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c339620DCz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c339620DCz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c339620DCz.LIZLLL) && Intrinsics.areEqual(this.LJ, c339620DCz.LJ) && Intrinsics.areEqual(this.LJFF, c339620DCz.LJFF) && Intrinsics.areEqual(this.LJI, c339620DCz.LJI) && Intrinsics.areEqual(this.LJII, c339620DCz.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c339620DCz.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c339620DCz.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c339620DCz.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c339620DCz.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c339620DCz.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c339620DCz.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c339620DCz.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c339620DCz.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c339620DCz.LJIILLIIL) && this.LJIIZILJ == c339620DCz.LJIIZILJ && this.LJIJ == c339620DCz.LJIJ && Intrinsics.areEqual(this.LJIJI, c339620DCz.LJIJI);
    }

    public final int hashCode() {
        C0DD0 c0dd0 = this.LIZ;
        int iHashCode = (c0dd0 == null ? 0 : c0dd0.hashCode()) * 31;
        C0DDR c0ddr = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0ddr == null ? 0 : c0ddr.hashCode())) * 31;
        PromotionProductPriceStructV2 promotionProductPriceStructV2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (promotionProductPriceStructV2 == null ? 0 : promotionProductPriceStructV2.hashCode())) * 31;
        List<C0DDJ> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<C0DDJ> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C337690D5o c337690D5o = this.LJII;
        int iHashCode8 = (iHashCode7 + (c337690D5o == null ? 0 : c337690D5o.hashCode())) * 31;
        C338960DAl c338960DAl = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c338960DAl == null ? 0 : c338960DAl.hashCode())) * 31;
        List<C0DGG> list3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C0DD1 c0dd1 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c0dd1 == null ? 0 : c0dd1.hashCode())) * 31;
        C01YE c01ye = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c01ye == null ? 0 : c01ye.hashCode())) * 31;
        C0D09 c0d09 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (c0d09 == null ? 0 : c0d09.hashCode())) * 31;
        C0DDT c0ddt = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (c0ddt == null ? 0 : c0ddt.hashCode())) * 31;
        C0DGD c0dgd = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (c0dgd == null ? 0 : c0dgd.hashCode())) * 31;
        Map<String, String> map = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (map == null ? 0 : map.hashCode())) * 31;
        PromotionProductStruct promotionProductStruct = this.LJIILLIIL;
        int iHashCode17 = (((((iHashCode16 + (promotionProductStruct == null ? 0 : promotionProductStruct.hashCode())) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + this.LJIJ) * 31;
        ProductCardViewModel productCardViewModel = this.LJIJI;
        return iHashCode17 + (productCardViewModel != null ? productCardViewModel.hashCode() : 0);
    }

    public final String toString() {
        return "InnerFlowProduct(baseInfo=" + this.LIZ + ", productPrice=" + this.LIZIZ + ", productPriceV2=" + this.LIZJ + ", productTitleTags=" + this.LIZLLL + ", subTitleTags=" + this.LJ + ", sales=" + this.LJFF + ", detailUrl=" + this.LJI + ", shoppingCart=" + this.LJII + ", actionBar=" + this.LJIIIIZZ + ", lamps=" + this.LJIIIZ + ", searchSchema=" + this.LJIIJ + ", bottomGuide=" + this.LJIIJJI + ", addCartParam=" + this.LJIIL + ", campaign=" + this.LJIILIIL + ", girdleData=" + this.LJIILJJIL + ", trackParam=" + this.LJIILL + ", oldProduct=" + this.LJIILLIIL + ", isGuessULike=" + this.LJIIZILJ + ", disPlayRank=" + this.LJIJ + ", productCardVM=" + this.LJIJI + ')';
    }

    public final C338960DAl LIZ() {
        return this.LJIIIIZZ;
    }

    public final C0DD0 LIZJ() {
        return this.LIZ;
    }

    public final C0DDT LIZLLL() {
        return this.LJIILIIL;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final C0DGD LJFF() {
        return this.LJIILJJIL;
    }

    public final List<C0DGG> LJI() {
        return this.LJIIIZ;
    }

    public final C0DDR LJII() {
        return this.LIZIZ;
    }

    public final PromotionProductPriceStructV2 LJIIIIZZ() {
        return this.LIZJ;
    }

    public final List<C0DDJ> LJIIIZ() {
        return this.LIZLLL;
    }

    public final String LJIIJ() {
        return this.LJFF;
    }

    public final C0DD1 LJIIJJI() {
        return this.LJIIJ;
    }

    public final C337690D5o LJIIL() {
        return this.LJII;
    }

    public final List<C0DDJ> LJIILIIL() {
        return this.LJ;
    }

    public final Map<String, String> LJIILJJIL() {
        return this.LJIILL;
    }

    public C339620DCz() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null);
    }

    public final C0DE8 LIZIZ() {
        C0DE8 c0de8 = this.LJIJJ;
        if (c0de8 == null) {
            C0DE8 c0de82 = new C0DE8();
            c0de82.LJIIL(2);
            Promotion promotion = new Promotion();
            promotion.setPromotionInfo(this.LJIILLIIL);
            c0de82.LJIIJJI(promotion);
            c0de82.LJIJI = this.LJIJI;
            c0de82.LJIJJLI = this.LJIIZILJ;
            c0de82.LJIL = this.LJIJ;
            this.LJIJJ = c0de82;
            return c0de82;
        }
        return c0de8;
    }

    public C339620DCz(C0DD0 c0dd0, C0DDR c0ddr, PromotionProductPriceStructV2 promotionProductPriceStructV2, List<C0DDJ> list, List<C0DDJ> list2, String str, String str2, C337690D5o c337690D5o, C338960DAl c338960DAl, List<C0DGG> list3, C0DD1 c0dd1, C01YE c01ye, C0D09 c0d09, C0DDT c0ddt, C0DGD c0dgd, Map<String, String> map, PromotionProductStruct promotionProductStruct, boolean z, int i, ProductCardViewModel productCardViewModel) {
        this.LIZ = c0dd0;
        this.LIZIZ = c0ddr;
        this.LIZJ = promotionProductPriceStructV2;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = c337690D5o;
        this.LJIIIIZZ = c338960DAl;
        this.LJIIIZ = list3;
        this.LJIIJ = c0dd1;
        this.LJIIJJI = c01ye;
        this.LJIIL = c0d09;
        this.LJIILIIL = c0ddt;
        this.LJIILJJIL = c0dgd;
        this.LJIILL = map;
        this.LJIILLIIL = promotionProductStruct;
        this.LJIIZILJ = z;
        this.LJIJ = i;
        this.LJIJI = productCardViewModel;
    }
}
