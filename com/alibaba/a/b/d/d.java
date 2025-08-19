package com.alibaba.a.b.d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ut.device.UTDevice;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes41.dex */
public class d {
    public static Map<String, String> a;

    public static synchronized Map<String, String> a(Context context) {
        Map<String, String> map = a;
        if (map != null) {
            map.put(com.alibaba.a.b.e.a.CHANNEL.toString(), b.c());
            a.put(com.alibaba.a.b.e.a.APPKEY.toString(), b.f());
            String strA = m.a(context);
            String strB = m.b(context);
            if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strB)) {
                strA = "";
                strB = "";
            }
            a.put(com.alibaba.a.b.e.a.IMEI.toString(), strA);
            a.put(com.alibaba.a.b.e.a.IMSI.toString(), strB);
            a(a, context);
            return a;
        }
        a = new HashMap();
        if (context == null) {
            return null;
        }
        try {
            String strA2 = m.a(context);
            String strB2 = m.b(context);
            if (TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strB2)) {
                strA2 = "";
                strB2 = "";
            }
            a.put(com.alibaba.a.b.e.a.IMEI.toString(), strA2);
            a.put(com.alibaba.a.b.e.a.IMSI.toString(), strB2);
            a.put(com.alibaba.a.b.e.a.BRAND.toString(), Build.BRAND);
            a.put(com.alibaba.a.b.e.a.DEVICE_MODEL.toString(), Build.MODEL);
            a.put(com.alibaba.a.b.e.a.RESOLUTION.toString(), d(context));
            a.put(com.alibaba.a.b.e.a.CHANNEL.toString(), b.c());
            a.put(com.alibaba.a.b.e.a.APPKEY.toString(), b.f());
            a.put(com.alibaba.a.b.e.a.APPVERSION.toString(), b(context));
            a.put(com.alibaba.a.b.e.a.LANGUAGE.toString(), c(context));
            a.put(com.alibaba.a.b.e.a.OS.toString(), d());
            a.put(com.alibaba.a.b.e.a.OSVERSION.toString(), c());
            a.put(com.alibaba.a.b.e.a.SDKVERSION.toString(), "2.6.4.8_for_bc_dns");
            a.put(com.alibaba.a.b.e.a.SDKTYPE.toString(), "mini");
            try {
                a.put(com.alibaba.a.b.e.a.UTDID.toString(), UTDevice.getUtdid(context));
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            a(a, context);
            return a;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Map<String, String> map, Context context) {
        try {
            String[] strArrA = l.a(context);
            map.put(com.alibaba.a.b.e.a.ACCESS.toString(), strArrA[0]);
            if (strArrA[0].equals("2G/3G")) {
                map.put(com.alibaba.a.b.e.a.ACCESS_SUBTYPE.toString(), strArrA[1]);
            } else {
                map.put(com.alibaba.a.b.e.a.ACCESS_SUBTYPE.toString(), "Unknown");
            }
        } catch (Exception unused) {
            map.put(com.alibaba.a.b.e.a.ACCESS.toString(), "Unknown");
            map.put(com.alibaba.a.b.e.a.ACCESS_SUBTYPE.toString(), "Unknown");
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            String networkOperatorName = "";
            if (telephonyManager != null && m166x4e53b6b1(telephonyManager) == 5) {
                networkOperatorName = DeviceInfoProxy.getNetworkOperatorName(telephonyManager, TokenCert.with("bpea-auto_create_com_alibaba_a_b_d_d_a_android_telephony_TelephonyManager_getNetworkOperatorName"));
            }
            map.put(com.alibaba.a.b.e.a.CARRIER.toString(), TextUtils.isEmpty(networkOperatorName) ? "Unknown" : networkOperatorName);
        } catch (Exception unused2) {
        }
    }

    public static boolean a() {
        try {
            if ((System.getProperty("java.vm.name") == null || !System.getProperty("java.vm.name").toLowerCase().contains("lemur")) && System.getProperty("ro.yunos.version") == null && TextUtils.isEmpty(r.a("ro.yunos.build.version"))) {
                return e();
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b() {
        String strA = r.a("ro.aliyun.clouduuid", "false");
        if ("false".equals(strA)) {
            strA = r.a("ro.sys.aliyun.clouduuid", "false");
        }
        return TextUtils.isEmpty(strA) ? f() : strA;
    }

    public static String b(Context context) {
        String strB = com.alibaba.a.b.b.a().b();
        if (!TextUtils.isEmpty(strB)) {
            return strB;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                return "Unknown";
            }
            a.put(com.alibaba.a.b.e.a.APPVERSION.toString(), packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
            return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
        } catch (Throwable unused) {
            return "Unknown";
        }
    }

    public static String c() throws NoSuchFieldException, SecurityException {
        String str = Build.VERSION.RELEASE;
        if (!a()) {
            return str;
        }
        String property = System.getProperty("ro.yunos.version");
        if (!TextUtils.isEmpty(property)) {
            return property;
        }
        String strG = g();
        TextUtils.isEmpty(strG);
        return strG;
    }

    public static String c(Context context) {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Throwable unused) {
            return "Unknown";
        }
    }

    /* renamed from: com_alibaba_a_b_d_d_-395816554_android_telephony_TelephonyManager_getSimState, reason: not valid java name */
    public static int m166x4e53b6b1(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102048, telephonyManager)) {
            return telephonyManager.getSimState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102048, telephonyManager, objArr)) {
            return telephonyManager.getSimState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-395816554);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }

    public static String d() {
        return (!a() || e()) ? "a" : "y";
    }

    public static String d(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            if (i > i2) {
                int i3 = i ^ i2;
                i2 ^= i3;
                i = i3 ^ i2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append("*");
            sb.append(i);
            return StringBuilderCache.release(sb);
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    public static boolean e() {
        return (TextUtils.isEmpty(r.a("ro.yunos.product.chip")) && TextUtils.isEmpty(r.a("ro.yunos.hardware"))) ? false : true;
    }

    public static String f() {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]), null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String g() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = Build.class.getDeclaredField("YUNOS_BUILD_VERSION");
            if (declaredField == null) {
                return null;
            }
            declaredField.setAccessible(true);
            return (String) declaredField.get(new String());
        } catch (Exception unused) {
            return null;
        }
    }
}
