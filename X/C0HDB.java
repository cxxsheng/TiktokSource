package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;

/* renamed from: X.0HDB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDB {
    public static Intent LIZ(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.PermissionManagerActivity"));
        intent.putExtra("pkg_name", context.getPackageName());
        intent.putExtra("app_name", context.getResources().getString(context.getApplicationInfo().labelRes));
        intent.putExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, C0HDB.class.getName());
        intent.addFlags(268435456);
        return intent;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        if (r8 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r9) {
        /*
            java.lang.String r5 = "c.s.a.u.aw.i.sd.ut.fac4"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            if (r9 != 0) goto L9
            return
        L9:
            r6 = 268435456(0x10000000, float:2.5243549E-29)
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch: java.lang.Exception -> L8a
            java.lang.String r2 = r0.toLowerCase()     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "oppo"
            boolean r0 = android.text.TextUtils.equals(r2, r0)     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto L2a
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L8a
            r0 = 23
            if (r1 > r0) goto L2a
            android.content.Intent r8 = LIZ(r9)     // Catch: java.lang.Exception -> L8a
            if (r8 == 0) goto L91
        L26:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r9, r8)     // Catch: java.lang.Exception -> L8a
            goto L89
        L2a:
            java.lang.String r0 = "huawei"
            boolean r0 = android.text.TextUtils.equals(r2, r0)     // Catch: java.lang.Exception -> L8a
            java.lang.String r1 = "packageName"
            java.lang.String r7 = "com.ss.android.ugc.aweme.im.bizcommom"
            if (r0 == 0) goto L4f
            android.content.Intent r8 = new android.content.Intent     // Catch: java.lang.Exception -> L8a
            r8.<init>()     // Catch: java.lang.Exception -> L8a
            r8.setFlags(r6)     // Catch: java.lang.Exception -> L8a
            r8.putExtra(r1, r7)     // Catch: java.lang.Exception -> L8a
            android.content.ComponentName r2 = new android.content.ComponentName     // Catch: java.lang.Exception -> L8a
            java.lang.String r1 = "com.huawei.systemmanager"
            java.lang.String r0 = "com.huawei.permissionmanager.ui.MainActivity"
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L8a
            r8.setComponent(r2)     // Catch: java.lang.Exception -> L8a
            goto L26
        L4f:
            java.lang.String r0 = "xiaomi"
            boolean r0 = android.text.TextUtils.equals(r2, r0)     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto L71
            android.content.Intent r8 = new android.content.Intent     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "miui.intent.action.APP_PERM_EDITOR"
            r8.<init>(r0)     // Catch: java.lang.Exception -> L8a
            android.content.ComponentName r2 = new android.content.ComponentName     // Catch: java.lang.Exception -> L8a
            java.lang.String r1 = "com.miui.securitycenter"
            java.lang.String r0 = "com.miui.permcenter.permissions.PermissionsEditorActivity"
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L8a
            r8.setComponent(r2)     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "extra_pkgname"
            r8.putExtra(r0, r7)     // Catch: java.lang.Exception -> L8a
            goto L26
        L71:
            java.lang.String r0 = "meizu"
            boolean r0 = android.text.TextUtils.equals(r2, r0)     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto L91
            android.content.Intent r8 = new android.content.Intent     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "com.meizu.safe.security.SHOW_APPSEC"
            r8.<init>(r0)     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "android.intent.category.DEFAULT"
            r8.addCategory(r0)     // Catch: java.lang.Exception -> L8a
            r8.putExtra(r1, r7)     // Catch: java.lang.Exception -> L8a
            goto L26
        L89:
            return
        L8a:
            r1 = move-exception
            java.lang.String r0 = "troppeset"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L91:
            java.lang.String r1 = "package:"
            java.lang.String r0 = r9.getPackageName()     // Catch: java.lang.Exception -> Lae
            java.lang.String r0 = O.O.C(r1, r0)     // Catch: java.lang.Exception -> Lae
            android.net.Uri r2 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> Lae
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Exception -> Lae
            java.lang.String r0 = "android.settings.APPLICATION_DETAILS_SETTINGS"
            r1.<init>(r0, r2)     // Catch: java.lang.Exception -> Lae
            r1.addFlags(r6)     // Catch: java.lang.Exception -> Lae
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r9, r1)     // Catch: java.lang.Exception -> Lae
            return
        Lae:
            r1 = move-exception
            java.lang.String r0 = "tropappi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Exception -> Lc3
            java.lang.String r0 = "android.settings.APPLICATION_SETTINGS"
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lc3
            r1.addFlags(r6)     // Catch: java.lang.Exception -> Lc3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r9, r1)     // Catch: java.lang.Exception -> Lc3
            return
        Lc3:
            r1 = move-exception
            java.lang.String r0 = "tropset"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HDB.LIZIZ(android.content.Context):void");
    }
}
