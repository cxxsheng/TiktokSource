package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.03Pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C880403Pj extends AbstractC880303Pi {
    public static final C880403Pj c = new C880403Pj();
    public static final Map<String, String> d = new LinkedHashMap();

    @Override // X.AbstractC8318036r
    public final String LJIIIZ() {
        return "livesdk_live_client_applog_monitor_log";
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000f A[Catch: Exception -> 0x0029, PHI: r3
      0x000f: PHI (r3v3 java.lang.Object) = (r3v0 java.lang.Object), (r3v4 java.lang.Object) binds: [B:5:0x000a, B:7:0x000d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0029, blocks: (B:4:0x0004, B:8:0x000f, B:11:0x0018), top: B:16:0x0004 }] */
    @Override // X.AbstractC8318036r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(long r6, org.json.JSONObject r8) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r1 = "-1"
            if (r8 == 0) goto Lc
            java.lang.String r0 = "download_speed"
            java.lang.Object r3 = r8.get(r0)     // Catch: java.lang.Exception -> L29
            if (r3 != 0) goto Lf
        Lc:
            r3 = r1
            if (r8 == 0) goto L18
        Lf:
            java.lang.String r0 = "identifier"
            java.lang.Object r0 = r8.get(r0)     // Catch: java.lang.Exception -> L29
            if (r0 == 0) goto L18
            r1 = r0
        L18:
            java.util.Map<java.lang.String, java.lang.String> r2 = X.C880403Pj.d     // Catch: java.lang.Exception -> L29
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L29
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L29
            java.lang.Object r0 = r2.put(r1, r0)     // Catch: java.lang.Exception -> L29
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L29
            return
        L29:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.l.uti.ai.LiveDownloadSpeedLogProvider"
            java.lang.String r2 = "seva"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C880403Pj.LJIIJ(long, org.json.JSONObject):void");
    }
}
