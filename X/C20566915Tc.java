package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15Tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20566915Tc extends BaseMetricsEvent {
    public String a;
    public final String b;
    public String c;
    public String d;
    public final String e;
    public final String f;
    public String g;
    public final String h;
    public String i;
    public final String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f4176m;
    public Integer n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f4177t;
    public String u;
    public String v;
    public String w;

    public C20566915Tc() {
        super("single_comment_show");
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
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.f4177t = "0";
        this.u = "";
        this.v = "";
        this.w = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.h;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_entrance", str, c330210CqG);
        appendParam("product_id", this.a, c330210CqG);
        appendParam("author_id", this.b, c330210CqG);
        appendParam("comment_id", this.c, c330210CqG);
        appendParam("comment_rank", this.d, c330210CqG);
        appendParam("source_page", this.e, c330210CqG);
        appendParam("comment_module", this.f, c330210CqG);
        appendParam("label_name", this.g, c330210CqG);
        appendParam("page_name", this.j, c330210CqG);
        appendParam("is_append", this.k, c330210CqG);
        appendParam("business_type", this.i, c330210CqG);
        appendParam("user_comment_level", this.l, c330210CqG);
        appendParam("picture_num", String.valueOf(this.f4176m), c330210CqG);
        appendParam("video_num", String.valueOf(this.n), c330210CqG);
        appendParam("with_same_comment", this.p, c330210CqG);
        appendParam("comment_module", this.o, c330210CqG);
        appendParam("is_anonymous", this.q, c330210CqG);
        appendParam("is_repeat_customer", this.r, c330210CqG);
        appendParam("is_live_fan_group", this.s, c330210CqG);
        appendParam("comment_type", this.f4177t, c330210CqG);
        appendParam("tab_name", this.u, c330210CqG);
        appendParam("tag_name", this.v, c330210CqG);
        appendParam("if_positive", this.w, c330210CqG);
    }
}
