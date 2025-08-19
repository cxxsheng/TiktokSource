package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342180DMv extends BaseMetricsEvent {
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
        appendParam("product_id", this.b, c330210CqG);
        appendParam("commodity_id", this.c, c330210CqG);
        appendParam("commodity_type", this.d, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C342180DMv(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
