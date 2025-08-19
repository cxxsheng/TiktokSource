package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15S5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15S5 extends BaseMetricsEvent {
    public int a;

    public C15S5() {
        super("product_detail_enter_comment_event");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("enter_count", String.valueOf(this.a));
    }
}
