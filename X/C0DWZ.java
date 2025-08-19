package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DWZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWZ extends BaseMetricsEvent {
    public String a;
    public String b;

    public C0DWZ() {
        super("single_comment_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_id", str, c330210CqG);
        appendParam("comment_rank", this.b, c330210CqG);
    }
}
