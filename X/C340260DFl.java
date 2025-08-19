package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340260DFl extends BaseMetricsEvent {
    public String a;

    public C340260DFl() {
        super("show_cart_entrance");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("inflow_product_card_mode", this.a);
    }
}
