package com.alipay.sdk.m.c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;

/* loaded from: classes3.dex */
public class a {
    public static boolean a() {
        String strA = a("ro.build.version.emui");
        String strA2 = a("hw_sc.build.platform.version");
        if (TextUtils.isEmpty(strA) && TextUtils.isEmpty(strA2)) {
            return false;
        }
        return true;
    }

    public static String a(String str) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{str});
        } catch (Throwable unused) {
            return "";
        }
    }

    public static com.alipay.sdk.m.b.b a(Context context) {
        String str = Build.BRAND;
        com.alipay.sdk.m.d.a.b("Device", "Brand", str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.equalsIgnoreCase("huawei") && !str.equalsIgnoreCase("honor") && !str.equalsIgnoreCase("华为")) {
            if (!str.equalsIgnoreCase("xiaomi") && !str.equalsIgnoreCase("redmi") && !str.equalsIgnoreCase("meitu") && !str.equalsIgnoreCase("小米") && !str.equalsIgnoreCase("blackshark")) {
                if (str.equalsIgnoreCase("vivo")) {
                    return new h();
                }
                if (!str.equalsIgnoreCase("oppo") && !str.equalsIgnoreCase("oneplus") && !str.equalsIgnoreCase("realme")) {
                    if (!str.equalsIgnoreCase("lenovo") && !str.equalsIgnoreCase("zuk")) {
                        if (str.equalsIgnoreCase("nubia")) {
                            return new e();
                        }
                        if (str.equalsIgnoreCase("samsung")) {
                            return new g();
                        }
                        if (a()) {
                            return new b();
                        }
                        if (!str.equalsIgnoreCase("meizu") && !str.equalsIgnoreCase("mblu")) {
                            return null;
                        }
                        return new d();
                    }
                    return new c();
                }
                return new f();
            }
            return new i();
        }
        return new b();
    }
}
