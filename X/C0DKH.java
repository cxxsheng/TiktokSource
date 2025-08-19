package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DKH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DKH extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public C0DKH() {
        super("click_ecom_dislike");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("key_id", str, c330210CqG);
        appendParam("key_rank", this.b, c330210CqG);
        appendParam("product_id", this.c, c330210CqG);
        appendParam("confirm_content", this.d, c330210CqG);
        appendParam("recommend_info", this.e, c330210CqG);
        appendParam("request_id", this.f, c330210CqG);
        appendParam("similar_type", this.g, c330210CqG);
    }
}
