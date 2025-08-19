package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0Cy4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335050Cy4 extends BaseMetricsEvent {
    public String a;

    public C335050Cy4() {
        super("invalid_activity_event");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("page_location", str, C330200CqF.LIZIZ);
    }
}
