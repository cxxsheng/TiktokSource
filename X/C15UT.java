package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15UT, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15UT extends BaseMetricsEvent {
    public String a;
    public String b;
    public Integer c;
    public Integer d;
    public Integer e;
    public String f;
    public String g;
    public Integer h;
    public String i;
    public String j;

    public C15UT() {
        super("comment_content_click");
        this.f = "";
        this.g = "";
        this.i = "";
        this.j = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("content_type", str, c330210CqG);
        appendParam("comment_id", this.b, c330210CqG);
        appendParam("comment_rank", String.valueOf(this.c), c330210CqG);
        appendParam("content_rank", String.valueOf(this.h), c330210CqG);
        appendParam("picture_num", String.valueOf(this.d), c330210CqG);
        appendParam("video_num", String.valueOf(this.e), c330210CqG);
        appendParam("comment_switch_type", this.g, c330210CqG);
        appendParam("user_comment_level", this.f, c330210CqG);
        appendParam("comment_module", this.i, c330210CqG);
        appendParam("with_same_comment", this.j, c330210CqG);
    }
}
