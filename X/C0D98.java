package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0D98, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D98 extends BaseMetricsEvent {
    public String a;
    public String b;

    public C0D98() {
        super("click_order_entrance");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("enter_from", str, c330210CqG);
        appendParam("carrier_source", this.b, c330210CqG);
        appendParam("inflow_product_card_mode", null);
    }
}
