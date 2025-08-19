package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15UV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15UV extends BaseMetricsEvent {
    public String a;
    public String b;
    public Integer c;
    public Integer d;
    public Integer e;
    public Integer f;
    public String g;
    public String h;
    public String i;
    public Integer j;

    public C15UV() {
        super("comment_content_exit");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.f);
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("show_num", strValueOf, c330210CqG);
        appendParam("action_type", String.valueOf(this.g), c330210CqG);
        appendParam("content_type", this.a, c330210CqG);
        appendParam("comment_id", this.b, c330210CqG);
        appendParam("comment_rank", String.valueOf(this.c), c330210CqG);
        appendParam("picture_num", String.valueOf(this.d), c330210CqG);
        appendParam("video_num", String.valueOf(this.e), c330210CqG);
        appendParam("comment_switch_type", String.valueOf(this.h), c330210CqG);
        appendParam("user_comment_level", String.valueOf(this.i), c330210CqG);
        appendParam("content_rank", String.valueOf(this.j), c330210CqG);
    }
}
