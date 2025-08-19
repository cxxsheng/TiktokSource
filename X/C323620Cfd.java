package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cfd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323620Cfd extends BaseMetricsEvent {
    public final int a;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.a);
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("channel_position", strValueOf, C330200CqF.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323620Cfd(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
        this.a = 0;
    }
}
