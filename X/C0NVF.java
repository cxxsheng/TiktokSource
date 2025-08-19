package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0NVF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVF extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;

    public C0NVF() {
        super("show_product_list");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.d;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("author_id", str, c330210CqG);
        appendParam("entrance_location", this.e, c330210CqG);
        appendParam("enter_from", this.a, c330210CqG);
        appendParam("source_page", this.f, c330210CqG);
        appendParam("page_name", this.b, c330210CqG);
        appendParam("page_type", this.c, c330210CqG);
        appendParam("tab_name", this.g, c330210CqG);
        appendParam("click_type", null, c330210CqG);
        appendParam("temp_id", this.h, c330210CqG);
        appendParam("customer_id", this.i, c330210CqG);
        appendParam("is_enter_preview", this.j, c330210CqG);
    }
}
