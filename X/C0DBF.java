package X;

/* renamed from: X.0DBF, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DBF extends C0DBG {
    public String d;

    public C0DBF() {
        super("pd_matching_buy_reduce_tab_click");
    }

    @Override // X.C0DBG, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        super.buildParams();
        String str = this.d;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("ecom_group_type", str, c330210CqG);
        appendParam("combination_id", null, c330210CqG);
    }
}
