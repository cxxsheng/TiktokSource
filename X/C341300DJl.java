package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341300DJl extends BaseMetricsEvent {
    public Integer a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("words_source", this.d);
        appendParam("words_position", String.valueOf(this.a));
        appendParam("words_content", this.b);
        appendParam("enter_from", "search_order_center_product_flow_page");
        appendParam("enter_from_second", this.f);
        appendParam("impr_id", this.c);
        appendParam("group_id", this.e);
        appendParam("from_gid", this.g);
        appendParam("guess_like_item_rank", this.h);
        appendParam("group_result_id", this.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C341300DJl(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
