package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338940DAj extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("duration", str, c330210CqG);
        appendParam("author_id", this.b, c330210CqG);
        appendParam("source_method", null, c330210CqG);
        appendParam("carrier_source", null, c330210CqG);
        appendParam("source_page", null, c330210CqG);
        appendParam("enter_method", null, c330210CqG);
        appendParam("product_id", this.c, c330210CqG);
        appendParam("follow_status", followStatus(null, this.b), c330210CqG);
        appendParam("entrance_info", null, c330210CqG);
        appendParam("page_name", null, c330210CqG);
        appendParam("group_id", null, c330210CqG);
        appendParam("commodity_id", null, c330210CqG);
        appendParam("commodity_type", null, c330210CqG);
        appendParam("search_id", this.e, c330210CqG);
        appendParam("entrance_info", null, c330210CqG);
        appendParam("entrance_location", this.d, c330210CqG);
        appendParam("which_account", null, c330210CqG);
        appendParam("brand_verified", this.f, c330210CqG);
        appendParam("shop_id", this.g, c330210CqG);
        appendParam("store_type", this.h, c330210CqG);
        appendParam("shop_label_name", null, c330210CqG);
        appendParam("inflow_product_card_mode", this.i);
        appendParam("display_rank", this.l);
        appendParam("click_area", this.k);
        appendParam("store_source_page", this.j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C338940DAj(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
