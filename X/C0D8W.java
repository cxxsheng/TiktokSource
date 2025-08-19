package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0D8W, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D8W extends BaseMetricsEvent {
    public static String a = "";
    public static String b = "";
    public static String c = "";

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("action_type", null, c330210CqG);
        appendParam("ecom_group_type", a, c330210CqG);
        appendParam("ecom_entrance_form", b, c330210CqG);
        appendParam("carrier_source", c, c330210CqG);
    }
}
