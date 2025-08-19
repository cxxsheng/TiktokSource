package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340920DHz extends BaseMetricsEvent {
    public boolean a;
    public String b;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        if (this.a) {
            InterfaceC330220CqH.LIZ.getClass();
            appendParam("module_label", "guess_you_like_product", C330200CqF.LIZIZ);
        }
        appendParam("show_position", String.valueOf(this.b));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C340920DHz(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
