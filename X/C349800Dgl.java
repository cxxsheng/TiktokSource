package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Dgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349800Dgl {
    public static final /* synthetic */ int LJIJJ = 0;

    @SerializedName("sku_session_id")
    public final String LIZ;

    @SerializedName("combo_num")
    public final String LIZIZ;

    @SerializedName("selected_ids")
    public final List<String> LIZJ;

    @SerializedName("spec_descs")
    public final List<C342870DPm> LIZLLL;

    @SerializedName("selected_cover")
    public final String LJ;

    @SerializedName("sku_item")
    public final C339000DAp LJFF;

    @SerializedName("order_url")
    public final String LJI;

    @SerializedName("promotion_id")
    public final String LJII;

    @SerializedName("poi_id")
    public final String LJIIIIZZ;

    @SerializedName("show_dou_campaign")
    public final Integer LJIIIZ;

    @SerializedName("installment")
    public final String LJIIJ;

    @SerializedName("log_extra")
    public final String LJIIJJI;

    @SerializedName("origin_id")
    public final String LJIIL;

    @SerializedName("origin_type")
    public final String LJIILIIL;

    @SerializedName("product_id")
    public final String LJIILJJIL;

    @SerializedName("btm")
    public final String LJIILL;

    @SerializedName("custom_property_list")
    public final String LJIILLIIL;

    @SerializedName("sale_package_list")
    public final String LJIIZILJ;

    @SerializedName("supermarket_pop_extra_params")
    public final Map<String, Object> LJIJ;

    @SerializedName("add_cart_extra")
    public final Map<String, Object> LJIJI;

    public final Map<String, Object> LIZ() {
        return this.LJIJI;
    }

    public final String LIZIZ() {
        return this.LJIILL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJIILLIIL;
    }

    public final String LJ() {
        return this.LJIIZILJ;
    }

    public final String LJFF() {
        return this.LJIIL;
    }

    public final String LJI() {
        return this.LJIILIIL;
    }

    public final String LJII() {
        return this.LJIILJJIL;
    }

    public final String LJIIIIZZ() {
        return this.LJII;
    }

    public final String LJIIIZ() {
        return this.LJ;
    }

    public final C339000DAp LJIIJ() {
        return this.LJFF;
    }

    public final String LJIIJJI() {
        return this.LIZ;
    }

    public final List<C342870DPm> LJIIL() {
        return this.LIZLLL;
    }

    public final Map<String, Object> LJIILIIL() {
        return this.LJIJ;
    }

    public C349800Dgl() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C349800Dgl(String str, String str2, List<String> list, List<C342870DPm> list2, String str3, C339000DAp c339000DAp, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = str3;
        this.LJFF = c339000DAp;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = num;
        this.LJIIJ = str7;
        this.LJIIJJI = str8;
        this.LJIIL = str9;
        this.LJIILIIL = str10;
        this.LJIILJJIL = str11;
        this.LJIILL = str12;
        this.LJIILLIIL = str13;
        this.LJIIZILJ = str14;
        this.LJIJ = map;
        this.LJIJI = map2;
    }
}
