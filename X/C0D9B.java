package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0D9B, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9B extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public Integer k;
    public String l;

    public C0D9B() {
        super("share_product");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("group_id", str, c330210CqG);
        appendParam("commodity_id", this.b, c330210CqG);
        appendParam("author_id", this.c, c330210CqG);
        appendParam("carrier_type", this.d, c330210CqG);
        appendParam("commodity_type", this.e, c330210CqG);
        appendParam("platform", null, c330210CqG);
        appendParam("to_user_id", null, c330210CqG);
        appendParam("page_name", this.f, c330210CqG);
        appendParam("source_method", this.h, c330210CqG);
        appendParam("source_page", this.g, c330210CqG);
        appendParam("previous_page", null, c330210CqG);
        appendParam("enter_method", this.i, c330210CqG);
        appendParam("product_id", this.j, c330210CqG);
        appendParam("follow_status", followStatus(this.k, this.c), c330210CqG);
        appendParam("share_third_party", null, c330210CqG);
        appendParam("carrier_source", this.l, c330210CqG);
    }
}
