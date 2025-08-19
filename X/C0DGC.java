package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DGC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DGC extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public Integer e;

    public C0DGC() {
        super("inflow_scrolling_info");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        int i;
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("page_name", str, c330210CqG);
        appendParam("product_id", this.b, c330210CqG);
        appendParam("promotion_id", this.c, c330210CqG);
        Integer num = this.e;
        if (num != null && num.intValue() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        appendParam("is_first_main_card", String.valueOf(i), c330210CqG);
        appendParam("group_id", this.d, c330210CqG);
    }
}
