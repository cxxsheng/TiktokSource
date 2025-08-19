package X;

import O.O;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439870H6o {
    public static String LIZIZ;
    public static final C439870H6o LIZ = new C439870H6o();
    public static int LIZJ = -2;

    public static String LIZJ() throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getprop ");
            sb.append("ro.mi.os.version.name");
            bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb)).getInputStream()), 1024);
            try {
                try {
                    String line = bufferedReader.readLine();
                    Intrinsics.checkNotNullExpressionValue(line, "readLine(...)");
                    bufferedReader.close();
                    LIZIZ(bufferedReader);
                    return line;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.rom2.miu4", "gpro4", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Unable to read prop ");
                    sb2.append(e.getMessage());
                    ALog.e("MiUiRomUtil", StringBuilderCache.release(sb2));
                    LIZIZ(bufferedReader);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                LIZIZ(bufferedReader2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            LIZIZ(bufferedReader2);
            throw th;
        }
    }

    public static void LIZIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.rom2.miu4", "clo", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("MiUiRomUtil", O.C("close error: ", e.getMessage()));
            }
        }
    }

    public static Intent LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("miui.intent.action.PERMISSION_APP_EDITOR_ACTIVITY");
        intent.addFlags(268435456);
        intent.putExtra("extra_permission_id", 4503599627370496L);
        intent.putExtra("extra_permission_name", "桌面快捷方式");
        intent.putExtra("extra_permission_group", "262144");
        return intent;
    }

    public static int LIZ(Context context) {
        Object objCreateFailure;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("appops");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AppOpsManager");
            AppOpsManager appOpsManager = (AppOpsManager) systemService;
            String packageName = context.getApplicationContext().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            int i = context.getApplicationInfo().uid;
            Class<?> cls = appOpsManager.getClass();
            Class<?> cls2 = Integer.TYPE;
            int i2 = 0;
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("checkOpNoThrow", cls2, cls2, String.class), appOpsManager, new Object[]{10017, Integer.valueOf(i), packageName});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                string = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "0")) {
                i2 = 1;
            } else if (!Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                i2 = -1;
            }
            objCreateFailure = Integer.valueOf(i2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.rom2.miu4", "chsho8pe", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = -2;
        }
        return ((Number) objCreateFailure).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent LIZLLL(android.content.Context r13) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r0 = "miui.intent.action.APP_PERM_EDITOR"
            r2.<init>(r0)
            android.content.ComponentName r3 = new android.content.ComponentName
            java.lang.String r1 = "com.miui.securitycenter"
            java.lang.String r0 = "com.miui.permcenter.permissions.PermissionsEditorActivity"
            r3.<init>(r1, r0)
            r2.setComponent(r3)
            java.lang.String r1 = r13.getPackageName()
            java.lang.String r0 = "extra_pkgname"
            r2.putExtra(r0, r1)
            android.content.pm.PackageManager r9 = r13.getPackageManager()
            r5 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L8e
            r0 = 2
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r4 = 0
            r10[r4] = r2
            r1 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r10[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto L8e
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r12.<init>(r4, r0)
            r0 = 1511919483(0x5a1e0f7b, float:1.11225168E16)
            r12.setHashTokenValue(r0)
            r12.psm = r4
            r6 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r7 = "android/content/pm/PackageManager"
            java.lang.String r8 = "queryIntentActivities"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L71:
            int r0 = r0.size()
            if (r0 > 0) goto L8d
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r0 = "android.settings.APPLICATION_DETAILS_SETTINGS"
            r2.<init>(r0)
            java.lang.String r3 = r13.getPackageName()
            r1 = 0
            java.lang.String r0 = "package"
            android.net.Uri r0 = android.net.Uri.fromParts(r0, r3, r1)
            r2.setData(r0)
        L8d:
            return r2
        L8e:
            java.util.List r0 = r9.queryIntentActivities(r2, r3)
            goto L71
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C439870H6o.LIZLLL(android.content.Context):android.content.Intent");
    }
}
