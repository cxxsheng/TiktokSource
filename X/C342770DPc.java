package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342770DPc extends C0DBG {
    public static final /* synthetic */ int f = 0;
    public String d;
    public String e;

    @Override // X.C0DBG, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        super.buildParams();
        String str = this.d;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("is_click", str, C330200CqF.LIZIZ);
        appendParam("origin_product_id", this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C342770DPc(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
