package X;

import java.util.Map;

/* renamed from: X.0ckI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027870ckI extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public Integer LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public String LJIILIIL;
    public Integer LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public String LJJIIJ;
    public Map<String, String> LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIIZI;
    public String LJJIJ;
    public String LJJIJIIJI;

    public C1027870ckI() {
        super("show_product");
        this.LJIIJJI = "0";
        this.LJIIL = "0";
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("group_id", str, c0dpf);
        LIZJ("enter_method", this.LJIIIZ, c0dpf);
        LIZJ("author_id", this.LJFF, c0dpf);
        LIZJ("commodity_id", this.LJI, c0dpf);
        Integer num = this.LJII;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        LIZJ("commodity_type", string, c0dpf);
        LIZJ("carrier_type", this.LJIIIIZZ, c0dpf);
        LIZJ("scene_id", null, c0dpf);
        LIZJ("product_label", C0O4A.LJII(null), c0dpf);
        LIZJ("source_page", this.LJIILIIL, c0dpf);
        LIZJ("with_coupon", this.LJIIJJI, c0dpf);
        LIZJ("with_link", this.LJIIL, c0dpf);
        LIZJ("enter_from", this.LJIIJ, c0dpf);
        LIZJ("room_id", null, c0dpf);
        LIZJ("order_type", null, c0dpf);
        LIZJ("follow_status", C0O4A.LJFF(this.LJIILJJIL, this.LJFF), c0dpf);
        LIZJ("is_self", null, c0dpf);
        LIZJ("search_id", null, c0dpf);
        LIZJ("search_keyword", this.LJIILLIIL, c0dpf);
        LIZJ("entrance_info", this.LJIILL, c0dpf);
        LIZJ("page_name", this.LJIIZILJ, c0dpf);
        LIZJ("product_id", this.LJIJ, c0dpf);
        LIZJ("product_id", this.LJIJ, c0dpf);
        LIZJ("carrier_source", this.LJIILIIL, c0dpf);
        LIZJ("source_method", this.LJIJI, c0dpf);
        LIZJ("search_id", null, c0dpf);
        LIZJ("source_method", null, c0dpf);
        LIZJ("ecom_entrance_form", this.LJIJI, c0dpf);
        LIZJ("module_label", null, c0dpf);
        LIZJ("is_activity", null, c0dpf);
        LIZJ("display_rank", null, c0dpf);
        LIZJ("cash_rebate", null, c0dpf);
        LIZJ("cash_rebate_id", null, c0dpf);
        LIZJ("previous_page", this.LJIJJLI, c0dpf);
        LIZJ("search_params", this.LJIJJ, c0dpf);
        LIZJ("cid", this.LJIL, c0dpf);
        LIZJ("btm_id", this.LJJI, c0dpf);
        LIZJ("btm", this.LJJIFFI, c0dpf);
        LIZJ("bst_tag", this.LJJII, c0dpf);
        LIZJ("ad_type", this.LJJ, c0dpf);
        LIZJ("bst_group_type", this.LJJIII, c0dpf);
        LIZJ("bcm_description", this.LJJIIJ, c0dpf);
        Map<String, String> map = this.LJJIIJZLJL;
        if (map != null) {
            for (String str2 : map.keySet()) {
                String str3 = map.get(str2);
                InterfaceC344160DUl.LIZ.getClass();
                LIZJ(str2, str3, C344140DUj.LIZIZ);
            }
        }
        C0O4D.LIZ.getClass();
        String str4 = this.LJJIIZ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf2 = C344140DUj.LIZIZ;
        LIZJ("shop_id", str4, c0dpf2);
        LIZJ("log_extra", this.LJJIIZI, c0dpf2);
        LIZJ("standard_track_param", this.LJJIJ, c0dpf2);
        LIZJ("standard_product_marketing_param", this.LJJIJIIJI, c0dpf2);
    }
}
