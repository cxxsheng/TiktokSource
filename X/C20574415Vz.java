package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20574415Vz extends BaseMetricsEvent {
    public long a;
    public String b;

    public C20574415Vz() {
        super("ecom_stay_time");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.a);
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("duration", strValueOf, c330210CqG);
        appendParam("action_type", this.b, c330210CqG);
    }
}
