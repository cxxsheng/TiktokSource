package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreProductTabDTO;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0NRp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598220NRp {

    @SerializedName("header_style_info")
    public C0NYQ LIZ;

    @SerializedName("hybrid_tab")
    public C598230NRq LIZIZ;

    @SerializedName("product_tab")
    public ECStoreProductTabDTO LIZJ;

    @SerializedName("tab_hint_text")
    public String LIZLLL;

    @SerializedName("tab_hint_duration")
    public Integer LJ;

    @SerializedName("toast")
    public String LJFF;

    @SerializedName("global_components")
    public final List<ECShopHeadInfoBlock> LJI;

    @SerializedName("tab_style_type")
    public Integer LJII;

    @SerializedName("immerse_tab_icon_selected")
    public ECUrlModel LJIIIIZZ;

    @SerializedName("immerse_tab_icon_unselected")
    public ECUrlModel LJIIIZ;

    @SerializedName("benefit_type")
    public String LJIIJ;

    @SerializedName("benefit_desc")
    public String LJIIJJI;

    @SerializedName("tab_icon_without_badge")
    public ECUrlModel LJIIL;

    @SerializedName("tab_indicator_color")
    public String LJIILIIL;

    @SerializedName("live_style")
    public int LJIILJJIL = -1;

    public final String LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZIZ() {
        return this.LJIIJ;
    }

    public final List<ECShopHeadInfoBlock> LIZJ() {
        return this.LJI;
    }

    public final C598230NRq LIZLLL() {
        return this.LIZIZ;
    }

    public final ECUrlModel LJ() {
        return this.LJIIIZ;
    }

    public final ECStoreProductTabDTO LJFF() {
        return this.LIZJ;
    }

    public final Integer LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }
}
