package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15Ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20570115Ui extends BaseMetricsEvent {
    public String a;

    public C20570115Ui() {
        super("comment_card_pic_switch_show");
        this.a = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("comment_switch_type", str, C330200CqF.LIZIZ);
    }
}
