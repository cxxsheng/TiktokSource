package X;

import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;

/* renamed from: X.0DHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C340680DHb extends BaseMetricsEvent {
    public int A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String H0;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f1487J;
    public String K;
    public String L;
    public String L0;
    public String M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f1488O;
    public String P;
    public String P0;
    public Integer Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public Integer V;
    public String V0;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public String f1489X;

    /* renamed from: Y, reason: collision with root package name */
    public String f1490Y;
    public String Z;
    public String a;
    public String b;
    public String b1;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String g1;
    public final String h;
    public final Integer i;
    public final String j;
    public Integer k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public String f1491m;
    public String n;
    public String o;
    public String p;
    public String p1;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f1492t;
    public String u;
    public String u1;
    public String v;
    public String v1;
    public String w;
    public String x;
    public String y;
    public String z;

    public C340680DHb() {
        super("click_product");
        this.g = "0";
        this.h = "0";
        this.i = 1;
        this.j = "";
        this.l = "0";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public void buildParams() {
        String string;
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("group_id", str, c330210CqG);
        appendParam("author_id", this.b, c330210CqG);
        appendParam("room_id", null, c330210CqG);
        appendParam("commodity_id", this.c, c330210CqG);
        appendParam("commodity_type", this.d, c330210CqG);
        appendParam("carrier_type", this.e, c330210CqG);
        appendParam("enter_method", null, c330210CqG);
        appendParam("product_label", productLabel(this.i), c330210CqG);
        appendParam("source_page", this.f, c330210CqG);
        appendParam("with_coupon", this.g, c330210CqG);
        appendParam("with_link", this.h, c330210CqG);
        appendParam("is_self", null, c330210CqG);
        appendParam("next_page", this.j, c330210CqG);
        appendParam("follow_status", followStatus(this.k, this.b), c330210CqG);
        appendParam("virtual_commodity_flag", this.l, c330210CqG);
        appendParam("enter_from", this.f1491m, c330210CqG);
        appendParam("search_id", this.n, c330210CqG);
        appendParam("entrance_info", this.o, c330210CqG);
        appendParam("live_group_id", null, c330210CqG);
        appendParam("source_method", this.p, c330210CqG);
        appendParam("carrier_source", this.q, c330210CqG);
        appendParam("page_name", this.r, c330210CqG);
        appendParam("product_id", this.f1492t, c330210CqG);
        appendParam("previous_page", this.s, c330210CqG);
        appendParam("ecom_tag_activity_id", null, c330210CqG);
        appendParam("ecom_tag_activity_type", null, c330210CqG);
        appendParam("product_activity_type", null, c330210CqG);
        appendParam("live_list_channel", null, c330210CqG);
        appendParam("module_label", this.v, c330210CqG);
        appendParam("is_activity", null, c330210CqG);
        appendParam("display_rank", this.w, c330210CqG);
        appendParam("cid", this.G, c330210CqG);
        appendParam("bst_group_type", this.p1, c330210CqG);
        ECAdInfo latestRecommendFeedAdInfo = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getLatestRecommendFeedAdInfo(this.b);
        if (latestRecommendFeedAdInfo != null) {
            Long cid = latestRecommendFeedAdInfo.getCid();
            if (cid != null) {
                string = cid.toString();
            } else {
                string = null;
            }
            appendParam("cid", string, c330210CqG);
            appendParam("log_extra", latestRecommendFeedAdInfo.getLogExtra(), c330210CqG);
        }
        appendParam("page_type", this.u, c330210CqG);
        appendParam("ecom_message_show_pv", null, c330210CqG);
        appendParam("auto_coupon", String.valueOf(this.A), c330210CqG);
        appendParam("cash_rebate", this.y, c330210CqG);
        appendParam("cash_rebate_id", this.x, c330210CqG);
        appendParam("avl_discount", this.B, c330210CqG);
        appendParam("which_account", this.z, c330210CqG);
        appendParam("ecom_entrance_form", this.C, c330210CqG);
        appendParam("params_for_special", "tppp", c330210CqG);
        appendParam("log_extra", this.D, c330210CqG);
        appendParam("with_sku", this.E, c330210CqG);
        appendParam("recommend_info", this.F, c330210CqG);
        appendParam("is_groupbuying", this.H, c330210CqG);
        appendParam("extra_campaign_type", this.I, c330210CqG);
        appendParam("shop_id", this.f1487J, c330210CqG);
        appendParam("click_product_status", this.L, c330210CqG);
        appendParam("base_verified_category", null, c330210CqG);
        appendParam("brand_verified", this.K, c330210CqG);
        appendParam("is_authentic_insure", this.P, c330210CqG);
        appendParam("new_source_type", this.M, c330210CqG);
        appendParam("click_to_areacode", this.N, c330210CqG);
        appendParam("label_name", this.f1488O, c330210CqG);
        appendParam("fast_dispatch", String.valueOf(this.Q), c330210CqG);
        appendParam("search_params", this.R, c330210CqG);
        appendParam("request_id", this.S, c330210CqG);
        String str2 = this.T;
        if (str2 != null) {
            appendParam("product_flow_type", str2, c330210CqG);
        }
        String str3 = this.U;
        if (str3 != null) {
            appendParam("click_area", str3, c330210CqG);
        }
        appendParam("is_with_video", String.valueOf(this.V), c330210CqG);
        appendParam("insurance_commodity_flag", null, c330210CqG);
        appendParam("pd_button_status", this.W, c330210CqG);
        appendParam("campaign_sub_type", this.f1489X, c330210CqG);
        appendParam("is_white_base", null, c330210CqG);
        appendParam("upfront_presell", this.P0, c330210CqG);
        appendParam("is_activity_banner", this.V0, c330210CqG);
        appendParam("item_id", this.f1490Y, C330200CqF.LIZJ);
        appendParam("belt_detail", this.Z, c330210CqG);
        appendParam("aftersale_information", this.H0, c330210CqG);
        appendParam("promotion_message_bar", this.L0, c330210CqG);
        appendParam("product_source_page", this.b1, c330210CqG);
        appendParam("coupon_id", null, c330210CqG);
        appendParam("membership_prd", null, c330210CqG);
        appendParam("is_membership", null, c330210CqG);
        appendParam("bar_text", null, c330210CqG);
        appendParam("ecom_group_type", this.g1, c330210CqG);
        appendParam("campaign_extra_type", "null", c330210CqG);
        appendParam("is_other_channel", null, c330210CqG);
        appendParam("creative_id", null, c330210CqG);
        appendParam("log_extra", null, c330210CqG);
        appendParam("outflow_order", null, c330210CqG);
        appendParam("btm_id", this.u1);
        appendParam("price_info", this.v1, c330210CqG);
    }
}
