package X;

/* renamed from: X.0Htx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459900Htx {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            android.app.Application r4 = X.C440190H7u.LIZ
            if (r4 != 0) goto L5
            return
        L5:
            java.lang.String r5 = r4.getPackageName()
            r3 = 0
            r6 = 0
            if (r5 == 0) goto Lc4
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            com.bytedance.ies.ugc.aha.util.component.ActivityUtil r0 = r0.activity()
            r0.getClass()
            android.app.Application r0 = X.C440190H7u.LIZ
            java.lang.String r2 = "android.intent.category.LAUNCHER"
            java.lang.String r1 = "android.intent.action.MAIN"
            if (r0 == 0) goto Lc1
            android.content.Intent r7 = new android.content.Intent
            r7.<init>(r1, r6)
            r7.addCategory(r2)
            r7.setPackage(r5)
            android.content.pm.PackageManager r12 = r0.getPackageManager()
            java.lang.String r0 = "getPackageManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)
            r8 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r8, r12)
            if (r0 != 0) goto Lbc
            r0 = 2
            java.lang.Object[] r13 = new java.lang.Object[r0]
            r13[r3] = r7
            r6 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r13[r6] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r8, r12, r13)
            if (r0 != 0) goto Lbc
            com.bytedance.helios.statichook.api.HeliosApiHook r8 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r8.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r15 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r15.<init>(r3, r0)
            r0 = -347129095(0xffffffffeb4f3af9, float:-2.5052614E26)
            r15.setHashTokenValue(r0)
            r15.psm = r3
            r9 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r10 = "android/content/pm/PackageManager"
            java.lang.String r11 = "queryIntentActivities"
            java.lang.String r14 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r6 = r8.preInvoke(r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = r6.isIntercept()
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r6.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L7b:
            java.lang.String r6 = "queryIntentActivities(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            int r6 = r0.size()
            if (r6 == 0) goto Lc1
            java.lang.Object r0 = r0.get(r3)
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0
            android.content.pm.ActivityInfo r0 = r0.activityInfo
            java.lang.String r0 = r0.name
        L91:
            android.content.Intent r6 = new android.content.Intent
            r6.<init>(r1)
            r6.addCategory(r2)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r6.setClassName(r5, r0)
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            android.content.Intent r1 = r6.addFlags(r0)
            if (r1 == 0) goto Lc4
            r0 = 335577088(0x14008000, float:6.487592E-27)
            r1.addFlags(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r4, r1)
            int r0 = android.os.Process.myPid()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(r3)
            return
        Lbc:
            java.util.List r0 = r12.queryIntentActivities(r7, r3)
            goto L7b
        Lc1:
            java.lang.String r0 = ""
            goto L91
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459900Htx.LIZ():void");
    }
}
