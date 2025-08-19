package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPN, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DPN extends C0DBG {
    public static final /* synthetic */ int e = 0;
    public String d;

    @Override // X.C0DBG, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        super.buildParams();
        String str = this.d;
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("toast_content", str, C330200CqF.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DPN(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
