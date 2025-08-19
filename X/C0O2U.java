package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O2U, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O2U extends BaseMetricsEvent {
    public final Map<String, String> a;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0O2U(String event, Map<String, String> trackParams) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        this.a = trackParams;
    }
}
