package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0Cet, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323160Cet extends BaseMetricsEvent {
    public String a;

    public C323160Cet() {
        super("product_extra_info_click");
        this.a = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("info_name", str, C330200CqF.LIZIZ);
    }
}
