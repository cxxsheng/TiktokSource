package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DF8, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DF8 extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public Integer d;
    public String e;
    public String f;

    public C0DF8() {
        super("enter_product_flow_page");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("log_id", str, c330210CqG);
        appendParam("inflow_recommend_type", this.b, c330210CqG);
        String string = null;
        appendParam("previous_page", null, c330210CqG);
        appendParam("inflow_product_card_mode", this.c);
        Integer num = this.d;
        if (num != null) {
            string = num.toString();
        }
        appendParam("is_similar_product_na", string, c330210CqG);
        appendParam("video_product_is_unsale", this.e);
        if (C337620D5h.LIZJ(this.f)) {
            appendParam("cid", this.f);
        }
    }
}
