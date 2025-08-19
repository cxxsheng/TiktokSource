package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DFJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFJ extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    public C0DFJ() {
        super("click_inflow_switch_tab");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("page_name", "product_flow_page");
        appendParam("source_page", this.a);
        appendParam("ecom_entrance_form", this.b);
        appendParam("author_id", this.c);
        appendParam("group_id", this.d);
        appendParam("inflow_product_card_mode_after_click", this.f);
        appendParam("inflow_product_card_mode", this.e);
    }
}
