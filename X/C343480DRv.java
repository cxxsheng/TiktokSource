package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343480DRv extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    public C343480DRv() {
        super("ec_anchor_preload_hit");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("group_id", str, c330210CqG);
        appendParam("product_id", null, c330210CqG);
        appendParam("promotion_id", this.b, c330210CqG);
        appendParam("preload_strategy", this.c, c330210CqG);
        appendParam("source_page", this.c, c330210CqG);
        appendParam("is_preload_back", this.d, c330210CqG);
        appendParam("can_use_preload", this.e, c330210CqG);
        appendParam("request_id", this.f, c330210CqG);
    }
}
