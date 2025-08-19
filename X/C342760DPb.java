package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342760DPb extends C0DBG {
    public String d;
    public String e;
    public String f;

    @Override // X.C0DBG, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        super.buildParams();
        String str = this.d;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("product_id", str, c330210CqG);
        appendParam("origin_product_id", this.e, c330210CqG);
        appendParam("carrier_type", "full_screen_card", c330210CqG);
        appendParam("combination_status", this.f, c330210CqG);
        appendParam("btm_id", null, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C342760DPb(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
