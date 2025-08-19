package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0D4T, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D4T extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    public C0D4T() {
        super("click_activity_entrance");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("page_name", str, c330210CqG);
        appendParam("module_name", this.b, c330210CqG);
        appendParam("activity_name", this.c, c330210CqG);
    }
}
