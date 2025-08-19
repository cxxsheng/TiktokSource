package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340900DHx extends BaseMetricsEvent {
    public Integer a;
    public String b;
    public String c;
    public String d;

    public C340900DHx() {
        super("enter_product_flow_page_fail");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        Integer num = this.a;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("status_code", string, c330210CqG);
        appendParam("status_msg", this.b, c330210CqG);
        appendParam("is_preload", this.d, c330210CqG);
        appendParam("log_id", this.c, c330210CqG);
    }
}
