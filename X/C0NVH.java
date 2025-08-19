package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0NVH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVH extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public Integer d;
    public String e;
    public String f;
    public String g;

    public C0NVH() {
        super("enter_search");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("source_page", str, c330210CqG);
        appendParam("entrance_location", this.b, c330210CqG);
        appendParam("temp_id", this.c, c330210CqG);
        appendParam("is_enter_preview", String.valueOf(this.d), c330210CqG);
        appendParam("store_type", this.e, c330210CqG);
        appendParam("page_name", this.f, c330210CqG);
        appendParam("author_id", this.g, c330210CqG);
    }
}
