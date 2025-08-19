package com.byted.cast.mediacommon.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.os.Build;
import android.os.Process;
import android.util.Size;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Random;

/* loaded from: classes3.dex */
public class Utils {
    public static final String TAG = "Utils";

    public static int Alias8(int i) {
        return (i & 7) != 0 ? (i + 8) & (-8) : i;
    }

    /* renamed from: com_byted_cast_mediacommon_utils_Utils_-1718293298_android_content_Context_checkPermission, reason: not valid java name */
    public static int m235x23ed08c6(Context context, String str, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1718293298));
        extraInfo.setHashTokenValue(-1718293298);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    public static String com_byted_cast_mediacommon_utils_Utils_610103692_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(610103692);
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

    public static Boolean ignoreDevice() {
        String[] strArr = {"AN00", "PD2323"};
        String property = getProperty("ro.product.name", "non");
        int i = 0;
        while (!property.contains(strArr[i])) {
            i++;
            if (i >= 2) {
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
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
            return com_byted_cast_mediacommon_utils_Utils_610103692_android_content_pm_PackageInfo_packageName(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0));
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
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.mediacommon.utils.Utils.getDeviceDefaultOrientation(android.content.Context):int");
    }

    public static boolean hasPermission(Context context, String str) {
        if (context != null && m235x23ed08c6(context, str, Process.myPid(), Process.myUid()) == 0) {
            return true;
        }
        return false;
    }

    public static String getProperty(String str, String str2) {
        String str3 = (String) ReflectMethods.invokeStaticMethod("android.os.SystemProperties", FetchV3Method.METHOD_GET, new Class[]{String.class, String.class}, new Object[]{str, str2});
        String str4 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getProp, version is: ");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(" platform: ");
        sb.append(str3);
        Logger.i(str4, StringBuilderCache.release(sb));
        return str3;
    }

    public static Size computeVideoSize(int i, int i2, int i3) {
        boolean z;
        int i4;
        int i5;
        int i6 = i & (-8);
        int i7 = i2 & (-8);
        if (i3 > 0) {
            if (i7 > i6) {
                z = true;
                i4 = i7;
            } else {
                z = false;
                i4 = i6;
                i6 = i7;
            }
            if (i4 > i3) {
                i6 = (((i6 * i3) / i4) + 4) & (-8);
            } else {
                i3 = i4;
            }
            if (z) {
                i5 = i6;
                i6 = i3;
            } else {
                i5 = i3;
            }
            i7 = i6;
            i6 = i5;
        }
        return new Size(i6, i7);
    }

    public static Size computeVideoSize(int i, int i2, int i3, int i4) {
        if (i3 > 0 && i4 > 0) {
            float f = (float) ((i4 * 1.0d) / i2);
            float f2 = (float) ((i3 * 1.0d) / i);
            if (f > f2) {
                f = f2;
            }
            if (f - 1.0f < 1.0E-5d) {
                i = Alias8((int) (i * f));
                i2 = Alias8((int) (i2 * f));
            }
        }
        return new Size(i, i2);
    }
}
