package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339240DBn extends C0DBG {
    public String d;
    public String e;

    @Override // X.C0DBG, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        super.buildParams();
        String str = this.d;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("product_id", str, c330210CqG);
        appendParam("origin_product_id", this.e, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C339240DBn(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
