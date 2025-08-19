package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DMQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DMQ extends BaseMetricsEvent {
    public String a;
    public String b;

    public C0DMQ() {
        super("close_product_detail");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("close_method", str, c330210CqG);
        appendParam("page_type", this.b, c330210CqG);
    }
}
