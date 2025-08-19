package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DI1, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DI1 extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("label_content_type", "product_card", c330210CqG);
        appendParam("label_id", this.a, c330210CqG);
        appendParam("label_name", this.b, c330210CqG);
        appendParam("label_info", this.c, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DI1(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
