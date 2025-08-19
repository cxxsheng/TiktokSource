package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339580DCv extends BaseMetricsEvent {
    public int a;
    public String b;
    public int c;
    public String d;

    public C339580DCv() {
        super("inflow_ngroup_product_click");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        appendParam("module_label", this.d, c330210CqG);
        appendParam("is_multigroupbuying", String.valueOf(this.a), c330210CqG);
        appendParam("multigroupbuying_state", this.b, c330210CqG);
        appendParam("ngroup_buy_type", String.valueOf(this.c), c330210CqG);
    }
}
