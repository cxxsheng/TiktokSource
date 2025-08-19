package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DG0, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DG0 extends BaseMetricsEvent {
    public C0DG0() {
        super("show_search");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("inflow_product_card_mode", null);
    }
}
