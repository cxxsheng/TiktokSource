package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341910DLu extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        appendParam("page_name", "product_flow_page", c330210CqG);
        appendParam("group_id", this.a, c330210CqG);
        appendParam("amount", this.b, c330210CqG);
        appendParam("expired_minute", this.c, c330210CqG);
        appendParam("benefit_type", this.d, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C341910DLu(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
