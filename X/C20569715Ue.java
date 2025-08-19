package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20569715Ue extends BaseMetricsEvent {
    public String a;
    public final String b;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.b;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_entrance", str, c330210CqG);
        appendParam("page_name", this.a, c330210CqG);
        appendParam("comment_module", null, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20569715Ue(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.a = "";
        this.b = "";
    }
}
