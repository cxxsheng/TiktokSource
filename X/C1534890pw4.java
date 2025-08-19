package X;

import com.bytedance.ies.bullet.service.base.api.IBulletUIService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;

/* renamed from: X.0pw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534890pw4 extends BaseBulletService implements IBulletUIService {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d8  */
    @Override // com.bytedance.ies.bullet.service.base.api.IBulletUIService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean show(android.content.Context r8, android.net.Uri r9, com.bytedance.ies.bullet.service.base.api.UIShowConfig r10) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r5 = 0
            java.lang.String r0 = "com.bytedance.android.anniex.container.AnnieXHostActivity"
            java.lang.Class r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L1c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L1f
            goto L32
        L1c:
            r4 = move-exception
            r6 = r5
            goto L20
        L1f:
            r4 = move-exception
        L20:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.ann1.con.ui.ann86"
            java.lang.String r0 = "s"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L32:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r0)
            if (r0 == 0) goto Ld8
            if (r6 != 0) goto L3c
            java.lang.Class<com.bytedance.android.anniex.container.ui.AnnieXDefaultActivity> r6 = com.bytedance.android.anniex.container.ui.AnnieXDefaultActivity.class
        L3c:
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            android.content.ComponentName r0 = new android.content.ComponentName
            r0.<init>(r8, r6)
            r3.setComponent(r0)
            r3.setData(r9)
            boolean r4 = r8 instanceof android.app.Activity
            if (r4 != 0) goto L55
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r3.addFlags(r0)
        L55:
            java.lang.Integer r0 = r10.getFlags()
            if (r0 == 0) goto L62
            int r0 = r0.intValue()
            r3.addFlags(r0)
        L62:
            android.os.Bundle r2 = r10.getBundle()
            java.lang.String r1 = "bundle_annie_x_bid"
            java.lang.String r0 = r7.getBid()
            r2.putString(r1, r0)
            android.os.Bundle r0 = r10.getBundle()
            r3.putExtras(r0)
            r5 = 1
            if (r4 == 0) goto Lc7
            java.lang.Integer r0 = r10.getRequestCode()
            if (r0 == 0) goto Lc7
            int r2 = r0.intValue()
            android.os.Bundle r1 = r10.getAnimationBundle()
            if (r1 == 0) goto L93
            r0 = r8
            android.app.Activity r0 = (android.app.Activity) r0
            r0.startActivityForResult(r3, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L98
        L93:
            android.app.Activity r8 = (android.app.Activity) r8
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(r8, r3, r2)
        L98:
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r4 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r1 = "url"
            java.lang.String r0 = r9.toString()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r0)
            com.bytedance.ies.bullet.base.utils.logger.LoggerContext r2 = new com.bytedance.ies.bullet.base.utils.logger.LoggerContext
            r2.<init>()
            java.lang.String r1 = "session_id"
            java.lang.String r0 = r10.getSessionId()
            r2.pushStage(r1, r0)
            java.lang.String r1 = "callId"
            java.lang.String r0 = r10.getCallId()
            r2.pushStage(r1, r0)
            java.lang.String r1 = "XRouter"
            java.lang.String r0 = "create page container successfully"
            r4.i(r1, r0, r3, r2)
            return r5
        Lc7:
            android.os.Bundle r0 = r10.getAnimationBundle()
            if (r0 == 0) goto Ld4
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r8, r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L98
        Ld4:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r8, r3)
            goto L98
        Ld8:
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r2 = "XRouter"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "get custom page container failed,use default container,url:"
            r1.<init>(r0)
            r1.append(r9)
            java.lang.String r0 = r1.toString()
            r3.i(r2, r0, r5, r5)
            java.lang.Class<com.bytedance.android.anniex.container.ui.AnnieXDefaultActivity> r6 = com.bytedance.android.anniex.container.ui.AnnieXDefaultActivity.class
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1534890pw4.show(android.content.Context, android.net.Uri, com.bytedance.ies.bullet.service.base.api.UIShowConfig):boolean");
    }
}
