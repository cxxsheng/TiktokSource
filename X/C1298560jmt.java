package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0jmt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298560jmt extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public Long g;

    public C1298560jmt() {
        super("ec_click_aweme_return");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.g);
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("duration", strValueOf, c330210CqG);
        appendParam("enter_method", this.f, c330210CqG);
        appendParam("commodity_id", this.a, c330210CqG);
        appendParam("commodity_type", this.b, c330210CqG);
        appendParam("group_id", this.c, c330210CqG);
        appendParam("author_id", this.d, c330210CqG);
        appendParam("previous_page", this.e, c330210CqG);
    }
}
