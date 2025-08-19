package com.amap.api.col.s;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Locale;

/* loaded from: classes41.dex */
public final class bk {
    public static String a = null;
    public static boolean b = false;
    public static String c = "";
    public static String d = "";
    public static String e = "";
    public static String f = "";

    public static String com_amap_api_col_s_bk_1852283265_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1852283265);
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

    public static boolean a() {
        if (b) {
            return true;
        }
        if (b(a)) {
            b = true;
            return true;
        }
        if (!TextUtils.isEmpty(a)) {
            b = false;
            a = null;
            return false;
        }
        if (b(d)) {
            b = true;
            return true;
        }
        if (!TextUtils.isEmpty(d)) {
            b = false;
            d = null;
            return false;
        }
        return true;
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f = str;
    }

    public static String a(Context context) {
        try {
            return h(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return f;
        }
    }

    public static String f(Context context) {
        try {
            bl.a(context);
        } catch (Throwable unused) {
        }
        try {
            return h(context);
        } catch (Throwable th) {
            ci.a(th, "AI", "gKy");
            return f;
        }
    }

    public static String b(Context context) {
        try {
        } catch (Throwable th) {
            ci.a(th, "AI", "gAN");
        }
        if (!"".equals(c)) {
            return c;
        }
        PackageManager packageManager = context.getPackageManager();
        c = (String) packageManager.getApplicationLabel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, context.getPackageName(), 0));
        return c;
    }

    public static String c(Context context) {
        String str;
        try {
            str = d;
        } catch (Throwable th) {
            ci.a(th, "AI", "gpck");
        }
        if (str != null && !"".equals(str)) {
            return d;
        }
        String packageName = context.getPackageName();
        d = packageName;
        if (!b(packageName)) {
            d = context.getPackageName();
        }
        return d;
    }

    public static String d(Context context) {
        try {
        } catch (Throwable th) {
            ci.a(th, "AI", "gAV");
        }
        if (!"".equals(e)) {
            return e;
        }
        e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
        String str = e;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String h(Context context) {
        Bundle bundle;
        String str = f;
        if (str == null || str.equals("")) {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128);
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null) {
                String string = bundle.getString("com.amap.api.v2.apikey");
                f = string;
                if (string == null) {
                    f = g(context);
                }
            } else {
                return f;
            }
        }
        return f;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.toCharArray();
        for (char c2 : str.toCharArray()) {
            if ('A' <= c2) {
                if (c2 <= 'z') {
                }
                try {
                    cl.b(bw.a(), str, "errorPackage");
                } catch (Throwable unused) {
                }
                return false;
            }
            if ('0' <= c2) {
                if (c2 <= ':') {
                }
                cl.b(bw.a(), str, "errorPackage");
                return false;
            }
            if (c2 == '.') {
            }
            cl.b(bw.a(), str, "errorPackage");
            return false;
        }
        return true;
    }

    public static String g(Context context) {
        FileInputStream fileInputStream;
        File file = new File(cj.c(context, "k.store"));
        String str = "";
        if (!file.exists()) {
            return "";
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                String strA = bw.a(bArr);
                if (strA.length() == 32) {
                    str = strA;
                }
                try {
                    fileInputStream.close();
                    return str;
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return str;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    ci.a(th, "AI", "gKe");
                    try {
                        if (file.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                    } catch (Throwable th3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                    }
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            return "";
                        } catch (Throwable th4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                            return "";
                        }
                    }
                    return "";
                } catch (Throwable th5) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            throw th5;
                        } catch (Throwable th6) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                            throw th5;
                        }
                    }
                    throw th5;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            fileInputStream = null;
        }
    }

    public static String e(Context context) {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 64);
            byte[] bArrDigest = MessageDigest.getInstance(bw.c("IU0hBMQ")).digest(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                String upperCase = Integer.toHexString(b2 & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                stringBuffer.append(Constants.COLON_SEPARATOR);
            }
            String strCom_amap_api_col_s_bk_1852283265_android_content_pm_PackageInfo_packageName = com_amap_api_col_s_bk_1852283265_android_content_pm_PackageInfo_packageName(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
            if (b(strCom_amap_api_col_s_bk_1852283265_android_content_pm_PackageInfo_packageName)) {
                strCom_amap_api_col_s_bk_1852283265_android_content_pm_PackageInfo_packageName = com_amap_api_col_s_bk_1852283265_android_content_pm_PackageInfo_packageName(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
            }
            if (!TextUtils.isEmpty(d)) {
                strCom_amap_api_col_s_bk_1852283265_android_content_pm_PackageInfo_packageName = c(context);
            }
            stringBuffer.append(strCom_amap_api_col_s_bk_1852283265_android_content_pm_PackageInfo_packageName);
            String string = stringBuffer.toString();
            a = string;
            return string;
        } catch (Throwable th) {
            ci.a(th, "AI", "gsp");
            return a;
        }
    }
}
