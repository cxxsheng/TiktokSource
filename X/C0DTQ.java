package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DTQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DTQ extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;

    public C0DTQ() {
        super("inflow_rd_core_params_monitor");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("c_biz_combo", str, c330210CqG);
        appendParam("buyin_track", this.b, c330210CqG);
        appendParam("item_id", this.c, c330210CqG);
        appendParam("promotion_id", this.d, c330210CqG);
        appendParam("author_id", this.e, c330210CqG);
        appendParam("request_id", this.f, c330210CqG);
        appendParam("user_id", this.g, c330210CqG);
        appendParam("is_preload", this.h, c330210CqG);
    }
}
