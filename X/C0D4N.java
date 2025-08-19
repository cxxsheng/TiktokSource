package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0D4N, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D4N extends BaseMetricsEvent {
    public int a;
    public String b;
    public String c;
    public String d;

    public C0D4N() {
        super("ec_goods_detail_load_image");
        this.a = 1;
        this.b = "";
        this.c = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(this.a);
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("result", strValueOf, c330210CqG);
        appendParam("url", this.b, c330210CqG);
        appendParam("com.bytedance.android.ec.adapter.api.message", this.c, c330210CqG);
        appendParam("position", String.valueOf(this.d), c330210CqG);
    }
}
