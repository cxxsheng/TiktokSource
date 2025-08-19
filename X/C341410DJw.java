package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DJw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341410DJw extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("product_id", this.a);
        appendParam("search_words_group", this.b);
        appendParam("module_label", "guess_you_like_product");
        appendParam("search_words_content", this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C341410DJw(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
