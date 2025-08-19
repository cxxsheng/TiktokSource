package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15Uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20570015Uh extends BaseMetricsEvent {
    public String a;

    public C20570015Uh() {
        super("comment_card_pic_switch_click");
        this.a = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("comment_switch_type", str, C330200CqF.LIZIZ);
    }
}
