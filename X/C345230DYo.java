package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DYo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345230DYo extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public Integer i;
    public String j;

    public C345230DYo() {
        super("click_ec_outside_confirm_toast");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("commodity_type", str, c330210CqG);
        appendParam("commodity_id", this.b, c330210CqG);
        appendParam("click_type", this.c, c330210CqG);
        appendParam("page_name", this.e, c330210CqG);
        appendParam("carrier_type", this.f, c330210CqG);
        appendParam("group_id", this.g, c330210CqG);
        appendParam("author_id", this.h, c330210CqG);
        appendParam("follow_status", followStatus(this.i, this.h), c330210CqG);
        appendParam("page_name", this.e, c330210CqG);
        appendParam("source_page", this.j, c330210CqG);
        appendParam("enter_from", this.d, c330210CqG);
    }
}
