package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15Td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20567015Td extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public Integer e;
    public Integer f;
    public Integer g;
    public boolean h;

    public C20567015Td() {
        super("enter_product_comment_list");
        this.h = true;
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        String string2;
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_entrance", str, c330210CqG);
        appendParam("comment_module", this.b, c330210CqG);
        appendParam("product_id", this.c, c330210CqG);
        appendParam("business_type", this.d, c330210CqG);
        appendParam("with_sku", String.valueOf(this.e), c330210CqG);
        if (this.h) {
            Integer num = this.f;
            String str2 = "";
            if (num == null || (string = num.toString()) == null) {
                string = "";
            }
            appendParam("tab_num", string);
            Integer num2 = this.g;
            if (num2 != null && (string2 = num2.toString()) != null) {
                str2 = string2;
            }
            appendParam("show_tab_num", str2);
        }
    }
}
