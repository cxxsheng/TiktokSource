package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DGE, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DGE extends BaseMetricsEvent {
    public int a;
    public String b;
    public String c;

    public C0DGE() {
        super("inflow_ngroup_product_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        appendParam("module_label", this.c, c330210CqG);
        appendParam("is_multigroupbuying", String.valueOf(this.a), c330210CqG);
        appendParam("multigroupbuying_state", this.b, c330210CqG);
    }
}
