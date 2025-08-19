package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0Cwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334250Cwm extends BaseMetricsEvent {
    public String a;
    public String b;

    public C334250Cwm() {
        super("close_product_detail_preload");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("page_type", str, c330210CqG);
        appendParam("close_method", this.b, c330210CqG);
    }
}
