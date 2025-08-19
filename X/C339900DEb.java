package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;

/* renamed from: X.0DEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339900DEb extends BaseMetricsEvent {
    public String a;
    public String b;
    public Integer c;
    public String d;

    public C339900DEb() {
        super("scrolling_info");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void buildParams() {
        /*
            r4 = this;
            java.lang.String r1 = r4.a
            X.0CqF r0 = X.InterfaceC330220CqH.LIZ
            r0.getClass()
            X.0CqG r3 = X.C330200CqF.LIZIZ
            java.lang.String r0 = "page_name"
            r4.appendParam(r0, r1, r3)
            java.lang.String r1 = r4.b
            java.lang.String r0 = "product_id"
            r4.appendParam(r0, r1, r3)
            java.lang.Integer r2 = r4.c
            if (r2 == 0) goto L44
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L2f
            java.lang.String r1 = "purchase"
        L22:
            java.lang.String r0 = "info_type"
            r4.appendParam(r0, r1, r3)
            java.lang.String r1 = r4.d
            java.lang.String r0 = "group_id"
            r4.appendParam(r0, r1, r3)
            return
        L2f:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L39
            java.lang.String r1 = "comment"
            goto L22
        L39:
            int r1 = r2.intValue()
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r1 != r0) goto L44
            java.lang.String r1 = "coupon"
            goto L22
        L44:
            java.lang.String r1 = ""
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C339900DEb.buildParams():void");
    }
}
