package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340870DHu extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public Integer g;
    public String h;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("author_id", str, c330210CqG);
        appendParam("group_id", this.e, c330210CqG);
        appendParam("product_id", this.b, c330210CqG);
        appendParam("promotion_id", this.c, c330210CqG);
        appendParam("enter_from", this.d, c330210CqG);
        appendParam("log_id", this.f, c330210CqG);
        Integer num = this.g;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        appendParam("status_code", string, c330210CqG);
        appendParam("status_msg", this.h, c330210CqG);
        appendParam("log_id", this.f, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C340870DHu(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
