package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340010DEm extends BaseMetricsEvent {
    public String a;
    public Integer b;
    public String c;
    public String d;
    public String e;

    public C340010DEm() {
        super("slide_product_main_picture");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("commodity_id", null, c330210CqG);
        appendParam("commodity_type", null, c330210CqG);
        appendParam("source_page", null, c330210CqG);
        appendParam("carrier_type", null, c330210CqG);
        appendParam("group_id", null, c330210CqG);
        appendParam("author_id", null, c330210CqG);
        appendParam("page_name", null, c330210CqG);
        appendParam("source_method", null, c330210CqG);
        appendParam("previous_page", null, c330210CqG);
        appendParam("enter_method", null, c330210CqG);
        appendParam("product_id", this.a, c330210CqG);
        appendParam("follow_status", followStatus(null, null), c330210CqG);
        Integer num = this.b;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        appendParam("item_order", string, c330210CqG);
        appendParam("search_id", this.c, c330210CqG);
        appendParam("entrance_info", null, c330210CqG);
        appendParam("carrier_source", null, c330210CqG);
        appendParam("page_type", this.d, c330210CqG);
        String str = this.e;
        if (str != null) {
            appendParam("module_label", str, c330210CqG);
        }
    }
}
