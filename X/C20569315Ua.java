package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20569315Ua extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_entrance", null, c330210CqG);
        appendParam("comment_module", null, c330210CqG);
        appendParam("page_name", null, c330210CqG);
        appendParam("tab_name", this.a, c330210CqG);
        appendParam("tab_num", this.b, c330210CqG);
        appendParam("tab_order", this.c, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20569315Ua(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
