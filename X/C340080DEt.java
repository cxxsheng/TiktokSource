package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340080DEt extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public Integer d;

    public C340080DEt() {
        super("product_slide_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("product_id", str, c330210CqG);
        appendParam("module_label", this.b, c330210CqG);
        appendParam("slide_type", this.c, c330210CqG);
        Integer num = this.d;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        appendParam("is_first_slide", string, c330210CqG);
    }
}
