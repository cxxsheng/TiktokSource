package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DRL, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DRL extends BaseMetricsEvent {
    public static String c = "";
    public static String d = "";
    public static String e = "";
    public String a;
    public int b;

    public C0DRL() {
        super("show_commerce_toast");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        int i = this.b;
        if (i == 1) {
            String strValueOf = String.valueOf(i);
            InterfaceC330220CqH.LIZ.getClass();
            appendParam("is_live", strValueOf, C330200CqF.LIZIZ);
        }
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("action_type", str, c330210CqG);
        appendParam("ecom_group_type", c, c330210CqG);
        appendParam("ecom_entrance_form", d, c330210CqG);
        appendParam("carrier_source", e, c330210CqG);
    }
}
