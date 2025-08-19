package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DIE, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DIE extends BaseMetricsEvent {
    public String a;

    public C0DIE() {
        super("click_cart");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("inflow_product_card_mode", this.a);
    }
}
