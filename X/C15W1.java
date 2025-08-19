package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15W1, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15W1 extends BaseMetricsEvent {
    public String a;

    public C15W1() {
        super("show_comment_detail_page");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("action_type", str, C330200CqF.LIZIZ);
    }
}
