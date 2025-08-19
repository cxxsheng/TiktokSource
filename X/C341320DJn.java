package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341320DJn extends BaseMetricsEvent {
    public Integer a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    public C341320DJn() {
        super("trending_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("words_num", String.valueOf(this.a));
        appendParam("enter_from", "search_order_center_product_flow_page");
        appendParam("impr_id", this.b);
        appendParam("words_source", this.c);
        appendParam("enter_from_second", this.d);
        appendParam("from_gid", this.e);
        appendParam("guess_like_item_rank", this.f);
    }
}
