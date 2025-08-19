package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15UK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15UK extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    public C15UK() {
        super("show_select_comment");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_entrance", null, c330210CqG);
        appendParam("comment_module", this.a, c330210CqG);
        appendParam("product_id", this.b, c330210CqG);
        appendParam("is_show_sku", this.c, c330210CqG);
    }
}
