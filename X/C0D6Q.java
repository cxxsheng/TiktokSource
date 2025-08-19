package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0D6Q, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6Q extends BaseMetricsEvent {
    public String a;

    public C0D6Q() {
        super("invalid_activity_event");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("page_location", str, C330200CqF.LIZIZ);
    }
}
