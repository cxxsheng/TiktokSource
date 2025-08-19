package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20570215Uj extends BaseMetricsEvent {
    public String a;
    public String b;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("product_id", this.a);
        appendParam("comment_module", this.b);
        appendParam("page_name", "comment_card");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20570215Uj(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
        this.a = "";
        this.b = "";
    }
}
