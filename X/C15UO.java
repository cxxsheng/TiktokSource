package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15UO, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15UO extends BaseMetricsEvent {
    public String a;
    public final String b;
    public String c;
    public String d;
    public final String e;
    public final String f;
    public String g;
    public final String h;
    public final String i;
    public String j;
    public String k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f4181m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f4182t;

    public C15UO() {
        super("single_comment_click");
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
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.f4182t = "0";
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
        appendParam("page_name", this.i, c330210CqG);
        appendParam("is_append", this.j, c330210CqG);
        appendParam("user_comment_level", this.k, c330210CqG);
        appendParam("picture_num", String.valueOf(this.l), c330210CqG);
        appendParam("video_num", String.valueOf(this.f4181m), c330210CqG);
        appendParam("with_same_comment", this.o, c330210CqG);
        appendParam("comment_module", this.n, c330210CqG);
        appendParam("is_anonymous", this.p, c330210CqG);
        appendParam("is_repeat_customer", this.q, c330210CqG);
        appendParam("is_live_fan_group", this.r, c330210CqG);
        appendParam("click_area", this.s, c330210CqG);
        appendParam("comment_type", this.f4182t, c330210CqG);
    }
}
