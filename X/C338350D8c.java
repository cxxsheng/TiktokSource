package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0D8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338350D8c extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    public C338350D8c() {
        super("ec_anchor_preload_start");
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
    }
}
