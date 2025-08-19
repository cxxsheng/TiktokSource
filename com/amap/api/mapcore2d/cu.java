package com.amap.api.mapcore2d;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes41.dex */
public class cu {
    public static String a = "";
    public static String b = "";
    public static boolean c = false;
    public static String d = "";
    public static boolean e = false;
    public static int f = -1;
    public static String g = "";
    public static String h = "";
    public static String i = null;
    public static boolean j = false;
    public static String k = "";
    public static String l = "";

    /* renamed from: m, reason: collision with root package name */
    public static String f5190m = "";
    public static String n = "";
    public static String o = "";
    public static String p = "";
    public static boolean q = false;
    public static long r = 0;
    public static int s = 0;

    /* renamed from: t, reason: collision with root package name */
    public static String f5191t = null;
    public static String u = "";

    public static int com_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getBaseStationId(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100901, cdmaCellLocation)) {
            return cdmaCellLocation.getBaseStationId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100901, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getBaseStationId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1775896703);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100901, "android/telephony/cdma/CdmaCellLocation", "getBaseStationId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getBaseStationId();
    }

    public static int com_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getNetworkId(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100905, cdmaCellLocation)) {
            return cdmaCellLocation.getNetworkId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100905, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getNetworkId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1775896703);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100905, "android/telephony/cdma/CdmaCellLocation", "getNetworkId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getNetworkId();
    }

    public static int com_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getSystemId(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100904, cdmaCellLocation)) {
            return cdmaCellLocation.getSystemId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100904, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getSystemId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1775896703);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100904, "android/telephony/cdma/CdmaCellLocation", "getSystemId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getSystemId();
    }

    public static int com_amap_api_mapcore2d_cu_1775896703_android_telephony_gsm_GsmCellLocation_getCid(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation)) {
            return gsmCellLocation.getCid();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation, objArr)) {
            return gsmCellLocation.getCid();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1775896703);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100906, "android/telephony/gsm/GsmCellLocation", "getCid", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getCid();
    }

    public static int com_amap_api_mapcore2d_cu_1775896703_android_telephony_gsm_GsmCellLocation_getLac(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation)) {
            return gsmCellLocation.getLac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation, objArr)) {
            return gsmCellLocation.getLac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1775896703);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100907, "android/telephony/gsm/GsmCellLocation", "getLac", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getLac();
    }

    public static String com_amap_api_mapcore2d_cu_454379615_android_telephony_TelephonyManager_getSimOperatorName(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102147, telephonyManager)) {
            return telephonyManager.getSimOperatorName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102147, telephonyManager, objArr)) {
            return telephonyManager.getSimOperatorName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(454379615);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String simOperatorName = telephonyManager.getSimOperatorName();
        heliosApiHook.postInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, simOperatorName, extraInfo, true);
        return simOperatorName;
    }

    public static String com_amap_api_mapcore2d_cu_454379652_android_provider_Settings$System_getString(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(102003, Settings.System.class)) {
            return Settings.System.getString(contentResolver, str);
        }
        Object[] objArr = {contentResolver, str};
        if (HeliosOptimize.shouldSkip(102003, Settings.System.class, objArr)) {
            return Settings.System.getString(contentResolver, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(454379652);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.System.getString(contentResolver, str);
        heliosApiHook.postInvoke(102003, "android/provider/Settings$System", "getString", Settings.System.class, objArr, string, extraInfo, true);
        return string;
    }

    public static String com_amap_api_mapcore2d_cu_454379656_android_net_wifi_ScanResult_BSSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101103, scanResult)) {
            return scanResult.BSSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101103, scanResult, objArr)) {
            return scanResult.BSSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(454379656);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = scanResult.BSSID;
        heliosApiHook.postInvoke(101103, "android/net/wifi/ScanResult", "BSSID", scanResult, objArr, str, extraInfo, true);
        return str;
    }

    public static int com_amap_api_mapcore2d_cu_907278555_android_os_StatFs_getBlockCount(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104014, statFs)) {
            return statFs.getBlockCount();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104014, statFs, objArr)) {
            return statFs.getBlockCount();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(907278555);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int blockCount = statFs.getBlockCount();
        heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, Integer.valueOf(blockCount), extraInfo, true);
        return blockCount;
    }

    public static long com_amap_api_mapcore2d_cu_907278555_android_os_StatFs_getBlockCountLong(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104015, statFs)) {
            return statFs.getBlockCountLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104015, statFs, objArr)) {
            return statFs.getBlockCountLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(907278555);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long blockCountLong = statFs.getBlockCountLong();
        heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, Long.valueOf(blockCountLong), extraInfo, true);
        return blockCountLong;
    }

    public static String a() {
        return i;
    }

    public static void b() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(TrafficStats.class.getDeclaredMethod("setThreadStatsTag", Integer.TYPE), null, new Object[]{40964});
        } catch (Throwable unused) {
        }
    }

    public static long c() {
        long j2 = r;
        if (j2 != 0) {
            return j2;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
            r = ((com_amap_api_mapcore2d_cu_907278555_android_os_StatFs_getBlockCountLong(statFs) * statFs.getBlockSizeLong()) / Config.DEFAULT_MAX_FILE_LENGTH) + ((com_amap_api_mapcore2d_cu_907278555_android_os_StatFs_getBlockCountLong(statFs2) * statFs2.getBlockSizeLong()) / Config.DEFAULT_MAX_FILE_LENGTH);
        } catch (Throwable unused) {
        }
        return r;
    }

    public static String d() {
        if (!TextUtils.isEmpty(f5191t)) {
            return f5191t;
        }
        String property = System.getProperty("os.arch");
        f5191t = property;
        return property;
    }

    public static String e() {
        try {
            Iterator it = Collections.list(DeviceInfoProxy.getNetworkInterfaces(TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_e_java_net_NetworkInterface_getNetworkInterfaces"))).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = DeviceInfoProxy.getHardwareAddress(networkInterface, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_e_java_net_NetworkInterface_getHardwareAddress"));
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : hardwareAddress) {
                        String upperCase = Integer.toHexString(b2 & 255).toUpperCase();
                        if (upperCase.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(upperCase);
                        sb.append(Constants.COLON_SEPARATOR);
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static int q(Context context) {
        try {
            return G(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static int r(Context context) {
        try {
            return D(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String x(Context context) {
        try {
            return B(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String z(Context context) {
        try {
            return C(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static ConnectivityManager E(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    public static TelephonyManager H(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    public static String c(Context context) {
        try {
            return C(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static int e(Context context) {
        try {
            return G(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public static int f(Context context) {
        try {
            return D(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public static String g(Context context) {
        try {
            return B(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static String F(Context context) {
        String strX = x(context);
        if (strX != null && strX.length() >= 5) {
            return strX.substring(3, 5);
        }
        return "";
    }

    public static String d(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            return F(context);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static String o(Context context) {
        try {
            TelephonyManager telephonyManagerH = H(context);
            if (telephonyManagerH == null) {
                return "";
            }
            String networkOperator = telephonyManagerH.getNetworkOperator();
            if (TextUtils.isEmpty(networkOperator) || networkOperator.length() < 3) {
                return "";
            }
            return networkOperator.substring(0, 3);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String p(Context context) {
        try {
            TelephonyManager telephonyManagerH = H(context);
            if (telephonyManagerH == null) {
                return "";
            }
            String networkOperator = telephonyManagerH.getNetworkOperator();
            if (TextUtils.isEmpty(networkOperator) || networkOperator.length() < 3) {
                return "";
            }
            return networkOperator.substring(3);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static NetworkInfo s(Context context) {
        ConnectivityManager connectivityManagerE;
        if (!a(context, db.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerE = E(context)) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManagerE);
    }

    public static String t(Context context) {
        try {
            NetworkInfo networkInfoS = s(context);
            if (networkInfoS == null) {
                return null;
            }
            return DeviceInfoProxy.getExtraInfo(networkInfoS, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_t_android_net_NetworkInfo_getExtraInfo"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String C(Context context) {
        if (!a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return null;
        }
        TelephonyManager telephonyManagerH = H(context);
        if (telephonyManagerH == null) {
            return "";
        }
        String strCom_amap_api_mapcore2d_cu_454379615_android_telephony_TelephonyManager_getSimOperatorName = com_amap_api_mapcore2d_cu_454379615_android_telephony_TelephonyManager_getSimOperatorName(telephonyManagerH);
        if (TextUtils.isEmpty(strCom_amap_api_mapcore2d_cu_454379615_android_telephony_TelephonyManager_getSimOperatorName)) {
            return DeviceInfoProxy.getNetworkOperatorName(telephonyManagerH, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_C_android_telephony_TelephonyManager_getNetworkOperatorName"));
        }
        return strCom_amap_api_mapcore2d_cu_454379615_android_telephony_TelephonyManager_getSimOperatorName;
    }

    public static int D(Context context) {
        ConnectivityManager connectivityManagerE;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        if (context == null || !a(context, db.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerE = E(context)) == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManagerE)) == null) {
            return -1;
        }
        return networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
    }

    public static int G(Context context) {
        TelephonyManager telephonyManagerH;
        if (!a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) || (telephonyManagerH = H(context)) == null) {
            return -1;
        }
        return DeviceInfoProxy.getNetworkType(telephonyManagerH, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_G_android_telephony_TelephonyManager_getNetworkType")).intValue();
    }

    public static String a(Context context) {
        try {
            if (!TextUtils.isEmpty(d)) {
                return d;
            }
            da daVarA = dj.a();
            if (ef.a(context, daVarA)) {
                Class clsA = ef.a(context, daVarA, db.c("WY29tLmFtYXAuYXBpLmFpdW5ldC5OZXRSZXVlc3RQYXJhbQ"));
                if (clsA != null) {
                    d = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsA.getMethod("getAdiuExtras", new Class[0]), clsA, new Object[0]);
                }
                return d;
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String j(Context context) {
        if (!TextUtils.isEmpty(k)) {
            return k;
        }
        try {
            String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), db.c(new String(dj.a(13))));
            k = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
            if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString == null) {
                return "";
            }
            return strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
        } catch (Throwable unused) {
            return k;
        }
    }

    public static String k(Context context) {
        WifiManager wifiManager;
        if (context == null) {
            return "";
        }
        try {
            if (!a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) || (wifiManager = (WifiManager) context.getSystemService("wifi")) == null || !wifiManager.isWifiEnabled()) {
                return "";
            }
            return DeviceInfoProxy.getBSSID(DeviceInfoProxy.getConnectionInfo(wifiManager, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_k_android_net_wifi_WifiManager_getConnectionInfo")), TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_k_android_net_wifi_WifiInfo_getBSSID"));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int y(Context context) {
        int i2 = s;
        if (i2 != 0) {
            return i2;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        int i3 = ((int) (memoryInfo.totalMem / 1024)) / 1024;
        s = i3;
        return i3;
    }

    public static String B(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        String str = u;
        if (str != null && !"".equals(str)) {
            return u;
        }
        if (!a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return u;
        }
        TelephonyManager telephonyManagerH = H(context);
        if (telephonyManagerH == null) {
            return "";
        }
        Method methodA = db.a(telephonyManagerH.getClass(), "UZ2V0U3Vic2NyaWJlcklk", (Class<?>[]) new Class[0]);
        if (methodA != null) {
            u = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodA, telephonyManagerH, new Object[0]);
        }
        if (u == null) {
            u = "";
        }
        return u;
    }

    public static List<ScanResult> a(List<ScanResult> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size - 1; i2++) {
            for (int i3 = 1; i3 < size - i2; i3++) {
                int i4 = i3 - 1;
                if (list.get(i4).level > list.get(i3).level) {
                    ScanResult scanResult = list.get(i4);
                    list.set(i4, list.get(i3));
                    list.set(i3, scanResult);
                }
            }
        }
        return list;
    }

    public static String b(final Context context) {
        try {
            if (!TextUtils.isEmpty(b)) {
                return b;
            }
            da daVarA = dj.a();
            if (daVarA == null) {
                return null;
            }
            if (ef.a(context, daVarA)) {
                final Class clsA = ef.a(context, daVarA, db.c("WY29tLmFtYXAuYXBpLmFpdW5ldC5OZXRSZXVlc3RQYXJhbQ"));
                if (clsA == null) {
                    return b;
                }
                String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsA.getMethod("getADIU", Context.class), clsA, new Object[]{context});
                if (!TextUtils.isEmpty(str)) {
                    b = str;
                    return str;
                }
                if (!j) {
                    j = true;
                    Cdo.d().submit(new Runnable() { // from class: com.amap.api.mapcore2d.cu.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Map map = (Map) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsA.getMethod("getGetParams", new Class[0]), clsA, new Object[0]);
                                if (map == null) {
                                    return;
                                }
                                String str2 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsA.getMethod("getPostParam", String.class, String.class, String.class, String.class), clsA, new Object[]{cu.h(context), cu.v(context), cu.m(context), cu.x(context)});
                                if (TextUtils.isEmpty(str2)) {
                                    return;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsA.getMethod("parseResult", Context.class, String.class), clsA, new Object[]{context, new String(er.a().a(new eq(str2.getBytes(), map)))});
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    return "";
                }
                return "";
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String h(Context context) {
        String str;
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            str = a;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return a;
        }
        if (a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
            a = com_amap_api_mapcore2d_cu_454379652_android_provider_Settings$System_getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        String str2 = a;
        if (str2 != null && !"".equals(str2)) {
            return a;
        }
        try {
            a = A(context);
        } catch (Throwable unused2) {
        }
        String str3 = a;
        if (str3 == null) {
            return "";
        }
        return str3;
    }

    public static String i(Context context) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            return "";
        }
        if (!TextUtils.isEmpty(l)) {
            return l;
        }
        if (!a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return "";
        }
        if (i2 >= 26) {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(db.a(Build.class, "MZ2V0U2VyaWFs", (Class<?>[]) new Class[0]), Build.class, new Object[0]);
        }
        l = DeviceInfoProxy.getSerial(TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_i_android_os_Build_SERIAL"));
        String str = l;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String l(Context context) {
        StringBuilder sb = new StringBuilder();
        if (context != null) {
            if (a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (wifiManager == null) {
                    return "";
                }
                if (wifiManager.isWifiEnabled()) {
                    List<ScanResult> scanResults = DeviceInfoProxy.getScanResults(wifiManager, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_l_android_net_wifi_WifiManager_getScanResults"));
                    if (scanResults != null && scanResults.size() != 0) {
                        a(scanResults);
                        boolean z = true;
                        for (int i2 = 0; i2 < scanResults.size() && i2 < 7; i2++) {
                            ScanResult scanResult = scanResults.get(i2);
                            if (z) {
                                z = false;
                            } else {
                                sb.append(";");
                            }
                            sb.append(com_amap_api_mapcore2d_cu_454379656_android_net_wifi_ScanResult_BSSID(scanResult));
                        }
                    } else {
                        return sb.toString();
                    }
                }
                return sb.toString();
            }
        }
        return sb.toString();
    }

    public static String m(Context context) {
        String str;
        try {
            str = f5190m;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f5190m;
        }
        if (!a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
            return f5190m;
        }
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (wifiManager == null) {
            return "";
        }
        f5190m = DeviceInfoProxy.getMacAddress(DeviceInfoProxy.getConnectionInfo(wifiManager, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_m_android_net_wifi_WifiManager_getConnectionInfo")), TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_m_android_net_wifi_WifiInfo_getMacAddress"));
        if (db.c("YMDI6MDA6MDA6MDA6MDA6MDA").equals(f5190m) || db.c("YMDA6MDA6MDA6MDA6MDA6MDA").equals(f5190m)) {
            f5190m = e();
        }
        return f5190m;
    }

    public static String u(Context context) {
        String str;
        StringBuilder sb;
        try {
            str = n;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return n;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        if (i3 > i2) {
            sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append("*");
            sb.append(i3);
        } else {
            sb = StringBuilderCache.get();
            sb.append(i3);
            sb.append("*");
            sb.append(i2);
        }
        n = StringBuilderCache.release(sb);
        return n;
    }

    public static String v(Context context) {
        int i2;
        try {
            i2 = Build.VERSION.SDK_INT;
        } catch (Throwable unused) {
        }
        if (i2 >= 29) {
            return "";
        }
        String str = o;
        if (str != null && !"".equals(str)) {
            return o;
        }
        if (!a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return o;
        }
        TelephonyManager telephonyManagerH = H(context);
        if (telephonyManagerH == null) {
            return "";
        }
        Method methodA = db.a(telephonyManagerH.getClass(), "QZ2V0RGV2aWNlSWQ", (Class<?>[]) new Class[0]);
        if (i2 >= 26) {
            methodA = db.a(telephonyManagerH.getClass(), "QZ2V0SW1laQ==", (Class<?>[]) new Class[0]);
        }
        if (methodA != null) {
            o = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodA, telephonyManagerH, new Object[0]);
        }
        if (o == null) {
            o = "";
        }
        return o;
    }

    public static String w(Context context) {
        String str;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            return "";
        }
        try {
            str = p;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return p;
        }
        if (!a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return p;
        }
        TelephonyManager telephonyManagerH = H(context);
        if (telephonyManagerH == null) {
            return "";
        }
        if (i2 >= 26) {
            Method methodA = db.a(telephonyManagerH.getClass(), "QZ2V0TWVpZA==", (Class<?>[]) new Class[0]);
            if (methodA != null) {
                p = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodA, telephonyManagerH, new Object[0]);
            }
            if (p == null) {
                p = "";
            }
        }
        return p;
    }

    public static String A(Context context) {
        FileInputStream fileInputStream = null;
        try {
            if (db.a(context, "android.permission.READ_EXTERNAL_STORAGE") && "mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(absolutePath);
                sb.append("/.UTSystemConfig/Global/Alvin2.xml");
                File file = new File(StringBuilderCache.release(sb));
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    xmlPullParserNewPullParser.setInput(fileInputStream2, "utf-8");
                    boolean z = false;
                    for (int eventType = xmlPullParserNewPullParser.getEventType(); 1 != eventType; eventType = xmlPullParserNewPullParser.next()) {
                        if (eventType != 2) {
                            if (eventType != 3) {
                                if (eventType == 4 && z) {
                                    String text = xmlPullParserNewPullParser.getText();
                                    try {
                                        fileInputStream2.close();
                                    } catch (Throwable unused) {
                                    }
                                    return text;
                                }
                            } else {
                                z = false;
                            }
                        } else if (xmlPullParserNewPullParser.getAttributeCount() > 0) {
                            int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                            for (int i2 = 0; i2 < attributeCount; i2++) {
                                String attributeValue = xmlPullParserNewPullParser.getAttributeValue(i2);
                                if ("UTDID2".equals(attributeValue) || "UTDID".equals(attributeValue)) {
                                    z = true;
                                }
                            }
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream == null) {
                        return "";
                    }
                    fileInputStream.close();
                    return "";
                }
            }
            if (fileInputStream == null) {
                return "";
            }
        } catch (Throwable unused3) {
        }
        try {
            fileInputStream.close();
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    public static String[] n(Context context) {
        if (a(context, db.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) && a(context, db.c("EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04="))) {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return new String[]{"", ""};
            }
            CellLocation cellLocation = DeviceInfoProxy.getCellLocation(telephonyManager, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_cu_n_android_telephony_TelephonyManager_getCellLocation"));
            if (cellLocation instanceof GsmCellLocation) {
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                int iCom_amap_api_mapcore2d_cu_1775896703_android_telephony_gsm_GsmCellLocation_getCid = com_amap_api_mapcore2d_cu_1775896703_android_telephony_gsm_GsmCellLocation_getCid(gsmCellLocation);
                int iCom_amap_api_mapcore2d_cu_1775896703_android_telephony_gsm_GsmCellLocation_getLac = com_amap_api_mapcore2d_cu_1775896703_android_telephony_gsm_GsmCellLocation_getLac(gsmCellLocation);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iCom_amap_api_mapcore2d_cu_1775896703_android_telephony_gsm_GsmCellLocation_getLac);
                sb.append("||");
                sb.append(iCom_amap_api_mapcore2d_cu_1775896703_android_telephony_gsm_GsmCellLocation_getCid);
                return new String[]{StringBuilderCache.release(sb), "gsm"};
            }
            if (cellLocation instanceof CdmaCellLocation) {
                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                int iCom_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getSystemId = com_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getSystemId(cdmaCellLocation);
                int iCom_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getNetworkId = com_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getNetworkId(cdmaCellLocation);
                int iCom_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getBaseStationId = com_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getBaseStationId(cdmaCellLocation);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iCom_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getSystemId);
                sb2.append("||");
                sb2.append(iCom_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getNetworkId);
                sb2.append("||");
                sb2.append(iCom_amap_api_mapcore2d_cu_1775896703_android_telephony_cdma_CdmaCellLocation_getBaseStationId);
                return new String[]{StringBuilderCache.release(sb2), "cdma"};
            }
            return new String[]{"", ""};
        }
        return new String[]{"", ""};
    }

    public static boolean a(Context context, String str) {
        if (context != null && context.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static String a(Context context, String str, boolean z) {
        int i2;
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            if (!TextUtils.isEmpty(g)) {
                return g;
            }
            if (!z && (i2 = f) >= 0 && i2 < 2) {
                return "";
            }
            TelephonyManager telephonyManagerH = H(context);
            if (f == -1) {
                Method methodA = db.a(TelephonyManager.class, "UZ2V0UGhvbmVDb3VudA=", (Class<?>[]) new Class[0]);
                if (methodA != null) {
                    try {
                        f = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodA, telephonyManagerH, new Object[0])).intValue();
                    } catch (Throwable unused) {
                        f = 0;
                    }
                } else {
                    f = 0;
                }
            }
            if (!z && f <= 1) {
                return "";
            }
            Method methodA2 = db.a(TelephonyManager.class, "MZ2V0SW1laQ=", (Class<?>[]) new Class[]{Integer.TYPE});
            if (methodA2 == null) {
                f = 0;
                return "";
            }
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < f; i3++) {
                try {
                    sb.append((String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodA2, telephonyManagerH, new Object[]{Integer.valueOf(i3)}));
                    sb.append(str);
                } catch (Throwable unused2) {
                }
            }
            String string = sb.toString();
            if (string.length() == 0) {
                f = 0;
                return "";
            }
            String strSubstring = string.substring(0, string.length() - 1);
            g = strSubstring;
            return strSubstring;
        } catch (Throwable unused3) {
            return "";
        }
    }
}
