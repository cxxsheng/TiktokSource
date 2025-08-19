package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0CxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334630CxO extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;

    public C334630CxO() {
        super("product_ranking_entrance_click");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        appendParam("page_name", this.a, c330210CqG);
        appendParam("entrance_position", null, c330210CqG);
        appendParam("rank_id", this.c, c330210CqG);
        appendParam("product_id", this.d, c330210CqG);
        appendParam("spu_rank", null, c330210CqG);
        appendParam("display_rank", this.b, c330210CqG);
        appendParam("inflow_list_type", null, c330210CqG);
        appendParam("ecom_entrance_form", null, c330210CqG);
        appendParam("commodity_id", null, c330210CqG);
        appendParam("commodity_type", null, c330210CqG);
        appendParam("source_page", null, c330210CqG);
        appendParam("module_label", null, c330210CqG);
    }
}
