package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15XU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15XU extends BaseMetricsEvent {
    public String a;
    public Integer b;
    public String c;
    public String d;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("product_id", str, c330210CqG);
        Integer num = this.b;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        appendParam("image_size", string, c330210CqG);
        appendParam("image_url", this.d, c330210CqG);
        appendParam("error_msg", this.c, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15XU(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
