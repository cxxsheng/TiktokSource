package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1391905Qc extends BaseMetricsEvent {
    public final Map<String, String> a;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam(this.a);
        appendParam("page_name", "comment_card");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1391905Qc(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
        this.a = new LinkedHashMap();
    }
}
