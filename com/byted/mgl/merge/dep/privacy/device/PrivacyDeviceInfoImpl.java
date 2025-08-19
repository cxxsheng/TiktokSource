package com.byted.mgl.merge.dep.privacy.device;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class PrivacyDeviceInfoImpl implements IPrivacyDeviceInfo {
    public static final PrivacyDeviceInfoImpl INSTANCE = new PrivacyDeviceInfoImpl();

    /* renamed from: com_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_-1435781487_android_net_wifi_WifiManager_getConfiguredNetworks, reason: not valid java name */
    public static List m248xba3b2024(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(101001, wifiManager)) {
            return wifiManager.getConfiguredNetworks();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101001, wifiManager, objArr)) {
            return wifiManager.getConfiguredNetworks();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-1435781487);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101001, "android/net/wifi/WifiManager", "getConfiguredNetworks", wifiManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : wifiManager.getConfiguredNetworks();
    }

    /* renamed from: com_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_-1442198027_android_net_wifi_WifiInfo_getSSID, reason: not valid java name */
    public static String m249x95628101(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101000, wifiInfo)) {
            return wifiInfo.getSSID();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101000, wifiInfo, objArr)) {
            return wifiInfo.getSSID();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1442198027);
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

    /* renamed from: com_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_-1529998736_android_net_wifi_WifiManager_startScan, reason: not valid java name */
    public static boolean m250x9e9b2785(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102302, wifiManager)) {
            return wifiManager.startScan();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102302, wifiManager, objArr)) {
            return wifiManager.startScan();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(-1529998736);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102302, "android/net/wifi/WifiManager", "startScan", wifiManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : wifiManager.startScan();
    }

    /* renamed from: com_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_-377263564_android_telephony_TelephonyManager_getNetworkOperatorName, reason: not valid java name */
    public static String m251x9167cb05(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102047, telephonyManager)) {
            return telephonyManager.getNetworkOperatorName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102047, telephonyManager, objArr)) {
            return telephonyManager.getNetworkOperatorName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-377263564);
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

    public static List com_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_2124391867_android_net_wifi_WifiManager_getScanResults(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102300, wifiManager)) {
            return wifiManager.getScanResults();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102300, wifiManager, objArr)) {
            return wifiManager.getScanResults();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(2124391867);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102300, "android/net/wifi/WifiManager", "getScanResults", wifiManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102300, "android/net/wifi/WifiManager", "getScanResults", wifiManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ScanResult> scanResults = wifiManager.getScanResults();
        heliosApiHook.postInvoke(102300, "android/net/wifi/WifiManager", "getScanResults", wifiManager, objArr, scanResults, extraInfo, true);
        return scanResults;
    }

    public static String com_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_502198315_android_net_NetworkInfo_getExtraInfo(NetworkInfo networkInfo) {
        if (HeliosOptimize.shouldSkip(102026, networkInfo)) {
            return networkInfo.getExtraInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102026, networkInfo, objArr)) {
            return networkInfo.getExtraInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(502198315);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String extraInfo2 = networkInfo.getExtraInfo();
        heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, extraInfo2, extraInfo, true);
        return extraInfo2;
    }

    public static String com_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_581861195_android_net_wifi_WifiInfo_getBSSID(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101100, wifiInfo)) {
            return wifiInfo.getBSSID();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101100, wifiInfo, objArr)) {
            return wifiInfo.getBSSID();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(581861195);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101100, "android/net/wifi/WifiInfo", "getBSSID", wifiInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101100, "android/net/wifi/WifiInfo", "getBSSID", wifiInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String bssid = wifiInfo.getBSSID();
        heliosApiHook.postInvoke(101100, "android/net/wifi/WifiInfo", "getBSSID", wifiInfo, objArr, bssid, extraInfo, true);
        return bssid;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public List<WifiConfiguration> getConfiguredNetworks(WifiManager wifiManager, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (wifiManager != null) {
            return m248xba3b2024(wifiManager);
        }
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public WifiInfo getConnectionInfo(WifiManager wifiManager, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (wifiManager != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(wifiManager);
        }
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public int getNetworkType(TelephonyManager telephonyManager, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (telephonyManager != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager);
        }
        return -1;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public List<ScanResult> getScanResults(WifiManager wifiManager, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (wifiManager != null) {
            return com_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_2124391867_android_net_wifi_WifiManager_getScanResults(wifiManager);
        }
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public boolean startScan(WifiManager wifiManager, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (wifiManager != null) {
            return m250x9e9b2785(wifiManager);
        }
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public String getBSSID(WifiInfo wifiInfo, String token) {
        String strCom_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_581861195_android_net_wifi_WifiInfo_getBSSID;
        Intrinsics.checkNotNullParameter(token, "token");
        if (wifiInfo == null || (strCom_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_581861195_android_net_wifi_WifiInfo_getBSSID = com_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_581861195_android_net_wifi_WifiInfo_getBSSID(wifiInfo)) == null) {
            return "";
        }
        return strCom_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_581861195_android_net_wifi_WifiInfo_getBSSID;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public String getExtraInfo(NetworkInfo networkInfo, String token) {
        String strCom_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_502198315_android_net_NetworkInfo_getExtraInfo;
        Intrinsics.checkNotNullParameter(token, "token");
        if (networkInfo == null || (strCom_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_502198315_android_net_NetworkInfo_getExtraInfo = com_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_502198315_android_net_NetworkInfo_getExtraInfo(networkInfo)) == null) {
            return "";
        }
        return strCom_byted_mgl_merge_dep_privacy_device_PrivacyDeviceInfoImpl_502198315_android_net_NetworkInfo_getExtraInfo;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public String getNetworkOperator(TelephonyManager telephonyManager, String token) {
        String networkOperator;
        Intrinsics.checkNotNullParameter(token, "token");
        if (telephonyManager == null || (networkOperator = telephonyManager.getNetworkOperator()) == null) {
            return "";
        }
        return networkOperator;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public String getNetworkOperatorName(TelephonyManager telephonyManager, String token) {
        String strM251x9167cb05;
        Intrinsics.checkNotNullParameter(token, "token");
        if (telephonyManager == null || (strM251x9167cb05 = m251x9167cb05(telephonyManager)) == null) {
            return "";
        }
        return strM251x9167cb05;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public String getSSID(WifiInfo wifiInfo, String token) {
        String strM249x95628101;
        Intrinsics.checkNotNullParameter(token, "token");
        if (wifiInfo == null || (strM249x95628101 = m249x95628101(wifiInfo)) == null) {
            return "";
        }
        return strM249x95628101;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public Sensor getDefaultSensor(SensorManager sensorManager, int i, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (sensorManager != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, i);
        }
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public String getCookie(CookieManager cookieManager, String url, String token) {
        String cookie;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(token, "token");
        if (cookieManager == null || (cookie = cookieManager.getCookie(url)) == null) {
            return "";
        }
        return cookie;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo
    public void setCookie(CookieManager cookieManager, String url, String str, String token) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(token, "token");
        if (cookieManager != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(cookieManager, url, str);
        }
    }
}
