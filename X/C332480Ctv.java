package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0Ctv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332480Ctv extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;

    public C332480Ctv() {
        super("click_ecom_similar");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("ecom_type", str, c330210CqG);
        appendParam("enter_method", this.b, c330210CqG);
        appendParam("product_id", this.c, c330210CqG);
        appendParam("commodity_type", this.d, c330210CqG);
    }
}
