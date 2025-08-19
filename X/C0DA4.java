package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DA4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DA4 extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public C0DA4() {
        super("click_comment_button");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("request_id", str, c330210CqG);
        appendParam("enter_from", this.b, c330210CqG);
        appendParam("page_name", this.c, c330210CqG);
        appendParam("product_id", this.d, c330210CqG);
        appendParam("group_id", this.e, c330210CqG);
        appendParam("module_label", this.f, c330210CqG);
        appendParam("inflow_product_card_mode", this.g);
    }
}
