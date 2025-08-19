package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DXQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DXQ extends BaseMetricsEvent {
    public String a;
    public String b;

    public C0DXQ() {
        super("click_comment_like");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("action_type", str, c330210CqG);
        appendParam("type", this.b, c330210CqG);
    }
}
