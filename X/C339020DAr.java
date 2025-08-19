package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339020DAr extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public C339020DAr() {
        super("show_comment_button");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("enter_from", str, c330210CqG);
        appendParam("page_name", this.b, c330210CqG);
        appendParam("product_id", this.c, c330210CqG);
        appendParam("group_id", this.d, c330210CqG);
        appendParam("module_label", this.e, c330210CqG);
        appendParam("comment_module", this.f, c330210CqG);
        appendParam("inflow_product_card_mode", this.g);
    }
}
