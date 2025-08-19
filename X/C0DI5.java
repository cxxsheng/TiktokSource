package X;

import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0DI5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DI5 extends AbstractC340810DHo {
    public String j;

    public C0DI5() {
        super("inflow_price_feedback_panel_click");
    }

    @Override // X.AbstractC340810DHo, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        super.buildParams();
        String str = this.j;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam(MiPushMessage.KEY_TITLE, str, C330200CqF.LIZIZ);
    }
}
