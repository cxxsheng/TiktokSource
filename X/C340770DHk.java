package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340770DHk extends BaseMetricsEvent {
    public String a;
    public final String b;
    public final String c;
    public String d;
    public String e;
    public String f;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("duration", str, c330210CqG);
        appendParam("final_status", null, c330210CqG);
        appendParam("from_group_id", null, c330210CqG);
        appendParam("author_id", null, c330210CqG);
        appendParam("room_id", null, c330210CqG);
        appendParam("live_group_id", null, c330210CqG);
        appendParam("source_method", null, c330210CqG);
        appendParam("carrier_source", null, c330210CqG);
        appendParam("source_page", null, c330210CqG);
        appendParam("previous_page", null, c330210CqG);
        appendParam("enter_method", null, c330210CqG);
        appendParam("product_id", null, c330210CqG);
        appendParam("follow_status", followStatus(null, null), c330210CqG);
        appendParam("entrance_info", null, c330210CqG);
        appendParam("page_name", null, c330210CqG);
        appendParam("group_id", null, c330210CqG);
        appendParam("commodity_id", null, c330210CqG);
        appendParam("commodity_type", null, c330210CqG);
        appendParam("virtual_commodity_flag", this.b, c330210CqG);
        appendParam("with_coupon", this.c, c330210CqG);
        appendParam("button_status", null, c330210CqG);
        appendParam("search_id", this.d, c330210CqG);
        appendParam("entrance_info", null, c330210CqG);
        appendParam("page_type", this.e, c330210CqG);
        appendParam("ecom_message_show_pv", null, c330210CqG);
        appendParam("close_method", this.f, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C340770DHk(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.b = "0";
        this.c = "0";
    }
}
