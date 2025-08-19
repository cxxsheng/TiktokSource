package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DBU, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DBU extends BaseMetricsEvent {
    public int a;

    public C0DBU() {
        super("nomore_product_text");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.a);
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("similar_product_show_cnt", strValueOf, C330200CqF.LIZIZ);
    }
}
