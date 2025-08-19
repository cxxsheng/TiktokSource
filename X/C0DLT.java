package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DLT, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DLT extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        appendParam("page_name", this.a, c330210CqG);
        appendParam("coupon_id", this.b, c330210CqG);
        appendParam("coupon_type", this.c, c330210CqG);
        appendParam("coupon_info", this.d, c330210CqG);
        appendParam("ecom_entrance_form", this.e, c330210CqG);
        appendParam("source_page", this.f, c330210CqG);
        appendParam("group_id", this.g, c330210CqG);
        appendParam("product_id", this.h, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DLT(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
