package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455010Hm4 {
    public static String LIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-124176192);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static Process LIZIZ(Runtime runtime, String[] strArr) throws IOException {
        if (HeliosOptimize.shouldSkip(102900, runtime)) {
            return runtime.exec(strArr);
        }
        Object[] objArr = {strArr};
        if (HeliosOptimize.shouldSkip(102900, runtime, objArr)) {
            return runtime.exec(strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "([Ljava/lang/String;)Ljava/lang/Process;");
        extraInfo.setHashTokenValue(-703896142);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, "java.lang.Process", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Process) resultPreInvoke.getReturnValue();
        }
        Process processExec = runtime.exec(strArr);
        heliosApiHook.postInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, processExec, extraInfo, true);
        return processExec;
    }

    public static String LIZJ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1525374691);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static List LIZLLL(PackageManager packageManager, Intent intent) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        Object[] objArr = {intent, Integer.valueOf(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(2090971796);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
    }

    public static String LJ(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            for (byte b : messageDigest.digest()) {
                int i = b & 255;
                if (Integer.toHexString(i).length() == 1) {
                    sb.append("0");
                    sb.append(Integer.toHexString(i));
                } else {
                    sb.append(Integer.toHexString(i));
                }
            }
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.AppListUtils", "encryptionMD5", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList, java.util.List<android.content.pm.PackageInfo>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<android.content.pm.PackageInfo> LJI(android.content.Context r11) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "c.b.use88.dat.dev32.AppListUtils"
            java.lang.String r6 = "1"
            if (r11 != 0) goto Lc
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        Lc:
            java.lang.String r4 = "java/io/IOException"
            java.lang.String r3 = "getPackageNameListFromCli"
            java.lang.String r9 = "package:"
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r8 = 0
            r10 = 0
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            r5.<init>()     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.lang.String r0 = "pm"
            r5.add(r0)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.lang.String r0 = "list"
            r5.add(r0)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.lang.String r0 = "package"
            r5.add(r0)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.lang.String[] r0 = new java.lang.String[r8]     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.lang.Object[] r0 = r5.toArray(r0)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.lang.Process r0 = LIZIZ(r1, r0)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            r1.<init>(r0)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
            r5.<init>(r1)     // Catch: java.io.IOException -> L6d java.lang.Throwable -> Lb4
        L4e:
            java.lang.String r1 = r5.readLine()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            if (r1 == 0) goto L64
            boolean r0 = r1.startsWith(r9)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            if (r0 == 0) goto L60
            r0 = 8
            java.lang.String r1 = r1.substring(r0)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
        L60:
            r2.add(r1)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            goto L4e
        L64:
            r5.close()     // Catch: java.io.IOException -> L7f
            goto L86
        L68:
            r1 = move-exception
            goto Lb6
        L6a:
            r1 = move-exception
            r10 = r5
            goto L6e
        L6d:
            r1 = move-exception
        L6e:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r3, r4, r6)     // Catch: java.lang.Throwable -> Lb4
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "getPackageNameListFromCli failed"
            LJIIZILJ(r0, r1)     // Catch: java.lang.Throwable -> Lb4
            if (r10 == 0) goto L86
            r10.close()     // Catch: java.io.IOException -> L7f
            goto L86
        L7f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r3, r4, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L86:
            android.content.pm.PackageManager r5 = r11.getPackageManager()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r2.iterator()
        L93:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r5, r0, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            r4.add(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La7
            goto L93
        La7:
            r2 = move-exception
            java.lang.String r1 = "getAllAppsCommandLine"
            java.lang.String r0 = "android/content/pm/PackageManager$NameNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r7, r1, r0, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            goto L93
        Lb3:
            return r4
        Lb4:
            r1 = move-exception
            r5 = r10
        Lb6:
            if (r5 == 0) goto Lc3
            r5.close()     // Catch: java.io.IOException -> Lbc
            throw r1
        Lbc:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r3, r4, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lc3:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C455010Hm4.LJI(android.content.Context):java.util.List");
    }

    public static void LJIIZILJ(String str, Throwable th) {
        if (th != null) {
            C455090HmC.LIZJ("AppListUtils", str, th);
        } else {
            C455090HmC.LIZ("AppListUtils", str);
        }
    }

    public static void LJIIL(PackageInfo packageInfo, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("appVersionCode", packageInfo.versionCode);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.AppListUtils", "loadAppVersionCode", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LJIIZILJ("loadAppVersionCode failed", e);
        }
    }

    public static List<PackageInfo> LJFF(Context context, boolean z) {
        if (z && context != null) {
            if (C455370Hme.LIZ()) {
                LJIIZILJ("enterBackground, not collect appList", null);
            } else {
                InterfaceC455020Hm5 interfaceC455020Hm5 = (InterfaceC455020Hm5) C455610Hn2.LIZ(InterfaceC455020Hm5.class);
                if (interfaceC455020Hm5 != null) {
                    return interfaceC455020Hm5.LJI();
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledPackages(context.getPackageManager(), 0);
            }
        }
        return null;
    }

    public static boolean LJIIIIZZ(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, ViewCompat.MEASURED_STATE_TOO_SMALL) != null) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.AppListUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static void LJIILIIL(PackageInfo packageInfo, JSONObject jSONObject) {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                C455040Hm7.LIZ(jSONObject, "longVersionCode", Long.valueOf(packageInfo.getLongVersionCode()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.AppListUtils", "loadLongVersionCode", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LJIIZILJ("loadLongVersionCode failed", e);
        }
    }

    public static void LJIILL(PackageInfo packageInfo, JSONObject jSONObject) throws JSONException {
        String strLIZ;
        try {
            strLIZ = LIZ(packageInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.AppListUtils", "loadPackageName", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LJIIZILJ("loadPackageName failed", e);
            strLIZ = "";
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            C455040Hm7.LIZ(jSONObject, "packageName", strLIZ);
        }
    }

    public static void LJIILLIIL(PackageInfo packageInfo, JSONObject jSONObject) throws JSONException {
        String str;
        try {
            str = packageInfo.versionName;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.AppListUtils", "loadVersionName", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LJIIZILJ("loadVersionName failed", e);
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            C455040Hm7.LIZ(jSONObject, AwarenessInBean.VERSION_NAME, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(android.content.pm.PackageInfo r11, org.json.JSONObject r12) throws org.json.JSONException {
        /*
            r7 = r11
            android.content.pm.ApplicationInfo r1 = r7.applicationInfo
            r0 = 1
            if (r1 == 0) goto L68
            int r1 = r1.flags
            r1 = r1 & 1
            if (r1 == r0) goto L68
            r3 = 101325(0x18bcd, float:1.41987E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r1 != 0) goto L8d
            r2 = 0
            java.lang.Object[] r8 = new java.lang.Object[r2]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r1 != 0) goto L8d
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "J"
            r10.<init>(r2, r1)
            r1 = -665003318(0xffffffffd85cdaca, float:-9.71329E14)
            r10.setHashTokenValue(r1)
            r10.psm = r0
            r4 = 101325(0x18bcd, float:1.41987E-40)
            java.lang.String r5 = "android/content/pm/PackageInfo"
            java.lang.String r6 = "firstInstallTime"
            java.lang.String r9 = "long"
            com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L79
            java.lang.String r5 = "android/content/pm/PackageInfo"
            java.lang.String r6 = "firstInstallTime"
            java.lang.Object r9 = r2.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r2.getReturnValue()
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
        L5b:
            java.lang.String r2 = java.lang.String.valueOf(r1)
            java.lang.String r1 = "000"
            boolean r1 = r2.endsWith(r1)
            if (r1 == 0) goto L73
            r0 = 2
        L68:
            java.lang.String r1 = "appType"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r12
            X.C455040Hm7.LIZ(r2, r1, r0)
            return
        L73:
            android.content.pm.ApplicationInfo r1 = r7.applicationInfo
            int r1 = r1.flags
            r0 = r0 & r1
            goto L68
        L79:
            long r1 = r7.firstInstallTime
            java.lang.String r5 = "android/content/pm/PackageInfo"
            java.lang.String r6 = "firstInstallTime"
            java.lang.Long r9 = java.lang.Long.valueOf(r1)
            r3 = r3
            r4 = r4
            r7 = r7
            r8 = r8
            r10 = r10
            r11 = r0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L5b
        L8d:
            long r1 = r7.firstInstallTime
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C455010Hm4.LJIIJJI(android.content.pm.PackageInfo, org.json.JSONObject):void");
    }

    public static void LJIIIZ(PackageInfo packageInfo, PackageManager packageManager, JSONObject jSONObject) throws JSONException {
        ApplicationInfo applicationInfo;
        String string = "";
        try {
            applicationInfo = packageInfo.applicationInfo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.AppListUtils", "loadAppName", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LJIIZILJ("loadAppName failed", e);
        }
        if ((applicationInfo.flags & 1) != 0) {
            C455040Hm7.LIZ(jSONObject, "appName", "系统应用");
            return;
        }
        CharSequence applicationLabel = packageManager.getApplicationLabel(applicationInfo);
        if (!TextUtils.isEmpty(applicationLabel)) {
            string = applicationLabel.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            C455040Hm7.LIZ(jSONObject, "appName", string);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(android.content.pm.PackageInfo r6, android.content.pm.PackageManager r7, org.json.JSONObject r8) throws org.json.JSONException {
        /*
            java.lang.String r4 = "1"
            java.lang.String r3 = "loadAppSigningMD5"
            java.lang.String r2 = "c.b.use88.dat.dev32.AppListUtils"
            java.lang.String r1 = LIZJ(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            r0 = 134217728(0x8000000, float:3.85186E-34)
            android.content.pm.PackageInfo r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r7, r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            r0 = 28
            r6 = 0
            r5 = 0
            if (r1 < r0) goto L35
            android.content.pm.SigningInfo r1 = r7.signingInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            if (r1 == 0) goto L35
            android.content.pm.Signature[] r0 = r1.getApkContentsSigners()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            if (r0 == 0) goto L35
            android.content.pm.Signature[] r1 = r1.getApkContentsSigners()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            if (r1 == 0) goto L35
            int r0 = r1.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            if (r0 <= 0) goto L35
            r0 = r1[r6]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            if (r0 == 0) goto L35
            byte[] r0 = r0.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            if (r0 != 0) goto L45
        L35:
            android.content.pm.Signature[] r1 = r7.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            if (r1 == 0) goto L44
            int r0 = r1.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            if (r0 <= 0) goto L44
            r0 = r1[r6]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            if (r0 == 0) goto L44
            byte[] r5 = r0.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
        L44:
            r0 = r5
        L45:
            java.lang.String r1 = LJ(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4a java.lang.Throwable -> L54
            goto L5f
        L4a:
            r1 = move-exception
            java.lang.String r0 = "android/content/pm/PackageManager$NameNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            goto L5d
        L54:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L5d:
            java.lang.String r1 = ""
        L5f:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L6a
            java.lang.String r0 = "appSigningMD5"
            X.C455040Hm7.LIZ(r8, r0, r1)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C455010Hm4.LJIIJ(android.content.pm.PackageInfo, android.content.pm.PackageManager, org.json.JSONObject):void");
    }

    public static void LJIILJJIL(Context context, List<PackageInfo> list, JSONArray jSONArray, boolean z) {
        if (z && context != null && list != null && jSONArray.length() > 0 && jSONArray.length() == list.size()) {
            PackageManager packageManager = context.getPackageManager();
            for (int i = 0; i < jSONArray.length(); i++) {
                PackageInfo packageInfo = list.get(i);
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                LJIIIZ(packageInfo, packageManager, jSONObjectOptJSONObject);
                LJIIJ(packageInfo, packageManager, jSONObjectOptJSONObject);
            }
        }
    }

    public static List<PackageInfo> LJII(Context context, JSONArray jSONArray, JSONObject jSONObject, int i, boolean z) {
        List<PackageInfo> listLJI;
        boolean z2;
        try {
            listLJI = LJI(context);
            try {
                ArrayList arrayList = (ArrayList) listLJI;
                if (!arrayList.isEmpty() && arrayList.size() >= i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.AppListUtils", "getBasicAppListWithCommandLine", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                C455040Hm7.LIZ(jSONObject, "get_app_list_with_cmd_failed", Log.getStackTraceString(th));
                LJIIZILJ("getAppListWithCommandLine failed", th);
                return listLJI;
            }
        } catch (Throwable th2) {
            th = th2;
            listLJI = null;
        }
        if (!z2) {
            return listLJI;
        }
        Iterator it = ((ArrayList) listLJI).iterator();
        while (it.hasNext()) {
            PackageInfo packageInfo = (PackageInfo) it.next();
            JSONObject jSONObject2 = new JSONObject();
            LJIILL(packageInfo, jSONObject2);
            if (z) {
                LJIILLIIL(packageInfo, jSONObject2);
                LJIIL(packageInfo, jSONObject2);
                LJIILIIL(packageInfo, jSONObject2);
            }
            LJIIJJI(packageInfo, jSONObject2);
            jSONArray.put(jSONObject2);
        }
        return listLJI;
    }
}
