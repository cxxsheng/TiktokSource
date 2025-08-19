package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344650DWi extends BaseMetricsEvent {
    public String a;
    public Integer b;
    public String c;

    public C344650DWi() {
        super("kol_selected_comment_page_click");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("page_type", str, c330210CqG);
        appendParam("all_video_cnt", String.valueOf(this.b), c330210CqG);
        appendParam("action_type", this.c, c330210CqG);
    }
}
