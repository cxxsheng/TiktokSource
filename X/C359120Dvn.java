package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0Dvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359120Dvn extends BaseMetricsEvent {
    public Long a;
    public Long b;
    public Long c;
    public Long d;
    public String e;
    public String f;
    public String g;

    public C359120Dvn() {
        super("comment_label_jump_guide_pop_click");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        String string2;
        String string3;
        Long l = this.a;
        String string4 = null;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("product_id", string, c330210CqG);
        Long l2 = this.b;
        if (l2 != null) {
            string2 = l2.toString();
        } else {
            string2 = null;
        }
        appendParam("order_id", string2, c330210CqG);
        Long l3 = this.c;
        if (l3 != null) {
            string3 = l3.toString();
        } else {
            string3 = null;
        }
        appendParam("comment_id", string3, c330210CqG);
        Long l4 = this.d;
        if (l4 != null) {
            string4 = l4.toString();
        }
        appendParam("comment_rank", string4, c330210CqG);
        appendParam("comment_module", this.e, c330210CqG);
        appendParam("tag_type", this.f, c330210CqG);
        appendParam("click_area", this.g, c330210CqG);
    }
}
