package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338330D8a extends BaseMetricsEvent {
    public String a;
    public String b;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("base_verified_category", null, c330210CqG);
        appendParam("brand_verified", this.a, c330210CqG);
        appendParam("page_type", this.b, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C338330D8a(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
