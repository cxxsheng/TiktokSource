package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340800DHn extends BaseMetricsEvent {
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
        appendParam("request_id", str, c330210CqG);
        appendParam("page_name", this.b, c330210CqG);
        appendParam("product_id", this.c, c330210CqG);
        appendParam("group_id", this.d, c330210CqG);
        appendParam("module_label", this.e, c330210CqG);
        appendParam("carrier_source", this.f, c330210CqG);
        appendParam("ecom_group_type", this.g, c330210CqG);
        appendParam("inflow_product_card_mode", this.h);
        appendParam("cost_price", this.i, c330210CqG);
        appendParam("real_price", this.j, c330210CqG);
        appendParam("min_sku_price", this.k, c330210CqG);
        appendParam("max_sku_price", this.l, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C340800DHn(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
