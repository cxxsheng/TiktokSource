package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DUD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DUD extends BaseMetricsEvent {
    public int a;
    public long b;
    public int c;

    public C0DUD() {
        super("comment_pic_sub_to_final_duration");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.a);
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("type", strValueOf, c330210CqG);
        appendParam("duration", String.valueOf(this.b), c330210CqG);
        appendParam("is_first_pic", String.valueOf(this.c), c330210CqG);
    }
}
