package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFE, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFE extends BaseMetricsEvent {
    public String a;
    public String b;
    public Integer c;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("inflow_recommend_type", str, c330210CqG);
        appendParam("previous_page", null, c330210CqG);
        appendParam("inflow_product_card_mode", this.b);
        Integer num = this.c;
        if (num == null || (string = num.toString()) == null) {
            string = "0";
        }
        appendParam("is_inflow_auto_expand", string);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DFE(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
