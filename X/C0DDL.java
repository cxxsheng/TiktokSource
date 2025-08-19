package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DDL, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDL extends BaseMetricsEvent {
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

    public C0DDL() {
        super("product_ranking_entrance_click");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        appendParam("page_name", this.a, c330210CqG);
        appendParam("entrance_position", this.h, c330210CqG);
        appendParam("rank_id", this.k, c330210CqG);
        appendParam("product_id", this.l, c330210CqG);
        appendParam("spu_rank", this.i, c330210CqG);
        appendParam("display_rank", this.c, c330210CqG);
        appendParam("inflow_list_type", this.j, c330210CqG);
        appendParam("ecom_entrance_form", this.b, c330210CqG);
        appendParam("commodity_id", this.d, c330210CqG);
        appendParam("commodity_type", this.e, c330210CqG);
        appendParam("source_page", this.f, c330210CqG);
        appendParam("module_label", this.g, c330210CqG);
    }
}
