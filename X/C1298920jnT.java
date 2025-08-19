package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0jnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298920jnT extends BaseMetricsEvent {
    public Integer a;

    public C1298920jnT() {
        super("deep_feed_load_more");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        Integer num = this.a;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("state", string, C330200CqF.LIZIZ);
    }
}
