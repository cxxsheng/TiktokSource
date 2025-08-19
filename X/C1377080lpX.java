package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0lpX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377080lpX {
    public static final Map<Class<? extends AbstractC1377070lpW>, AbstractC1377070lpW> LIZ = new LinkedHashMap();

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a A[PHI: r2
      0x002a: PHI (r2v6 X.0lpW) = (r2v1 X.0lpW), (r2v4 X.0lpW) binds: [B:3:0x000c, B:8:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.AbstractC1377070lpW LIZ(android.content.Context r6, java.lang.Class r7, android.os.Bundle r8, com.bytedance.android.btm.api.model.BtmItem r9) {
        /*
            java.util.Map<java.lang.Class<? extends X.0lpW>, X.0lpW> r1 = X.C1377080lpX.LIZ
            r0 = r1
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r2 = r0.get(r7)
            X.0lpW r2 = (X.AbstractC1377070lpW) r2
            r5 = 0
            if (r2 != 0) goto L2a
            java.lang.Object r2 = r7.newInstance()     // Catch: java.lang.Exception -> L18
            X.0lpW r2 = (X.AbstractC1377070lpW) r2     // Catch: java.lang.Exception -> L18
            r1.put(r7, r2)     // Catch: java.lang.Exception -> L18
            goto L28
        L18:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.en.com124.sai1"
            java.lang.String r2 = "cins1wpar2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return r5
        L28:
            if (r2 == 0) goto L46
        L2a:
            r2.LIZ = r6
            r2.LIZIZ = r8
            r2.LIZJ = r9
            android.os.Bundle r1 = r2.LIZIZ
            if (r1 == 0) goto L47
            java.lang.String r0 = "link_data"
            java.io.Serializable r1 = r1.getSerializable(r0)
        L3a:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.commercialize.model.LinkData
            if (r0 == 0) goto L41
            r5 = r1
            com.ss.android.ugc.aweme.commercialize.model.LinkData r5 = (com.ss.android.ugc.aweme.commercialize.model.LinkData) r5
        L41:
            r2.LIZLLL = r5
            r2.LIZIZ()
        L46:
            return r2
        L47:
            r1 = r5
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1377080lpX.LIZ(android.content.Context, java.lang.Class, android.os.Bundle, com.bytedance.android.btm.api.model.BtmItem):X.0lpW");
    }
}
