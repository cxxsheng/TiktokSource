package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DRY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DRY extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    public C0DRY() {
        super("inflow_toast_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("page_name", "product_flow_page");
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("source_page", "product_detail", c330210CqG);
        appendParam("enter_from", "ecom_video_product_inner", c330210CqG);
        appendParam("coupon_info", this.a);
        appendParam("coupon_id", this.b);
        appendParam("coupon_type", this.c);
    }
}
