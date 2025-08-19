package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0NSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598400NSh extends BaseMetricsEvent {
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
    public final String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f1846m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    public C598400NSh() {
        super("search");
        this.k = "store_page";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.p;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("shop_id", str, c330210CqG);
        appendParam("enter_from_second", this.o, c330210CqG);
        appendParam("follow_status", this.n, c330210CqG);
        appendParam("entrance_info", this.f1846m, c330210CqG);
        appendParam("author_id", this.l, c330210CqG);
        appendParam("source_page", this.k, c330210CqG);
        appendParam("sort_by", this.j, c330210CqG);
        appendParam("store_type", this.i, c330210CqG);
        appendParam("is_success", this.h, c330210CqG);
        appendParam("search_keyword", this.g, c330210CqG);
        appendParam("page_name", this.f, c330210CqG);
        appendParam("enter_method", this.e, c330210CqG);
        appendParam("impr_id", this.d, c330210CqG);
        appendParam("log_pb", this.c, c330210CqG);
        appendParam("search_type", this.b, c330210CqG);
        appendParam("enter_from", this.a, c330210CqG);
        appendParam("group_id", this.q, c330210CqG);
        appendParam("sug_type", this.r, c330210CqG);
        appendParam("request_id", this.s, c330210CqG);
    }
}
