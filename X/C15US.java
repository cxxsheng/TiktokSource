package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.15US, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15US extends BaseMetricsEvent {
    public String a;
    public String b;
    public Integer c;
    public Integer d;
    public Integer e;
    public String f;
    public String g;
    public Integer h;
    public boolean i;
    public String j;
    public String k;

    public C15US() {
        super("comment_content_show");
        this.f = "";
        this.g = "";
        this.j = "";
        this.k = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str;
        String str2 = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("content_type", str2, c330210CqG);
        appendParam("comment_id", this.b, c330210CqG);
        appendParam("comment_rank", String.valueOf(this.c), c330210CqG);
        appendParam("content_rank", String.valueOf(this.h), c330210CqG);
        appendParam("picture_num", String.valueOf(this.d), c330210CqG);
        appendParam("video_num", String.valueOf(this.e), c330210CqG);
        appendParam("comment_switch_type", this.g, c330210CqG);
        if (this.i) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        appendParam("is_comment_big_pic", str, c330210CqG);
        appendParam("user_comment_level", this.f, c330210CqG);
        appendParam("comment_module", this.j, c330210CqG);
        appendParam("with_same_comment", this.k, c330210CqG);
    }
}
