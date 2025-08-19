package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DLP, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DLP extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    public C0DLP() {
        super("aftersale_information_right");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("page_name", str, c330210CqG);
        appendParam("product_id", this.b, c330210CqG);
        appendParam("group_id", this.c, c330210CqG);
        appendParam("text", this.d, c330210CqG);
        appendParam("module_label", this.e, c330210CqG);
    }
}
