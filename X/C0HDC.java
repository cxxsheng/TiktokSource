package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDC {
    public static final C0HDC LIZIZ = new C0HDC();
    public static final List<Intent> LIZ = new ArrayList();

    public static Intent LIZLLL(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity"));
        intent.putExtra("extra_pkgname", context.getPackageName());
        return intent;
    }

    public static Intent LIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(context.getPackageName());
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb)));
        intent.addFlags(268435456);
        return intent;
    }

    public static Intent LIZIZ(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(context.getPackageName());
        intent.setData(Uri.parse(StringBuilderCache.release(sb)));
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent LIZJ(android.content.Context r7) throws android.content.res.Resources.NotFoundException {
        /*
            LJ(r7)
            java.util.List<android.content.Intent> r0 = X.C0HDC.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r6 = r0.iterator()
        Lb:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r5 = r6.next()
            android.content.Intent r5 = (android.content.Intent) r5
            if (r7 == 0) goto L39
            if (r5 == 0) goto L39
            android.content.pm.PackageManager r1 = r7.getPackageManager()     // Catch: java.lang.Exception -> L2d
            r0 = 1
            android.content.pm.ResolveInfo r0 = r1.resolveActivity(r5, r0)     // Catch: java.lang.Exception -> L2d
            if (r0 == 0) goto L39
            android.content.pm.ActivityInfo r0 = r0.activityInfo     // Catch: java.lang.Exception -> L2d
            if (r0 == 0) goto L39
            boolean r0 = r0.exported     // Catch: java.lang.Exception -> L2d
            goto L3a
        L2d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.tim.per.ui.fac4"
            java.lang.String r0 = "isacexi1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L39:
            r0 = 0
        L3a:
            if (r0 == 0) goto Lb
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r5.addFlags(r0)
            return r5
        L42:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HDC.LIZJ(android.content.Context):android.content.Intent");
    }

    public static void LJ(Context context) throws Resources.NotFoundException {
        CharSequence applicationLabel;
        ArrayList arrayList = (ArrayList) LIZ;
        if (arrayList.size() == 0) {
            String packageName = context.getPackageName();
            Intent component = new Intent().setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.PermissionManagerActivity"));
            Intrinsics.checkExpressionValueIsNotNull(component, "Intent().setComponent(\n …          )\n            )");
            component.putExtra("pkg_name", packageName);
            if (context.getApplicationInfo().labelRes != 0) {
                applicationLabel = context.getResources().getString(context.getApplicationInfo().labelRes);
                Intrinsics.checkExpressionValueIsNotNull(applicationLabel, "context.resources.getStr…applicationInfo.labelRes)");
            } else {
                applicationLabel = context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
                Intrinsics.checkExpressionValueIsNotNull(applicationLabel, "context.packageManager.g…(context.applicationInfo)");
            }
            component.putExtra("app_name", applicationLabel);
            component.putExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, C0HDC.class.getName());
            arrayList.add(component);
            Intent component2 = new Intent().setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.PermissionAppAllPermissionActivity"));
            Intrinsics.checkExpressionValueIsNotNull(component2, "Intent().setComponent(\n …          )\n            )");
            component2.putExtra("packageName", packageName);
            arrayList.add(component2);
            Intent component3 = new Intent().setComponent(new ComponentName("com.google.android.packageinstaller", "com.android.packageinstaller.permission.ui.ManagePermissionsActivity"));
            Intrinsics.checkExpressionValueIsNotNull(component3, "Intent().setComponent(\n …          )\n            )");
            if (Build.VERSION.SDK_INT >= 24) {
                component3.putExtra("android.intent.extra.PACKAGE_NAME", packageName);
            }
            arrayList.add(component3);
        }
    }

    public static void LJFF(Context context) throws Resources.NotFoundException {
        String lowerCase;
        Intent intent;
        if (context == null) {
            return;
        }
        LJ(context);
        try {
            String str = Build.MANUFACTURER;
            Intrinsics.checkExpressionValueIsNotNull(str, "Build.MANUFACTURER");
            lowerCase = str.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.per.ui.fac4", "troppeset", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            if (TextUtils.equals(lowerCase, "oppo") && Build.VERSION.SDK_INT <= 23) {
                intent = LIZJ(context);
            } else if (TextUtils.equals(lowerCase, "huawei")) {
                intent = LIZIZ(context);
            } else if (TextUtils.equals(lowerCase, "xiaomi")) {
                intent = LIZLLL(context);
            } else {
                if (TextUtils.equals(lowerCase, "meizu")) {
                    intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.putExtra("packageName", context.getPackageName());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, LIZ(context));
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, LIZ(context));
            return;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.tim.per.ui.fac4", "tropappi", "java/lang/Exception", ProfileManager.VERSION);
            try {
                Intent intent2 = new Intent("android.settings.APPLICATION_SETTINGS");
                intent2.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                return;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.tim.per.ui.fac4", "tropset", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        if (intent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }
}
