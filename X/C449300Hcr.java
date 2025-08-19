package X;

/* renamed from: X.0Hcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449300Hcr {
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d6 A[PHI: r2
      0x00d6: PHI (r2v2 com.bytedance.alliance.hipc.IpcProxyImpl) = (r2v1 com.bytedance.alliance.hipc.IpcProxyImpl), (r2v4 com.bytedance.alliance.hipc.IpcProxyImpl) binds: [B:12:0x0039, B:43:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.os.IInterface r14, java.lang.Class<? extends android.os.IInterface> r15, java.lang.String r16, java.lang.String r17) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            X.0Hcv r10 = X.C449360Hcx.LIZ
            r10.getClass()
            java.lang.String r7 = "c.b.all.hipc.HipcImpl"
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/IllegalAccessException"
            r4 = 0
            if (r14 == 0) goto Le7
            boolean r0 = r16.isEmpty()
            if (r0 != 0) goto Le7
            r1 = r17
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Le7
            r13 = 0
            java.lang.Class r0 = X.C02ZK.LJFF(r16)     // Catch: java.lang.IllegalAccessException -> Lde
            java.lang.reflect.Field r0 = X.C02ZK.LIZLLL(r0, r1)     // Catch: java.lang.IllegalAccessException -> Lde
            java.lang.Object r0 = r0.get(r13)     // Catch: java.lang.IllegalAccessException -> Lde
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.IllegalAccessException -> Lde
            int r9 = r0.intValue()     // Catch: java.lang.IllegalAccessException -> Lde
            if (r9 == 0) goto Le7
            java.util.concurrent.ConcurrentHashMap<android.os.IInterface, com.bytedance.alliance.hipc.IpcProxyImpl> r0 = r10.LIZ
            java.lang.Object r2 = r0.get(r14)
            com.bytedance.alliance.hipc.IpcProxyImpl r2 = (com.bytedance.alliance.hipc.IpcProxyImpl) r2
            if (r2 != 0) goto Ld6
            java.lang.String r8 = "updateRemoteProxy"
            java.lang.String r2 = "remote is "
            java.lang.String r0 = "mRemote"
            java.lang.reflect.Field r11 = X.C02ZK.LIZLLL(r15, r0)     // Catch: java.lang.IllegalAccessException -> L7b
            if (r11 == 0) goto Le7
            X.0HWX r0 = X.C443700HLh.LIZ     // Catch: java.lang.IllegalAccessException -> L80
            com.bytedance.alliance.services.interfaze.IInstrumentationService r0 = r0.LJIIIIZZ()     // Catch: java.lang.IllegalAccessException -> L80
            X.0Hcs r0 = (X.C449310Hcs) r0     // Catch: java.lang.IllegalAccessException -> L80
            android.os.IInterface r3 = r0.getActualActivityManagerWhenHandlerBeDynamicProxy(r14, r13)     // Catch: java.lang.IllegalAccessException -> L80
            java.lang.String r1 = "HipcImpl"
            if (r3 == 0) goto L60
            java.lang.Object r12 = r11.get(r3)     // Catch: java.lang.IllegalAccessException -> L79
            android.os.IBinder r12 = (android.os.IBinder) r12     // Catch: java.lang.IllegalAccessException -> L79
            goto L67
        L60:
            java.lang.String r0 = "proxy is null"
            X.C0HTH.LIZIZ(r1, r0)     // Catch: java.lang.IllegalAccessException -> L79
            r12 = r13
        L67:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.IllegalAccessException -> L77
            r0.<init>(r2)     // Catch: java.lang.IllegalAccessException -> L77
            r0.append(r12)     // Catch: java.lang.IllegalAccessException -> L77
            java.lang.String r0 = r0.toString()     // Catch: java.lang.IllegalAccessException -> L77
            X.C0HTH.LIZ(r1, r0)     // Catch: java.lang.IllegalAccessException -> L77
            goto L89
        L77:
            r0 = move-exception
            goto L83
        L79:
            r0 = move-exception
            goto L82
        L7b:
            r0 = move-exception
            r3 = r14
            r11 = r13
            r12 = r13
            goto L83
        L80:
            r0 = move-exception
            r3 = r14
        L82:
            r12 = r13
        L83:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r8, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L89:
            if (r12 == 0) goto Le7
            com.bytedance.alliance.hipc.IpcProxyImpl r2 = new com.bytedance.alliance.hipc.IpcProxyImpl
            r2.<init>(r12)
            java.lang.Class r1 = r12.getClass()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            X.C02OI.LIZ(r1, r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            int r0 = r1.size()
            if (r0 <= 0) goto Lc0
            int r0 = r1.size()
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.Object[] r1 = r1.toArray(r0)
            java.lang.Class[] r1 = (java.lang.Class[]) r1
        Lb3:
            java.lang.Class r0 = r12.getClass()
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(r0, r1, r2)
            goto Lc3
        Lc0:
            java.lang.Class[] r1 = new java.lang.Class[r4]
            goto Lb3
        Lc3:
            r11.set(r3, r0)     // Catch: java.lang.IllegalAccessException -> Lc7
            goto Lcf
        Lc7:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r8, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r4
        Lcf:
            java.util.concurrent.ConcurrentHashMap<android.os.IInterface, com.bytedance.alliance.hipc.IpcProxyImpl> r0 = r10.LIZ
            r0.put(r14, r2)
            if (r2 == 0) goto Le7
        Ld6:
            boolean r0 = r2.newProxy(r9)
            if (r0 == 0) goto Le7
            r4 = 1
            return r4
        Lde:
            r1 = move-exception
            java.lang.String r0 = "getCode"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r0, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        Le7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C449300Hcr.LIZ(android.os.IInterface, java.lang.Class, java.lang.String, java.lang.String):boolean");
    }
}
