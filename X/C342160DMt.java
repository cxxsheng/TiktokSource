package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342160DMt extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    public C342160DMt() {
        super("add_cart_toast_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("module_label", this.a);
        appendParam("page_name", null);
        appendParam("ecom_group_type", this.b);
        appendParam("source_page", null);
        appendParam("ecom_entrance_form", null);
        appendParam("author_id", null);
        appendParam("group_id", null);
        appendParam("follow_status", null);
        appendParam("commodity_id", this.c);
        appendParam("product_id", this.d);
        appendParam("commodity_type", this.e);
    }
}
