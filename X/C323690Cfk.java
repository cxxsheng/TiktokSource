package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0Cfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323690Cfk extends BaseMetricsEvent {
    public final String a;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        if (str != null) {
            InterfaceC330220CqH.LIZ.getClass();
            appendParam("label_name", str, C330200CqF.LIZIZ);
        }
    }

    public C323690Cfk(String str) {
        super("label_explanation_click");
        this.a = str;
    }
}
