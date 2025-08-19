package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342120DMp extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("key_id", str, c330210CqG);
        appendParam("key_rank", this.b, c330210CqG);
        appendParam("product_rank", this.c, c330210CqG);
        appendParam("product_id", this.d, c330210CqG);
        appendParam("source_method", this.e, c330210CqG);
        appendParam("ecom_group_type", this.f, c330210CqG);
        appendParam("recommend_info", this.g, c330210CqG);
        appendParam("request_id", this.h, c330210CqG);
        appendParam("similar_type", this.i, c330210CqG);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C342120DMp(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
