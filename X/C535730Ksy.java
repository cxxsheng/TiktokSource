package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ksy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535730Ksy extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "openNotificationSettingInSystem";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C535730Ksy(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r11, android.content.Intent r12) {
        /*
            android.content.pm.PackageManager r8 = r11.getPackageManager()
            r4 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r2 = 0
            r1 = 1
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L5c
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r2] = r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r9[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L5c
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r11.<init>(r2, r0)
            r0 = -1258687134(0xffffffffb4f9f562, float:-4.6558404E-7)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r6 = "android/content/pm/PackageManager"
            java.lang.String r7 = "queryIntentActivities"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L4f:
            java.lang.String r1 = "queryIntentActivities(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = r0.size()
            if (r0 <= 0) goto L5b
            r2 = 1
        L5b:
            return r2
        L5c:
            java.util.List r0 = r8.queryIntentActivities(r12, r3)
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C535730Ksy.LIZIZ(android.content.Context, android.content.Intent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r9, X.InterfaceC537170KvI r10) {
        /*
            r8 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            android.content.Context r6 = r8.getContext()
            if (r6 != 0) goto L17
            r1 = -1
            java.lang.String r0 = "context is null"
            r10.onFailed(r1, r0)
            return
        L17:
            java.lang.String r5 = "c.s.a.u.aw.bul.br.com.ope36"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            r7 = 268435456(0x10000000, float:2.5243549E-29)
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L42
            r0 = 26
            if (r1 < r0) goto L48
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = "android.settings.APP_NOTIFICATION_SETTINGS"
            r2.<init>(r0)     // Catch: java.lang.Exception -> L42
            java.lang.String r1 = "android.provider.extra.APP_PACKAGE"
            java.lang.String r0 = r6.getPackageName()     // Catch: java.lang.Exception -> L42
            r2.putExtra(r1, r0)     // Catch: java.lang.Exception -> L42
            r2.addFlags(r7)     // Catch: java.lang.Exception -> L42
            boolean r0 = LIZIZ(r6, r2)     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L48
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r6, r2)     // Catch: java.lang.Exception -> L42
            goto L8a
        L42:
            r1 = move-exception
            java.lang.String r0 = "tropappnot2insys"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L48:
            java.lang.String r1 = "package:"
            java.lang.String r0 = r6.getPackageName()     // Catch: java.lang.Exception -> L6a
            java.lang.String r0 = O.O.C(r1, r0)     // Catch: java.lang.Exception -> L6a
            android.net.Uri r2 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L6a
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Exception -> L6a
            java.lang.String r0 = "android.settings.APPLICATION_DETAILS_SETTINGS"
            r1.<init>(r0, r2)     // Catch: java.lang.Exception -> L6a
            r1.addFlags(r7)     // Catch: java.lang.Exception -> L6a
            boolean r0 = LIZIZ(r6, r1)     // Catch: java.lang.Exception -> L6a
            if (r0 == 0) goto L70
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r6, r1)     // Catch: java.lang.Exception -> L6a
            goto L8a
        L6a:
            r1 = move-exception
            java.lang.String r0 = "tropappi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L70:
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "android.settings.APPLICATION_SETTINGS"
            r1.<init>(r0)     // Catch: java.lang.Exception -> L84
            r1.addFlags(r7)     // Catch: java.lang.Exception -> L84
            boolean r0 = LIZIZ(r6, r1)     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L8a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r6, r1)     // Catch: java.lang.Exception -> L84
            goto L8a
        L84:
            r1 = move-exception
            java.lang.String r0 = "tropset"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L8a:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r10.onSuccess(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C535730Ksy.handle(org.json.JSONObject, X.0KvI):void");
    }
}
