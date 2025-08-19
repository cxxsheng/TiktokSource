package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DFR, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFR extends BaseMetricsEvent {
    public Integer a;
    public Integer b;

    public C0DFR() {
        super("ec_inner_feed_card_not_show");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        Integer num = this.b;
        String string2 = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("card_type", string, c330210CqG);
        Integer num2 = this.a;
        if (num2 != null) {
            string2 = num2.toString();
        }
        appendParam("card_position", string2, c330210CqG);
    }
}
