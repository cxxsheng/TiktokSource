package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341340DJp extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    public C341340DJp() {
        super("inflow_search_show_product");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("inflow_main_card_location", str, c330210CqG);
        appendParam("enter_from", this.c, c330210CqG);
        appendParam("enter_method", this.b);
    }
}
