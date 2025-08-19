package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0NtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612350NtG extends BaseMetricsEvent {
    public Long a;
    public String b;
    public String c;
    public String d;

    public C612350NtG() {
        super("store_search_input_duration");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.a);
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("duration", strValueOf, c330210CqG);
        appendParam("final_status", this.b, c330210CqG);
        appendParam("author_id", this.c, c330210CqG);
        appendParam("source_page", this.d, c330210CqG);
    }
}
