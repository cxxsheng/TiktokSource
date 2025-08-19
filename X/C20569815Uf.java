package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.15Uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20569815Uf extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    public C20569815Uf() {
        super("click_comment_module");
        this.a = "";
        this.b = "";
        this.c = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("module_type", str, c330210CqG);
        appendParam("num", this.b, c330210CqG);
        appendParam("comment_module", this.c, c330210CqG);
    }
}
