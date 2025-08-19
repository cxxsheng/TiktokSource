package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15UQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15UQ extends BaseMetricsEvent {
    public static String u = "全部";
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public String f4183m;
    public String n;
    public final String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f4184t;

    public C15UQ() {
        super("click_comment_like");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f4183m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "0";
        this.s = "";
        this.f4184t = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("page_name", "product_detail", c330210CqG);
        appendParam("source_page", "product_detail", c330210CqG);
        appendParam("enter_method", this.c, c330210CqG);
        appendParam("author_id", this.a, c330210CqG);
        appendParam("group_id", this.b, c330210CqG);
        appendParam("follow_status", this.d, c330210CqG);
        appendParam("commodity_id", this.e, c330210CqG);
        appendParam("product_id", this.f, c330210CqG);
        appendParam("commodity_type", this.g, c330210CqG);
        appendParam("carrier_source", this.h, c330210CqG);
        appendParam("source_method", this.i, c330210CqG);
        appendParam("entrance_info", this.j, c330210CqG);
        appendParam("comment_entrance", this.o, c330210CqG);
        appendParam("comment_tag", this.k, c330210CqG);
        appendParam("search_id", this.l, c330210CqG);
        appendParam("comment_id", this.f4183m, c330210CqG);
        appendParam("type", this.n, c330210CqG);
        appendParam("is_append", this.p, c330210CqG);
        appendParam("comment_switch_type", this.q, c330210CqG);
        appendParam("is_comment_big_pic_like", this.r, c330210CqG);
        appendParam("comment_module", this.s, c330210CqG);
        appendParam("with_same_comment", this.f4184t, c330210CqG);
    }
}
