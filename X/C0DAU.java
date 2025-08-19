package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DAU, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAU extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;

    public C0DAU() {
        super("presell_reserve_success_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("carrier_source", null, c330210CqG);
        appendParam("is_special", this.a, c330210CqG);
        appendParam("campaign_sub_type", null, c330210CqG);
        appendParam("page_type", this.b, c330210CqG);
        appendParam("enter_from", this.c, c330210CqG);
        appendParam("product_flow_type", this.d, c330210CqG);
    }
}
