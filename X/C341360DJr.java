package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341360DJr extends BaseMetricsEvent {
    public String a;
    public String b;

    public C341360DJr() {
        super("inflow_search_slide");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("slide_type", str, c330210CqG);
        appendParam("enter_from", this.b, c330210CqG);
    }
}
