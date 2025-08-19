package com.byted.cast.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.os.Build;
import android.os.Process;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.StringUtil;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Random;

/* loaded from: classes3.dex */
public class Utils {
    public static final String TAG = "Utils";

    /* renamed from: com_byted_cast_sdk_utils_Utils_-1538119817_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m246x1d1b885e(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1538119817);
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

    public static int com_byted_cast_sdk_utils_Utils_428450489_android_content_Context_checkPermission(Context context, String str, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(428450489));
        extraInfo.setHashTokenValue(428450489);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    public static String osVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String deviceId() {
        Random random = new Random();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append("");
        sb.append(random.nextInt(999));
        return StringBuilderCache.release(sb);
    }

    public static int getArch() {
        String str = Build.CPU_ABI;
        if (str.contains("arm64-v8a")) {
            return 64;
        }
        if (!str.contains("armeabi-v7a") && !str.contains("armeabi")) {
            return 64;
        }
        return 32;
    }

    public static float getOSVersionF() {
        String[] strArrSplit = Build.VERSION.RELEASE.split("\\.");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            if (StringUtil.isNumeric(strArrSplit[i2])) {
                sb.append(strArrSplit[i2]);
                if (i == 0) {
                    sb.append(".");
                }
                i++;
            }
        }
        int length = sb.length() - 1;
        if (length >= 0 && '.' == sb.charAt(length)) {
            sb.deleteCharAt(length);
        }
        String str = TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getOSVersionF, newVersion:");
        sb2.append((Object) sb);
        Logger.i(str, StringBuilderCache.release(sb2));
        if (sb.length() == 0) {
            Logger.w(str, "getOSVersionF, parse Build.VERSION.RELEASE error, use default version 4.4");
            return 4.4f;
        }
        try {
            return Float.parseFloat(sb.toString());
        } catch (Exception unused) {
            Logger.w(TAG, "getOSVersionF, parse float error, use default version 4.4");
            return 4.4f;
        }
    }

    public static boolean checkCameraHardware(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.camera")) {
            return true;
        }
        return false;
    }

    public static String getNetworkInterfaceName(ContextManager.CastContext castContext) {
        return getProperty("wifi.interface", "wlan0", castContext);
    }

    public static boolean isLandscape(Context context) {
        Point screenSize = getScreenSize(context);
        if (screenSize.x > screenSize.y) {
            return true;
        }
        return false;
    }

    public static String getAppName(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i = applicationInfo.labelRes;
        if (i == 0) {
            return applicationInfo.nonLocalizedLabel.toString();
        }
        return context.getString(i);
    }

    public static String getAppVersion(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static int getDeviceRotationDegree(Context context) {
        int displayDefaultRotation = getDisplayDefaultRotation(context);
        if (displayDefaultRotation != 1) {
            if (displayDefaultRotation != 2) {
                if (displayDefaultRotation != 3) {
                    return 0;
                }
                return 270;
            }
            return 180;
        }
        return 90;
    }

    public static int getDisplayDefaultRotation(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    public static String getPackageName(Context context) {
        try {
            return m246x1d1b885e(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static Point getScreenSize(Context context) {
        Point point = new Point();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(point);
        return point;
    }

    public static boolean isSystemApp(Context context) {
        try {
            if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).applicationInfo.flags & 1) == 0) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getDeviceDefaultOrientation(android.content.Context r4) {
        /*
            java.lang.String r0 = "window"
            java.lang.Object r1 = r4.getSystemService(r0)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            android.content.res.Resources r0 = r4.getResources()
            android.content.res.Configuration r4 = r0.getConfiguration()
            android.view.Display r0 = r1.getDefaultDisplay()
            int r3 = r0.getRotation()
            r2 = 1
            r1 = 2
            if (r3 == 0) goto L2a
            if (r3 == r2) goto L25
            if (r3 == r1) goto L2a
            r0 = 3
            if (r3 == r0) goto L25
        L24:
            return r2
        L25:
            int r0 = r4.orientation
            if (r0 != r2) goto L24
            return r1
        L2a:
            int r0 = r4.orientation
            if (r0 != r1) goto L24
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.sdk.utils.Utils.getDeviceDefaultOrientation(android.content.Context):int");
    }

    public static String getDeviceId(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "bytelink", 0);
        String string = sharedPreferences.getString("deviceId", "");
        if ("".equals(string)) {
            String strDeviceId = deviceId();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("deviceId", strDeviceId);
            editorEdit.apply();
            return strDeviceId;
        }
        return string;
    }

    public static boolean hasPermission(Context context, String str) {
        if (context != null && com_byted_cast_sdk_utils_Utils_428450489_android_content_Context_checkPermission(context, str, Process.myPid(), Process.myUid()) == 0) {
            return true;
        }
        return false;
    }

    public static String getProperty(String str, String str2, ContextManager.CastContext castContext) {
        CastLogger logger = ContextManager.getLogger(castContext);
        String str3 = (String) ReflectMethods.invokeStaticMethod("android.os.SystemProperties", FetchV3Method.METHOD_GET, new Class[]{String.class, String.class}, new Object[]{str, str2}, castContext);
        String str4 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getProp, version is: ");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(" platform: ");
        sb.append(str3);
        logger.i(str4, StringBuilderCache.release(sb));
        return str3;
    }
}
