package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DAN, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAN extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    public C0DAN() {
        super("show_store_entrance");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("store_type", str, c330210CqG);
        appendParam("shop_id", null, c330210CqG);
        appendParam("entrance_location", this.b, c330210CqG);
        appendParam("author_id", this.c, c330210CqG);
        appendParam("store_source_page", this.d, c330210CqG);
        appendParam("store_source_method", this.e, c330210CqG);
        appendParam("store_group_type", this.f, c330210CqG);
    }
}
