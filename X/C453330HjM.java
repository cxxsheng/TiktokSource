package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.LogUtils;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453330HjM {
    public static String LIZ(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101000, wifiInfo)) {
            return wifiInfo.getSSID();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101000, wifiInfo, objArr)) {
            return wifiInfo.getSSID();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1742449752);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101000, "android/net/wifi/WifiInfo", "getSSID", wifiInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101000, "android/net/wifi/WifiInfo", "getSSID", wifiInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String ssid = wifiInfo.getSSID();
        heliosApiHook.postInvoke(101000, "android/net/wifi/WifiInfo", "getSSID", wifiInfo, objArr, ssid, extraInfo, true);
        return ssid;
    }

    public static String LIZIZ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1999618582);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static Enumeration LIZJ(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1999618582);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static Enumeration LIZLLL() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1999618582);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static String LJ() {
        if (HeliosOptimize.shouldSkip(101200, Build.class)) {
            return Build.getSerial();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101200, Build.class, objArr)) {
            return Build.getSerial();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1552212246);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String serial = Build.getSerial();
        heliosApiHook.postInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, serial, extraInfo, true);
        return serial;
    }

    public static byte[] LJFF(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(101701, networkInterface)) {
            return networkInterface.getHardwareAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101701, networkInterface, objArr)) {
            return networkInterface.getHardwareAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(1626099678);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101701, "java/net/NetworkInterface", "getHardwareAddress", networkInterface, objArr, "byte[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (byte[]) resultPreInvoke.getReturnValue() : networkInterface.getHardwareAddress();
    }

    public static Enumeration LJI() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1626099678);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static List LJII(SubscriptionManager subscriptionManager) {
        if (HeliosOptimize.shouldSkip(102008, subscriptionManager)) {
            return subscriptionManager.getActiveSubscriptionInfoList();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102008, subscriptionManager, objArr)) {
            return subscriptionManager.getActiveSubscriptionInfoList();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(311791053);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102008, "android/telephony/SubscriptionManager", "getActiveSubscriptionInfoList", subscriptionManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : subscriptionManager.getActiveSubscriptionInfoList();
    }

    public static String LJIIIIZZ(TelephonyManager telephonyManager, int i) {
        if (HeliosOptimize.shouldSkip(101602, telephonyManager)) {
            return telephonyManager.getMeid(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101602, telephonyManager, objArr)) {
            return telephonyManager.getMeid(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/lang/String;");
        extraInfo.setHashTokenValue(644099582);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String meid = telephonyManager.getMeid(i);
        heliosApiHook.postInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager, objArr, meid, extraInfo, true);
        return meid;
    }

    public static String LJIIZILJ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"wifi.interface", "wlan0"});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.har4", "gnetint10na", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "wlan0";
        }
    }

    public static Class[] LJIILL() throws SecurityException {
        Class<?>[] parameterTypes = null;
        try {
            for (Method method : TelephonyManager.class.getDeclaredMethods()) {
                if ("getDeviceId".equals(method.getName())) {
                    parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length >= 1) {
                        LogUtils.d(LogUtils.TAG, "length:" + parameterTypes.length);
                        return parameterTypes;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.har4", "getMethodParamTypes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LogUtils.d(LogUtils.TAG, e.getMessage(), e);
        }
        return parameterTypes;
    }

    public static String LJIILJJIL(Context context) {
        if (DeviceRegisterManager.isOpenBpe() && DeviceRegisterManager.getBpeaApiCallback() != null) {
            return DeviceRegisterManager.getBpeaApiCallback().getNetworkOperator();
        }
        return ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
    }

    public static String LJIIJ(Context context) {
        if (DeviceRegisterManager.isOpenBpe() && DeviceRegisterManager.getBpeaApiCallback() != null) {
            return DeviceRegisterManager.getBpeaApiCallback().LIZLLL();
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (!HeliosOptimize.shouldSkip(102047, telephonyManager)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(102047, telephonyManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(1433135877);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, networkOperatorName, extraInfo, true);
                return networkOperatorName;
            }
        }
        return telephonyManager.getNetworkOperatorName();
    }

    public static String LJIIL(Context context) {
        if (context == null) {
            return null;
        }
        if (DeviceRegisterManager.checkPermissionBeforeCallSensitiveApi() && !C441890HEi.LIZ(context)) {
            return null;
        }
        try {
            if (DeviceRegisterManager.isOpenBpe() && DeviceRegisterManager.getBpeaApiCallback() != null) {
                return DeviceRegisterManager.getBpeaApiCallback().getDeviceId();
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDeviceId_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getDeviceId((TelephonyManager) context.getSystemService("phone"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.har4", "gdevid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String LJIJ(Context context) {
        boolean z;
        String serial = null;
        if (context == null) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && context.getApplicationInfo().targetSdkVersion >= 26 && DeviceRegisterManager.checkPermissionBeforeCallSensitiveApi() && !C441890HEi.LIZ(context)) {
            return null;
        }
        InterfaceC453340HjN bpeaApiCallback = DeviceRegisterManager.getBpeaApiCallback();
        if (DeviceRegisterManager.isOpenBpe() && bpeaApiCallback != null) {
            z = true;
        } else {
            z = false;
        }
        if (i >= 26 && context.getApplicationInfo().targetSdkVersion >= 26) {
            try {
                if (z) {
                    serial = bpeaApiCallback.getSerial();
                } else {
                    serial = LJ();
                }
            } catch (SecurityException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.har4", "getSerialNumber", "java/lang/SecurityException", ProfileManager.VERSION);
                LogUtils.v("hwinfo", "没有READ_PRIVILEGED_PHONE_STATE权限或者READ_PHONE_STATE权限,获取Build.SERIAL失败");
            }
        }
        if (!StringUtils.isEmpty(serial) && !TextUtils.equals(serial, "unknown")) {
            return serial;
        }
        return "";
    }

    public static String LJIJI(Context context) {
        if (DeviceRegisterManager.isOpenBpe() && DeviceRegisterManager.getBpeaApiCallback() != null) {
            return DeviceRegisterManager.getBpeaApiCallback().LJII();
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (!HeliosOptimize.shouldSkip(102023, telephonyManager)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(102023, telephonyManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(1137628216);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102023, "android/telephony/TelephonyManager", "getSimCountryIso", telephonyManager, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return (String) resultPreInvoke.getReturnValue();
                }
            }
        }
        return telephonyManager.getSimCountryIso();
    }

    public static WifiInfo LJIJJLI(Context context) {
        boolean z;
        WifiInfo wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo;
        String strLIZ;
        if (context == null) {
            return null;
        }
        try {
            InterfaceC453340HjN bpeaApiCallback = DeviceRegisterManager.getBpeaApiCallback();
            if (DeviceRegisterManager.isOpenBpe() && bpeaApiCallback != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo = bpeaApiCallback.LJIIIIZZ();
                strLIZ = bpeaApiCallback.LJIIJJI(wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo);
            } else {
                wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo((WifiManager) context.getApplicationContext().getSystemService("wifi"));
                strLIZ = LIZ(wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.har4", "gwifi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity"), 1).getState() != NetworkInfo.State.CONNECTED || strLIZ == null) {
            return null;
        }
        return wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo;
    }

    public static JSONArray LJIILLIIL(Context context) {
        boolean z;
        String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei;
        String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei2;
        String strLJIIIIZZ;
        String strLJIIJ;
        if (DeviceRegisterManager.checkPermissionBeforeCallSensitiveApi() && !C441890HEi.LIZ(context)) {
            return new JSONArray();
        }
        InterfaceC453340HjN bpeaApiCallback = DeviceRegisterManager.getBpeaApiCallback();
        if (DeviceRegisterManager.isOpenBpe() && bpeaApiCallback != null) {
            z = true;
        } else {
            z = false;
        }
        JSONArray jSONArray = new JSONArray();
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                if (z) {
                    strLJIIJ = bpeaApiCallback.LJIIJ();
                } else {
                    strLJIIJ = LJIIIIZZ(telephonyManager, 0);
                }
                jSONArray.put(LJIIIZ(0, strLJIIJ, "meid"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.har4", "getMultiImei", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            try {
                if (z) {
                    strLJIIIIZZ = bpeaApiCallback.LJIIIZ();
                } else {
                    strLJIIIIZZ = LJIIIIZZ(telephonyManager, 1);
                }
                jSONArray.put(LJIIIZ(1, strLJIIIIZZ, "meid"));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.dev4.ut.har4", "getMultiImei", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            try {
                if (z) {
                    strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei2 = bpeaApiCallback.LJFF();
                } else {
                    strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei(telephonyManager, 0);
                }
                jSONArray.put(LJIIIZ(0, strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei2, "imei"));
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.dev4.ut.har4", "getMultiImei", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            try {
                if (z) {
                    strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei = bpeaApiCallback.LJ();
                } else {
                    strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei(telephonyManager, 1);
                }
                jSONArray.put(LJIIIZ(1, strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei, "imei"));
                return jSONArray;
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.dev4.ut.har4", "getMultiImei", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                return jSONArray;
            }
        }
        jSONArray.put(LJIIIZ(0, LJIIJJI(0, context), "unknown"));
        jSONArray.put(LJIIIZ(1, LJIIJJI(1, context), "unknown"));
        return jSONArray;
    }

    public static String[] LJIJJ(Context context) {
        boolean z;
        List<SubscriptionInfo> listLIZJ;
        String strCom_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getIccId;
        String[] strArr = null;
        if (context != null) {
            int i = Build.VERSION.SDK_INT;
            boolean z2 = true;
            if (i >= 30 || (i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (DeviceRegisterManager.checkPermissionBeforeCallSensitiveApi() && !C441890HEi.LIZ(context)) {
                    return null;
                }
                InterfaceC453340HjN bpeaApiCallback = DeviceRegisterManager.getBpeaApiCallback();
                if (!DeviceRegisterManager.isOpenBpe() || bpeaApiCallback == null) {
                    z2 = false;
                }
                try {
                    if (z2) {
                        listLIZJ = bpeaApiCallback.LIZJ();
                    } else {
                        listLIZJ = LJII(SubscriptionManager.from(context));
                    }
                    if (listLIZJ == null || listLIZJ.isEmpty()) {
                        return null;
                    }
                    strArr = new String[listLIZJ.size()];
                    for (int i2 = 0; i2 < listLIZJ.size(); i2++) {
                        if (z2) {
                            strCom_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getIccId = bpeaApiCallback.LIZ(listLIZJ.get(i2));
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getIccId = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getIccId(listLIZJ.get(i2));
                        }
                        strArr[i2] = strCom_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getIccId;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.dev4.ut.har4", "gsim1ser4num2", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
        return strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIILIIL(android.content.Context r23) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C453330HjM.LJIILIIL(android.content.Context):java.lang.String");
    }

    public static String LJIIJJI(int i, Context context) throws NoSuchMethodException, SecurityException {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        TelephonyManager telephonyManager;
        Method method;
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
            method = telephonyManager.getClass().getMethod("getDeviceId", LJIILL());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ut.har4", "gphoi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LogUtils.d(LogUtils.TAG, e.getMessage(), e);
        }
        if (i >= 0) {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, telephonyManager, new Object[]{Integer.valueOf(i)});
        } else {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        }
        String str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        String str2 = LogUtils.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDeviceId  deviceId=");
        sb.append(str);
        LogUtils.d(str2, StringBuilderCache.release(sb));
        return str;
    }

    public static JSONObject LJIIIZ(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("id", str);
            jSONObject.put("slot_index", i);
            jSONObject.put("type", str2);
        }
        return jSONObject;
    }
}
