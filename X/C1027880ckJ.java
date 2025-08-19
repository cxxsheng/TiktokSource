package X;

import android.text.TextUtils;

/* renamed from: X.0ckJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027880ckJ extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public Long LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final Integer LJIILIIL;
    public final String LJIILJJIL;
    public Integer LJIILL;
    public final String LJIILLIIL;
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
    public String LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIIZI;
    public String LJJIJ;

    public C1027880ckJ() {
        super("click_product");
        this.LJIIJJI = "0";
        this.LJIIL = "0";
        this.LJIILIIL = 1;
        this.LJIILJJIL = "";
        this.LJIILLIIL = "0";
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("group_id", str, c0dpf);
        LIZJ("author_id", this.LJFF, c0dpf);
        LIZJ("room_id", null, c0dpf);
        LIZJ("commodity_id", this.LJI, c0dpf);
        Long l = this.LJII;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        LIZJ("commodity_type", string, c0dpf);
        LIZJ("carrier_type", this.LJIIIIZZ, c0dpf);
        LIZJ("enter_method", this.LJIIIZ, c0dpf);
        LIZJ("product_label", C0O4A.LJII(this.LJIILIIL), c0dpf);
        LIZJ("source_page", this.LJIIJ, c0dpf);
        LIZJ("with_coupon", this.LJIIJJI, c0dpf);
        LIZJ("with_link", this.LJIIL, c0dpf);
        LIZJ("is_self", null, c0dpf);
        LIZJ("next_page", this.LJIILJJIL, c0dpf);
        LIZJ("follow_status", C0O4A.LJFF(this.LJIILL, this.LJFF), c0dpf);
        LIZJ("virtual_commodity_flag", this.LJIILLIIL, c0dpf);
        LIZJ("enter_from", this.LJIIZILJ, c0dpf);
        LIZJ("search_id", null, c0dpf);
        LIZJ("entrance_info", this.LJIJ, c0dpf);
        LIZJ("live_group_id", null, c0dpf);
        LIZJ("source_method", null, c0dpf);
        LIZJ("carrier_source", null, c0dpf);
        LIZJ("page_name", this.LJIJI, c0dpf);
        LIZJ("product_id", this.LJIJJLI, c0dpf);
        LIZJ("previous_page", this.LJIJJ, c0dpf);
        LIZJ("ecom_tag_activity_id", null, c0dpf);
        LIZJ("ecom_tag_activity_type", null, c0dpf);
        LIZJ("product_activity_type", null, c0dpf);
        LIZJ("live_list_channel", null, c0dpf);
        LIZJ("module_label", null, c0dpf);
        LIZJ("is_activity", null, c0dpf);
        LIZJ("display_rank", null, c0dpf);
        C0O4D c0o4d = C0O4D.LIZ;
        String str2 = this.LJFF;
        c0o4d.getClass();
        if (!TextUtils.isEmpty(str2)) {
            TextUtils.equals(null, str2);
        }
        LIZJ("page_type", null, c0dpf);
        LIZJ("ecom_message_show_pv", null, c0dpf);
        LIZJ("auto_coupon", String.valueOf(0), c0dpf);
        LIZJ("cash_rebate", null, c0dpf);
        LIZJ("cash_rebate_id", null, c0dpf);
        LIZJ("avl_discount", null, c0dpf);
        LIZJ("which_account", null, c0dpf);
        LIZJ("ecom_entrance_form", this.LJIL, c0dpf);
        LIZJ("kol_user_tag", null, c0dpf);
        LIZJ("coupon_type", null, c0dpf);
        LIZJ("auto_coupon_type", null, c0dpf);
        LIZJ("previous_page", this.LJIJJ, c0dpf);
        LIZJ("search_params", this.LJJ, c0dpf);
        LIZJ("cid", this.LJJI, c0dpf);
        LIZJ("btm_id", this.LJJII, c0dpf);
        LIZJ("bst_tag", this.LJJIII, c0dpf);
        LIZJ("ad_type", this.LJJIFFI, c0dpf);
        LIZJ("shop_id", this.LJJIIZ, c0dpf);
        LIZJ("button_type", this.LJJIIZI, c0dpf);
        LIZJ("bst_group_type", this.LJJIIJ, c0dpf);
        LIZJ("bcm_description", this.LJJIIJZLJL, c0dpf);
        LIZJ("log_extra", this.LJJIJ, c0dpf);
    }
}
