package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344630DWg extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    public C344630DWg() {
        super("click_comment_like");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_id", str, c330210CqG);
        appendParam("comment_rank", this.b, c330210CqG);
        appendParam("type", this.c, c330210CqG);
    }
}
