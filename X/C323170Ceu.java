package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0Ceu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323170Ceu extends BaseMetricsEvent {
    public Long a;

    public C323170Ceu() {
        super("deeplink_success_c");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.a);
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("leave_timestamp", strValueOf, C330200CqF.LIZIZ);
    }
}
