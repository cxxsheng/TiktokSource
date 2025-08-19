package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0ki4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334010ki4 extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    public C1334010ki4() {
        super("ec_show_aweme_return");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("commodity_id", str, c330210CqG);
        appendParam("commodity_type", this.b, c330210CqG);
        appendParam("group_id", this.c, c330210CqG);
        appendParam("author_id", this.d, c330210CqG);
        appendParam("previous_page", this.e, c330210CqG);
    }
}
