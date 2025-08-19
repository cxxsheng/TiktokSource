package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340970DIe extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public C340970DIe() {
        super("click_exchange_coupon_entrance");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("page_name", str, c330210CqG);
        appendParam("previous_page", this.b, c330210CqG);
        appendParam("panel_name", this.c, c330210CqG);
        appendParam("exchange_coupon_activity_name", this.d, c330210CqG);
        appendParam("click_type", this.e, c330210CqG);
        appendParam("content_id", this.f, c330210CqG);
        appendParam("product_id", this.g, c330210CqG);
    }
}
