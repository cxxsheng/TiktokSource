package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DNy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342470DNy extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public Integer e;
    public String f;

    public C342470DNy() {
        super("slide_product_big_picture");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("enter_method_pic", str, c330210CqG);
        appendParam("page_name", null, c330210CqG);
        appendParam("source_page", null, c330210CqG);
        appendParam("previous_page", this.b, c330210CqG);
        appendParam("enter_method", null, c330210CqG);
        appendParam("author_id", null, c330210CqG);
        appendParam("group_id", null, c330210CqG);
        appendParam("item_id", this.c, c330210CqG);
        appendParam("from_group_id", this.d, c330210CqG);
        appendParam("follow_status", followStatus(null, null), c330210CqG);
        appendParam("commodity_id", null, c330210CqG);
        appendParam("product_id", null, c330210CqG);
        appendParam("commodity_type", null, c330210CqG);
        appendParam("item_order", String.valueOf(this.e), c330210CqG);
        appendParam("carrier_source", null, c330210CqG);
        appendParam("source_method", null, c330210CqG);
        appendParam("entrance_info", null, c330210CqG);
        appendParam("log_extra", this.f, c330210CqG);
    }
}
