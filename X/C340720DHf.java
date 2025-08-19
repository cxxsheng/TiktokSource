package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340720DHf extends BaseMetricsEvent {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f1497m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f1498t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    public C340720DHf() {
        super("show_product");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("product_flow_type", "product_fullscreen_card", c330210CqG);
        appendParam("promotion_message_bar", this.a, c330210CqG);
        appendParam("campaign_sub_type", this.b, c330210CqG);
        appendParam("label_name", this.e, c330210CqG);
        appendParam("belt_detail", this.c, c330210CqG);
        appendParam("aftersale_information", this.d, c330210CqG);
        appendParam("display_rank", this.f, c330210CqG);
        appendParam("ecom_type", this.g, c330210CqG);
        appendParam("is_with_video", this.h, c330210CqG);
        appendParam("num_label_type", this.i, c330210CqG);
        appendParam("inflow_recommend_type", this.j, c330210CqG);
        appendParam("previous_page", this.k, c330210CqG);
        appendParam("inflow_product_card_mode", this.l);
        appendParam("cost_price", this.f1497m, c330210CqG);
        appendParam("real_price", this.n, c330210CqG);
        appendParam("min_sku_price", this.o, c330210CqG);
        appendParam("max_sku_price", this.p, c330210CqG);
        appendParam("recommend_info", this.q, c330210CqG);
        appendParam("enter_from", this.r, c330210CqG);
        appendParam("page_name", this.s, c330210CqG);
        appendParam("module_label", this.f1498t, c330210CqG);
        appendParam("user_type", this.u, c330210CqG);
        appendParam("coupon_name", this.v, c330210CqG);
        appendParam("bst_group_type", this.w, c330210CqG);
        appendParam("with_sku", this.x, c330210CqG);
        appendParam("new_gift_type", this.y, c330210CqG);
        appendParam("product_id", this.A, c330210CqG);
        appendParam("discount_activity_type", this.C, c330210CqG);
        appendParam("discount_activity_id", this.D, c330210CqG);
        appendParam("price_type", this.E, c330210CqG);
        if (C337620D5h.LIZJ(this.B)) {
            appendParam("cid", this.B);
        }
        appendParam("btm_id", this.z);
        appendParam("price_info", this.F, c330210CqG);
        appendParam("standard_track_param", this.G, c330210CqG);
        appendParam("standard_product_marketing_param", this.H, c330210CqG);
    }
}
