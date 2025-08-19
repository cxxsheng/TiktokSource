package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DIQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DIQ extends BaseMetricsEvent {
    public String a;

    public C0DIQ() {
        super("label_group_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("label_content_type", "label_group", C330200CqF.LIZIZ);
        appendParam("label_group_show_name", this.a);
    }
}
