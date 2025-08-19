package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341310DJm extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;

    public C341310DJm() {
        super("product_flow_page_guide_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("trigger", str, c330210CqG);
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        appendParam("page_name", "product_flow_page", c330210CqG);
        appendParam("group_id", this.b, c330210CqG);
        appendParam("author_id", this.c, c330210CqG);
        appendParam("enter_from", this.d, c330210CqG);
    }
}
