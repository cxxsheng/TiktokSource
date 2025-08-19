package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0D64, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D64 extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    public C0D64() {
        super("click_product_main_picture");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("commodity_id", null, c330210CqG);
        appendParam("commodity_type", null, c330210CqG);
        appendParam("author_id", null, c330210CqG);
        appendParam("source_page", null, c330210CqG);
        appendParam("group_id", null, c330210CqG);
        appendParam("page_name", null, c330210CqG);
        appendParam("source_method", null, c330210CqG);
        appendParam("previous_page", this.a, c330210CqG);
        appendParam("enter_method", null, c330210CqG);
        appendParam("product_id", null, c330210CqG);
        appendParam("follow_status", followStatus(null, null), c330210CqG);
        appendParam("log_extra", this.b, c330210CqG);
        appendParam("page_type", this.c, c330210CqG);
    }
}
