package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DO2, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DO2 extends BaseMetricsEvent {
    public String a;

    public C0DO2() {
        super("similar_product_homepage_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("keys_cnt", str, C330200CqF.LIZIZ);
    }
}
