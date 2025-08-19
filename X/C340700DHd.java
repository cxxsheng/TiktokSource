package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;

/* renamed from: X.0DHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340700DHd extends BaseMetricsEvent {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f1493J;
    public String K;
    public String L;
    public String M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f1494O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public String T;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public final String f;
    public String g;
    public Integer h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f1495m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f1496t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    public C340700DHd() {
        super("show_product");
        this.e = "0";
        this.f = "0";
        this.C = "0";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("group_id", str, c330210CqG);
        appendParam("enter_method", null, c330210CqG);
        appendParam("author_id", this.b, c330210CqG);
        appendParam("commodity_id", this.c, c330210CqG);
        appendParam("commodity_type", this.d, c330210CqG);
        appendParam("carrier_type", null, c330210CqG);
        appendParam("scene_id", null, c330210CqG);
        appendParam("product_label", productLabel(null), c330210CqG);
        appendParam("source_page", this.g, c330210CqG);
        appendParam("with_coupon", this.e, c330210CqG);
        appendParam("with_link", this.f, c330210CqG);
        appendParam("enter_from", null, c330210CqG);
        appendParam("room_id", null, c330210CqG);
        appendParam("order_type", null, c330210CqG);
        appendParam("follow_status", followStatus(this.h, this.b), c330210CqG);
        appendParam("is_self", null, c330210CqG);
        appendParam("search_id", this.i, c330210CqG);
        appendParam("search_keyword", null, c330210CqG);
        appendParam("entrance_info", this.j, c330210CqG);
        appendParam("page_name", this.k, c330210CqG);
        appendParam("product_id", this.l, c330210CqG);
        appendParam("carrier_source", this.f1495m, c330210CqG);
        appendParam("source_method", this.n, c330210CqG);
        appendParam("ecom_entrance_form", this.q, c330210CqG);
        appendParam("module_label", this.o, c330210CqG);
        appendParam("is_activity", null, c330210CqG);
        appendParam("display_rank", this.p, c330210CqG);
        appendParam("cash_rebate", this.s, c330210CqG);
        appendParam("cash_rebate_id", this.r, c330210CqG);
        appendParam("recommend_info", this.f1496t, c330210CqG);
        appendParam("rank_id", null, c330210CqG);
        appendParam("request_id", this.u, c330210CqG);
        ECAdInfo latestRecommendFeedAdInfo$default = IEShoppingHostService.DefaultImpls.getLatestRecommendFeedAdInfo$default(C2399541Ipp.LIZIZ, null, 1, null);
        if (latestRecommendFeedAdInfo$default != null) {
            Long cid = latestRecommendFeedAdInfo$default.getCid();
            if (cid != null) {
                string = cid.toString();
            } else {
                string = null;
            }
            appendParam("cid", string, c330210CqG);
            appendParam("log_extra", latestRecommendFeedAdInfo$default.getLogExtra(), c330210CqG);
        }
        appendParam("label_name", null, c330210CqG);
        appendParam("product_flow_type", this.v, c330210CqG);
        appendParam("insurance_commodity_flag", null, c330210CqG);
        appendParam("pd_button_status", this.w, c330210CqG);
        appendParam("promotion_message_bar", this.x, c330210CqG);
        appendParam("is_white_base", null, c330210CqG);
        appendParam("ecom_type", this.z, c330210CqG);
        appendParam("item_id", this.y, C330200CqF.LIZJ);
        appendParam("belt_detail", this.A, c330210CqG);
        appendParam("aftersale_information", this.B, c330210CqG);
        appendParam("ecom_group_type", "product_card", c330210CqG);
        appendParam("is_show_inflow_video", this.C, c330210CqG);
        appendParam("num_label_type", this.D, c330210CqG);
        appendParam("is_other_channel", null, c330210CqG);
        appendParam("creative_id", null, c330210CqG);
        appendParam("log_extra", null, c330210CqG);
        appendParam("outflow_order", null, c330210CqG);
        appendParam("previous_page", null, c330210CqG);
        appendParam("inflow_product_card_mode", this.E);
        appendParam("cost_price", this.F, c330210CqG);
        appendParam("real_price", this.G, c330210CqG);
        appendParam("min_sku_price", this.H, c330210CqG);
        appendParam("max_sku_price", this.I, c330210CqG);
        appendParam("bst_group_type", this.f1493J, c330210CqG);
        appendParam("with_sku", this.M, c330210CqG);
        appendParam("new_gift_type", this.K, c330210CqG);
        appendParam("btm_id", this.L);
        appendParam("discount_activity_type", this.f1494O, c330210CqG);
        appendParam("discount_activity_id", this.P, c330210CqG);
        appendParam("price_type", this.Q, c330210CqG);
        if (AnchorV3ParamKt.isNotNullOrEmpty(this.N)) {
            appendParam("cid", this.N);
        }
        appendParam("price_info", this.R, c330210CqG);
        if (ECSettingKeys.getENABLE_STANDARD_TRACK_PARAMS_REFACTOR()) {
            appendParam("standard_track_param", this.S, c330210CqG);
            appendParam("standard_product_marketing_param", this.T, c330210CqG);
        }
    }
}
