package X;

/* renamed from: X.0pN4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513190pN4 extends AbstractC1513210pN6 {
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068 A[Catch: Exception -> 0x0084, TryCatch #0 {Exception -> 0x0084, blocks: (B:4:0x0013, B:6:0x001a, B:8:0x002c, B:10:0x0032, B:28:0x0079, B:11:0x0035, B:13:0x0043, B:15:0x0049, B:17:0x004f, B:19:0x0055, B:21:0x005b, B:23:0x0061, B:25:0x0068, B:27:0x0072), top: B:36:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072 A[Catch: Exception -> 0x0084, TryCatch #0 {Exception -> 0x0084, blocks: (B:4:0x0013, B:6:0x001a, B:8:0x002c, B:10:0x0032, B:28:0x0079, B:11:0x0035, B:13:0x0043, B:15:0x0049, B:17:0x004f, B:19:0x0055, B:21:0x005b, B:23:0x0061, B:25:0x0068, B:27:0x0072), top: B:36:0x0013 }] */
    @Override // X.AbstractC1513210pN6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1513230pN8 r6, X.C1513220pN7 r7, com.bytedance.ies.xbridge.XBridgePlatformType r8) {
        /*
            r5 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r4 = r6.LIZ
            if (r4 == 0) goto L72
            int r0 = r4.length()     // Catch: java.lang.Exception -> L84
            r3 = 1
            if (r0 <= 0) goto L72
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion     // Catch: java.lang.Exception -> L84
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r2 = r0.instance()     // Catch: java.lang.Exception -> L84
            java.lang.String r1 = "sif"
            java.lang.Class<com.bytedance.ies.bullet.service.base.IPopUpService> r0 = com.bytedance.ies.bullet.service.base.IPopUpService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r0 = r2.get(r1, r0)     // Catch: java.lang.Exception -> L84
            com.bytedance.ies.bullet.service.base.IPopUpService r0 = (com.bytedance.ies.bullet.service.base.IPopUpService) r0     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L35
            boolean r0 = r0.dismiss(r4)     // Catch: java.lang.Exception -> L84
            if (r0 != r3) goto L35
        L32:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L84
            goto L70
        L35:
            com.bytedance.ies.xbridge.model.context.XContextProviderFactory r1 = r5.getContextProviderFactory()     // Catch: java.lang.Exception -> L84
            java.lang.Class<com.bytedance.ies.bullet.core.container.IBulletContainer> r0 = com.bytedance.ies.bullet.core.container.IBulletContainer.class
            java.lang.Object r0 = X.C1513110pMw.LIZIZ(r1, r0)     // Catch: java.lang.Exception -> L84
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r0     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L68
            com.bytedance.ies.bullet.core.BulletContext r0 = r0.getBulletContext()     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L68
            com.bytedance.ies.bullet.core.IBulletAbility r0 = r0.getIBulletAbility()     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L68
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = r0.getIBulletContainer(r4)     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L68
            com.bytedance.ies.bullet.core.container.IBulletActivityWrapper r0 = r0.getActivityWrapper()     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L68
            android.app.Activity r0 = r0.getActivity()     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L68
            r0.finish()     // Catch: java.lang.Exception -> L84
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L84
            if (r0 != 0) goto L32
        L68:
            com.bytedance.ies.xbridge.model.context.XContextProviderFactory r0 = r5.getContextProviderFactory()     // Catch: java.lang.Exception -> L84
            X.C1513110pMw.LIZ(r0, r8)     // Catch: java.lang.Exception -> L84
            goto L32
        L70:
            if (r0 != 0) goto L79
        L72:
            com.bytedance.ies.xbridge.model.context.XContextProviderFactory r0 = r5.getContextProviderFactory()     // Catch: java.lang.Exception -> L84
            X.C1513110pMw.LIZ(r0, r8)     // Catch: java.lang.Exception -> L84
        L79:
            X.0pN9 r1 = new X.0pN9     // Catch: java.lang.Exception -> L84
            r1.<init>()     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = ""
            r7.LIZIZ(r1, r0)     // Catch: java.lang.Exception -> L84
            return
        L84:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.ad.bri.br.xb.xcl"
            java.lang.String r2 = "h"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L98
            java.lang.String r0 = ""
        L98:
            r7.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1513190pN4.LIZ(X.0pN8, X.0pN7, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
