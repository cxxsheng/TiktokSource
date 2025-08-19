package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HA7, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HA7 {
    public static String LIZ;

    public static String LIZ(Context context) {
        String str;
        if (context == null) {
            return null;
        }
        if (TextUtils.isEmpty(LIZ)) {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            if (resolveInfoResolveActivity != null && resolveInfoResolveActivity.activityInfo != null) {
                if (Intrinsics.areEqual("android", resolveInfoResolveActivity.activityInfo.packageName)) {
                    return resolveInfoResolveActivity.activityInfo.packageName;
                }
                str = resolveInfoResolveActivity.activityInfo.packageName;
            } else {
                str = "";
            }
            LIZ = str;
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(android.content.Context r14, android.content.Intent r15) {
        /*
            r2 = r15
            java.lang.String r3 = r2.getPackage()
            r1 = 1
            r13 = 0
            r0 = 0
            if (r3 != 0) goto L59
            android.content.ComponentName r9 = r2.getComponent()
            if (r9 == 0) goto L7d
            r4 = 101322(0x18bca, float:1.41982E-40)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9)
            if (r3 != 0) goto L78
            java.lang.Object[] r10 = new java.lang.Object[r13]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9, r10)
            if (r3 != 0) goto L78
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r3 = "()Ljava/lang/String;"
            r12.<init>(r13, r3)
            r3 = 715588825(0x2aa704d9, float:2.9668523E-13)
            r12.setHashTokenValue(r3)
            r12.psm = r1
            r6 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r7 = "android/content/ComponentName"
            java.lang.String r8 = "getPackageName"
            java.lang.String r11 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r4 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r3 = r4.isIntercept()
            if (r3 == 0) goto L65
            java.lang.String r7 = "android/content/ComponentName"
            java.lang.String r8 = "getPackageName"
            java.lang.Object r11 = r4.getReturnValue()
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r3 = r4.getReturnValue()
            java.lang.String r3 = (java.lang.String) r3
        L59:
            if (r3 == 0) goto L62
            int r4 = r3.length()
            if (r4 == 0) goto L62
            r1 = 0
        L62:
            if (r1 == 0) goto Lae
            goto L7f
        L65:
            java.lang.String r3 = r9.getPackageName()
            java.lang.String r7 = "android/content/ComponentName"
            java.lang.String r8 = "getPackageName"
            r5 = r5
            r6 = r6
            r9 = r9
            r10 = r10
            r11 = r3
            r12 = r12
            r13 = r1
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L59
        L78:
            java.lang.String r3 = r9.getPackageName()
            goto L59
        L7d:
            r3 = r0
            goto L59
        L7f:
            android.content.pm.PackageManager r4 = r14.getPackageManager()     // Catch: java.lang.Throwable -> L9b
            r1 = 128(0x80, float:1.794E-43)
            android.content.pm.ResolveInfo r1 = r4.resolveActivity(r2, r1)     // Catch: java.lang.Throwable -> L9b
            if (r1 == 0) goto L91
            android.content.pm.ActivityInfo r1 = r1.activityInfo     // Catch: java.lang.Throwable -> L9b
            if (r1 == 0) goto L91
            java.lang.String r0 = r1.packageName     // Catch: java.lang.Throwable -> L9b
        L91:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L98
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L98
            r3 = r0
            goto Lae
        L98:
            r5 = move-exception
            r3 = r0
            goto L9c
        L9b:
            r5 = move-exception
        L9c:
            java.lang.String r4 = "c.b.squirtle.sec.ut.LaunchUtils"
            java.lang.String r2 = "getPackageNameByActIntent"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r0)
        Lae:
            if (r3 != 0) goto Lb3
            java.lang.String r3 = "unknown"
        Lb3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HA7.LIZIZ(android.content.Context, android.content.Intent):java.lang.String");
    }
}
