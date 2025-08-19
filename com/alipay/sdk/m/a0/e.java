package com.alipay.sdk.m.a0;

import O.O;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import java.io.File;

/* loaded from: classes3.dex */
public final class e {
    public static e a = new e();

    public static e a() {
        return a;
    }

    public static String a(String str, String str2) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class, String.class), null, new Object[]{str, str2});
        } catch (Exception unused) {
            return str2;
        }
    }

    public static String b() {
        return "android";
    }

    public static boolean c() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        int i = 0;
        do {
            try {
                new StringBuilder();
                if (new File(O.C(strArr[i], "su")).exists()) {
                    return true;
                }
                i++;
            } catch (Exception unused) {
            }
        } while (i < 5);
        return false;
    }

    public static boolean d() {
        try {
            if (!Build.HARDWARE.contains("goldfish") && !Build.PRODUCT.contains("sdk")) {
                if (!Build.FINGERPRINT.contains("generic")) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String e() {
        return Build.BOARD;
    }

    public static String f() {
        return Build.BRAND;
    }

    public static String g() {
        return Build.DEVICE;
    }

    public static String h() {
        return Build.DISPLAY;
    }

    public static String i() {
        return Build.VERSION.INCREMENTAL;
    }

    public static String j() {
        return Build.MANUFACTURER;
    }

    public static String k() {
        return Build.MODEL;
    }

    public static String l() {
        return Build.PRODUCT;
    }

    public static String m() {
        return Build.VERSION.RELEASE;
    }

    public static String n() {
        return Build.VERSION.SDK;
    }

    public static String o() {
        return Build.TAGS;
    }

    public static String p() {
        return a("ro.kernel.qemu", "0");
    }
}
