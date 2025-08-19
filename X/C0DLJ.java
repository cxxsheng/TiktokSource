package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DLJ, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DLJ extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("enter_from", this.a);
        appendParam("enter_method", this.b);
        appendParam("search_id", this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DLJ(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
