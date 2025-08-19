package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20569415Ub extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;

    public C20569415Ub() {
        super("comfirm_select_comment");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_entrance", null, c330210CqG);
        appendParam("comment_module", this.a, c330210CqG);
        appendParam("product_id", this.b, c330210CqG);
        appendParam("click_area", this.c, c330210CqG);
        appendParam("comfirm_status", this.d, c330210CqG);
    }
}
