package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DBS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DBS extends C0DBG {
    public String d;
    public String e;

    @Override // X.C0DBG, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        super.buildParams();
        String str = this.d;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("product_id", str, c330210CqG);
        appendParam("matching_product_id", this.e, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DBS(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
