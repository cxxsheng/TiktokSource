package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DTS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DTS extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("page_name", str, c330210CqG);
        appendParam("coupon_text", this.b, c330210CqG);
        appendParam("button_type", this.c, c330210CqG);
        appendParam("module_label", this.d, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DTS(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
