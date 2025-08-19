package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339030DAs extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public C339030DAs() {
        super("ecom_share_button_show");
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
        appendParam("author_id", this.e, c330210CqG);
        appendParam("module_label", this.f, c330210CqG);
        appendParam("inflow_product_card_mode", this.g);
    }
}
