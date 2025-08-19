package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D96, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D96 extends BaseMetricsEvent {
    public String a;
    public String b;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("entrance_location", String.valueOf(this.a));
        appendParam("enter_from", this.b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D96(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
