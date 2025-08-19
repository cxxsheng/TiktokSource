package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359250Dw0 extends BaseMetricsEvent {
    public String a;
    public long b;
    public long c;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("enter_from", this.a);
        appendParam("product_id", String.valueOf(this.b));
        appendParam("comment_id", String.valueOf(this.c));
        appendParam("page_name", "comment_card");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C359250Dw0(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
        this.a = "";
    }
}
