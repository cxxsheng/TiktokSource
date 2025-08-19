package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0D4O, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D4O extends BaseMetricsEvent {
    public String a;

    public C0D4O() {
        super("detail_2_order_adparams_from_feed");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("entrance_info", str, C330200CqF.LIZIZ);
    }
}
