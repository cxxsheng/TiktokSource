package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0CkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326660CkX extends BaseMetricsEvent {
    public String a;

    public C326660CkX() {
        super("product_extra_info_show");
        this.a = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("info_name", str, C330200CqF.LIZIZ);
    }
}
