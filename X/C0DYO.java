package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DYO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DYO extends BaseMetricsEvent {
    public Long a;
    public Long b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;

    public C0DYO() {
        super("open_appback_c");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.a);
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("return_timestamp", strValueOf, c330210CqG);
        appendParam("duration", String.valueOf(this.b), c330210CqG);
        appendParam("source_page", this.c, c330210CqG);
        appendParam("author_id", this.d, c330210CqG);
        appendParam("group_id", this.e, c330210CqG);
        appendParam("commodity_id", this.f, c330210CqG);
        appendParam("product_id", this.g, c330210CqG);
        appendParam("commodity_type", this.h, c330210CqG);
    }
}
