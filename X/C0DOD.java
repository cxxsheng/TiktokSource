package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DOD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DOD extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("key_id", str, c330210CqG);
        appendParam("key_rank", this.b, c330210CqG);
        appendParam("request_id", this.c, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DOD(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
