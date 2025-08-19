package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.service.models.PageInternalFlowStyle;
import com.ss.android.ugc.aweme.commerce.service.models.PdtImgModel;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027160cj9 {

    @SerializedName("promotion_id_list")
    public final List<String> LIZ;

    @SerializedName("elastic_second_title")
    public final String LIZIZ;

    @SerializedName("page_internal_flow_style")
    public final int LIZJ;

    @SerializedName("elastic_second_title_style")
    public final int LIZLLL;

    @SerializedName("anchor_price")
    public final String LJ;

    @SerializedName("show_product_image")
    public final Boolean LJFF;

    @SerializedName("pdt_img")
    public final PdtImgModel LJI;

    @SerializedName("anchor_suffix")
    public final String LJII;

    @SerializedName("anchor_suffix_v2")
    public final C1027190cjC LJIIIIZZ;

    @SerializedName("good_price_param")
    public final List<String> LJIIIZ;

    @SerializedName("good_price_card_guess_like_opt")
    public final Integer LJIIJ;

    @SerializedName("good_price_card_main_opt")
    public final Integer LJIIJJI;

    @SerializedName("inner_landing_image_search")
    public final Integer LJIIL;

    @SerializedName("enable_list_inner_flow")
    public final boolean LJIILIIL;

    @SerializedName("immersive_inner_flow_config")
    public final JsonObject LJIILJJIL;

    @SerializedName("tag_extra_list")
    public final List<C1027190cjC> LJIILL;

    @SerializedName("anchor_suffix_ui_config")
    public final C776770USi LJIILLIIL;

    @SerializedName("shop_anchor_libra_tag")
    public final String LJIIZILJ;

    @SerializedName("shop_anchor_show_fix")
    public final Boolean LJIJ;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final C776770USi LIZJ() {
        return this.LJIILLIIL;
    }

    public final C1027190cjC LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJIILIIL;
    }

    public final JsonObject LJII() {
        return this.LJIILJJIL;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final Integer LJIIIZ() {
        return this.LJIIJJI;
    }

    public final List<String> LJIIJ() {
        return this.LJIIIZ;
    }

    public final Integer LJIIJJI() {
        return this.LJIIL;
    }

    public final int LJIILIIL() {
        return this.LIZJ;
    }

    public final List<String> LJIILJJIL() {
        return this.LIZ;
    }

    public final String LJIILLIIL() {
        return this.LJIIZILJ;
    }

    public final Boolean LJIIZILJ() {
        return this.LJIJ;
    }

    public final Boolean LJIJ() {
        return this.LJFF;
    }

    public final List<C1027190cjC> LJIJI() {
        return this.LJIILL;
    }

    public final List<C1027190cjC> LJIIL() {
        List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull(this.LJIIIIZZ);
        List<C1027190cjC> listEmptyList = this.LJIILL;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.plus((Collection) listListOfNotNull, (Iterable) listEmptyList);
    }

    public C1027160cj9() {
        this(null, "", PageInternalFlowStyle.PageInternalFlowStyleDefault.ordinal(), 1, null, null, null, null, null, null, 0, 0, null, false, null, null, null, null, null);
    }

    public final Pair<String, String> LJIILL() {
        C1027190cjC c1027190cjC = this.LJIIIIZZ;
        if (c1027190cjC != null && (Intrinsics.areEqual(c1027190cjC.LIZJ(), "red_packet_apply") || Intrinsics.areEqual(c1027190cjC.LIZJ(), "red_packet_can_use"))) {
            return TuplesKt.to(c1027190cjC.LIZJ(), c1027190cjC.LIZLLL());
        }
        List<C1027190cjC> list = this.LJIILL;
        if (list != null) {
            for (C1027190cjC c1027190cjC2 : list) {
                if (Intrinsics.areEqual(c1027190cjC2.LIZJ(), "red_packet_apply") || Intrinsics.areEqual(c1027190cjC2.LIZJ(), "red_packet_can_use")) {
                    return TuplesKt.to(c1027190cjC2.LIZJ(), c1027190cjC2.LIZLLL());
                }
            }
        }
        return TuplesKt.to(null, null);
    }

    public C1027160cj9(List<String> list, String str, int i, int i2, String str2, Boolean bool, PdtImgModel pdtImgModel, String str3, C1027190cjC c1027190cjC, List<String> list2, Integer num, Integer num2, Integer num3, boolean z, JsonObject jsonObject, List<C1027190cjC> list3, C776770USi c776770USi, String str4, Boolean bool2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str2;
        this.LJFF = bool;
        this.LJI = pdtImgModel;
        this.LJII = str3;
        this.LJIIIIZZ = c1027190cjC;
        this.LJIIIZ = list2;
        this.LJIIJ = num;
        this.LJIIJJI = num2;
        this.LJIIL = num3;
        this.LJIILIIL = z;
        this.LJIILJJIL = jsonObject;
        this.LJIILL = list3;
        this.LJIILLIIL = c776770USi;
        this.LJIIZILJ = str4;
        this.LJIJ = bool2;
    }
}
