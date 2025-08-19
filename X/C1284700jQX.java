package X;

import com.bytedance.apm.data.ITypeData;

/* renamed from: X.0jQX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284700jQX extends AbstractC1284560jQJ<ITypeData> {
    public static volatile C1284700jQX j;
    public InterfaceC1286450jTM i;

    public static C1284700jQX LJI() {
        if (j == null) {
            synchronized (C1284700jQX.class) {
                if (j == null) {
                    j = new C1284700jQX();
                }
            }
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1284560jQJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.apm.data.ITypeData r14) throws org.json.JSONException {
        /*
            r13 = this;
            org.json.JSONObject r9 = r14.packLog()
            r6 = r13
            X.0jPZ r0 = r6.e
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L27
            X.0jPb r0 = (X.C1284120jPb) r0
            boolean r0 = r0.LIZ(r9)
            if (r0 == 0) goto L27
            r1 = 1
        L14:
            r10 = 1
            if (r1 == 0) goto L20
            X.0jPZ r0 = r6.e
            if (r0 == 0) goto L20
            X.0jPb r0 = (X.C1284120jPb) r0
            r0.LIZIZ(r9)
        L20:
            boolean r0 = com.bytedance.apm.ApmContext.isDebugMode()
            if (r0 == 0) goto L84
            goto L30
        L27:
            r1 = 0
            boolean r0 = r14.LIZJ(r9)
            if (r0 != 0) goto L14
            r10 = 0
            goto L20
        L30:
            java.lang.String r3 = com.bytedance.apm.logging.DebugLogger.TAG_FLOW     // Catch: java.lang.Exception -> L75
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L75
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = "logType: "
            r1.append(r0)     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = r14.LIZ()     // Catch: java.lang.Exception -> L75
            r1.append(r0)     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = ", subType: "
            r1.append(r0)     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = r14.LIZLLL()     // Catch: java.lang.Exception -> L75
            r1.append(r0)     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = "data: "
            r1.append(r0)     // Catch: java.lang.Exception -> L75
            r1.append(r9)     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L75
            r2[r5] = r0     // Catch: java.lang.Exception -> L75
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = " ,sample: "
            r1.append(r0)     // Catch: java.lang.Exception -> L75
            r1.append(r10)     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L75
            r2[r4] = r0     // Catch: java.lang.Exception -> L75
            com.bytedance.apm.logging.Logger.iJson(r3, r2)     // Catch: java.lang.Exception -> L75
            goto L84
        L75:
            r4 = move-exception
            java.lang.String r3 = "c.b.apm.dat.pip1.CommonDataPipeline"
            java.lang.String r2 = "handleAfterReady"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L84:
            if (r10 != 0) goto L9a
            boolean r0 = r14.LIZIZ()
            if (r0 != 0) goto L9a
            boolean r0 = com.bytedance.apm.ApmContext.isDebugMode()
            if (r0 == 0) goto L99
            java.lang.String r0 = r14.LIZ()
            X.C1284380jQ1.onReceivedEvent(r0, r9, r5)
        L99:
            return
        L9a:
            java.lang.String r7 = r14.LIZ()
            java.lang.String r8 = r14.LIZLLL()
            r11 = 0
            r12 = r11
            r6.LJFF(r7, r8, r9, r10, r11, r12)
            X.0jTM r1 = r6.i
            if (r1 == 0) goto Lb5
            r14.LIZ()
            java.lang.String r0 = r14.LIZLLL()
            r1.LIZ(r0, r9)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1284700jQX.LIZJ(com.bytedance.apm.data.ITypeData):void");
    }
}
