package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15Ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20569615Ud extends BaseMetricsEvent {
    public String a;
    public final String b;
    public String c;
    public String d;

    public C20569615Ud() {
        super("show_comment_module");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("comment_module", str, c330210CqG);
        appendParam("product_id", this.b, c330210CqG);
        appendParam("module_type", this.c, c330210CqG);
        appendParam("num", this.d, c330210CqG);
    }
}
