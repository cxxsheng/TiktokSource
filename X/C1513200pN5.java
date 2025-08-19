package X;

/* renamed from: X.0pN5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513200pN5 extends AbstractC1513210pN6 {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    public final <T> T provideContext(Class<T> cls) {
        return (T) C1513410pNQ.LIZLLL(getContextProviderFactory(), cls);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006a A[Catch: Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:3:0x0002, B:5:0x0006, B:7:0x000a, B:9:0x000e, B:11:0x0018, B:13:0x0026, B:16:0x002e, B:22:0x0041, B:24:0x0053, B:31:0x0071, B:26:0x0059, B:28:0x0063, B:30:0x006a, B:21:0x0039), top: B:39:0x0002 }] */
    @Override // X.AbstractC1513210pN6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1513230pN8 r6, X.C1513220pN7 r7, com.bytedance.ies.xbridge.XBridgePlatformType r8) {
        /*
            r5 = this;
            java.lang.String r4 = r6.LIZ
            com.bytedance.ies.xbridge.XBridgePlatformType r0 = com.bytedance.ies.xbridge.XBridgePlatformType.WEB     // Catch: java.lang.Exception -> L7c
            if (r8 == r0) goto L2c
            com.bytedance.ies.xbridge.XBridgePlatformType r0 = com.bytedance.ies.xbridge.XBridgePlatformType.LYNX     // Catch: java.lang.Exception -> L7c
            if (r8 == r0) goto L2c
            com.bytedance.ies.xbridge.XBridgePlatformType r0 = com.bytedance.ies.xbridge.XBridgePlatformType.ALL     // Catch: java.lang.Exception -> L7c
            if (r8 == r0) goto L2c
            com.bytedance.ies.xbridge.model.context.XContextProviderFactory r0 = r5.getContextProviderFactory()     // Catch: java.lang.Exception -> L7c
            android.app.Activity r0 = X.C1513410pNQ.LIZIZ(r0, r4)     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L26
            r0.finish()     // Catch: java.lang.Exception -> L7c
            X.0pN9 r1 = new X.0pN9     // Catch: java.lang.Exception -> L7c
            r1.<init>()     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = ""
            r7.LIZIZ(r1, r0)     // Catch: java.lang.Exception -> L7c
            return
        L26:
            java.lang.String r0 = "the target activity doesn't exist"
            r7.LIZ(r0)     // Catch: java.lang.Exception -> L7c
            return
        L2c:
            if (r4 == 0) goto L39
            int r0 = r4.length()     // Catch: java.lang.Exception -> L7c
            r3 = 1
            if (r0 <= 0) goto L39
            r0 = 1
            if (r0 == 0) goto L39
            goto L41
        L39:
            com.bytedance.ies.xbridge.model.context.XContextProviderFactory r0 = r5.getContextProviderFactory()     // Catch: java.lang.Exception -> L7c
            X.C1513410pNQ.LIZ(r0, r8)     // Catch: java.lang.Exception -> L7c
            goto L71
        L41:
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion     // Catch: java.lang.Exception -> L7c
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r2 = r0.instance()     // Catch: java.lang.Exception -> L7c
            java.lang.String r1 = "Rifle"
            java.lang.Class<com.bytedance.ies.bullet.service.base.IPopUpService> r0 = com.bytedance.ies.bullet.service.base.IPopUpService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r0 = r2.get(r1, r0)     // Catch: java.lang.Exception -> L7c
            com.bytedance.ies.bullet.service.base.IPopUpService r0 = (com.bytedance.ies.bullet.service.base.IPopUpService) r0     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L59
            boolean r0 = r0.dismiss(r4)     // Catch: java.lang.Exception -> L7c
            if (r0 == r3) goto L71
        L59:
            com.bytedance.ies.xbridge.model.context.XContextProviderFactory r0 = r5.getContextProviderFactory()     // Catch: java.lang.Exception -> L7c
            android.app.Activity r0 = X.C1513410pNQ.LIZIZ(r0, r4)     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L6a
            r0.finish()     // Catch: java.lang.Exception -> L7c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L7c
            if (r0 != 0) goto L71
        L6a:
            com.bytedance.ies.xbridge.model.context.XContextProviderFactory r0 = r5.getContextProviderFactory()     // Catch: java.lang.Exception -> L7c
            X.C1513410pNQ.LIZ(r0, r8)     // Catch: java.lang.Exception -> L7c
        L71:
            X.0pN9 r1 = new X.0pN9     // Catch: java.lang.Exception -> L7c
            r1.<init>()     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = ""
            r7.LIZIZ(r1, r0)     // Catch: java.lang.Exception -> L7c
            return
        L7c:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.a.rif.xb.xcl"
            java.lang.String r2 = "h"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L93
            java.lang.String r0 = ""
        L93:
            r7.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1513200pN5.LIZ(X.0pN8, X.0pN7, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
