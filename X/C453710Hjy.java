package X;

import android.app.Application;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.service.plug.bpea.service.BdpBpeaServiceImpl;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.bpea.entry.api.device.info.WifiInfoEntry;
import com.bytedance.bpea.entry.api.device.info.WifiManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hjy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453710Hjy extends BdpBpeaServiceImpl implements BdpBpeaDeviceInfoService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final boolean checkIsVpnOn() {
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network[] allNetworks = connectivityManager.getAllNetworks();
            Intrinsics.checkNotNullExpressionValue(allNetworks, "cm.allNetworks");
            boolean z = false;
            for (Network network : allNetworks) {
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, network);
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.isConnected() && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null && networkCapabilities.hasTransport(4)) {
                    z = true;
                }
            }
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "chisvpno", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final String getBSSID(WifiInfo wifiInfo, String str) {
        TokenCert tokenCertWith;
        String bSSIDUnsafe = null;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        if (wifiInfo != null) {
            try {
                bSSIDUnsafe = WifiInfoEntry.Companion.getBSSIDUnsafe(wifiInfo, tokenCertWith);
                return bSSIDUnsafe;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "getBSSID", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_getBSSID", tokenCertWith, e);
            }
        }
        return bSSIDUnsafe;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final List<WifiConfiguration> getConfiguredNetworks(WifiManager wifiManager, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(wifiManager, "wifiManager");
        List<WifiConfiguration> configuredNetworksUnsafe = null;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            configuredNetworksUnsafe = WifiManagerEntry.Companion.getConfiguredNetworksUnsafe(wifiManager, tokenCertWith);
            return configuredNetworksUnsafe;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "getConfiguredNetworks", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_getConfiguredNetworks", tokenCertWith, e);
            return configuredNetworksUnsafe;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final WifiInfo getConnectionInfo(WifiManager wifiManager, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(wifiManager, "wifiManager");
        WifiInfo connectionInfoUnsafe = null;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            connectionInfoUnsafe = WifiManagerEntry.Companion.getConnectionInfoUnsafe(wifiManager, tokenCertWith);
            return connectionInfoUnsafe;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "gcon12i", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_getConnectionInfo", tokenCertWith, e);
            return connectionInfoUnsafe;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final String getNetworkOperator(TelephonyManager tm, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(tm, "tm");
        String networkOperatorUnsafe = null;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            networkOperatorUnsafe = TelephonyManagerEntry.Companion.getNetworkOperatorUnsafe(tm, tokenCertWith);
            return networkOperatorUnsafe;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "gnetope2", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_getNetworkOperator", tokenCertWith, e);
            return networkOperatorUnsafe;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final String getNetworkOperatorName(TelephonyManager tm, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(tm, "tm");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            return TelephonyManagerEntry.Companion.getNetworkOperatorNameUnsafe(tm, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "gnetope2na", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_getNetworkOperatorName", tokenCertWith, e);
            return "";
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final String getSSID(WifiInfo wifiInfo, String str) {
        TokenCert tokenCertWith;
        String sSIDUnsafe = null;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        if (wifiInfo != null) {
            try {
                sSIDUnsafe = WifiInfoEntry.Companion.getSSIDUnsafe(wifiInfo, tokenCertWith);
                return sSIDUnsafe;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "gssid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_getSSID", tokenCertWith, e);
            }
        }
        return sSIDUnsafe;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final List<ScanResult> getWifiScanResult(WifiManager wifiManager, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(wifiManager, "wifiManager");
        List<ScanResult> scanResultsUnsafe = null;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            scanResultsUnsafe = WifiManagerEntry.Companion.getScanResultsUnsafe(wifiManager, tokenCertWith);
            return scanResultsUnsafe;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "getWifiScanResult", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_getWifiScanResult", tokenCertWith, e);
            return scanResultsUnsafe;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final boolean startScanWifi(WifiManager wifiManager, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(wifiManager, "wifiManager");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            return WifiManagerEntry.Companion.startScanUnsafe(wifiManager, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "startScanWifi", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_startScanWifi", tokenCertWith, e);
            return false;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final String getNetGeneration(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("phone");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            switch (getNetworkType((TelephonyManager) systemService, str)) {
            }
            return "unknown";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "gnet1gen6", "java/lang/Exception", ProfileManager.VERSION);
            return "unknown";
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final int getNetworkType(TelephonyManager tm, String str) {
        TokenCert tokenCertWith;
        Integer dataNetworkTypeUnsafe;
        Intrinsics.checkNotNullParameter(tm, "tm");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            if (Build.VERSION.SDK_INT >= 31) {
                if (!((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasPermission(hostApplication, "android.permission.READ_PHONE_STATE") || (dataNetworkTypeUnsafe = TelephonyManagerEntry.Companion.getDataNetworkTypeUnsafe(tm, tokenCertWith)) == null) {
                    return 0;
                }
                return dataNetworkTypeUnsafe.intValue();
            }
            return TelephonyManagerEntry.Companion.getNetworkTypeUnsafe(tm, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "gnetty", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_getNetworkType", tokenCertWith, e);
            return 0;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final String getNewNetType(Context context, String str) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        String netGeneration = "unknown";
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "gnenet1ty", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
            int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
            if (type != 0) {
                if (type == 1) {
                    return "wifi";
                }
                return netGeneration;
            }
            netGeneration = getNetGeneration(context, str);
            return netGeneration;
        }
        return "none";
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final String getCookie(CookieManager cookieManger, String str, String str2) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(cookieManger, "cookieManger");
        String cookieUnsafe = null;
        if (str2 != null) {
            tokenCertWith = TokenCert.Companion.with(str2);
        } else {
            tokenCertWith = null;
        }
        try {
            cookieUnsafe = CookiesManagerEntry.Companion.getCookieUnsafe(cookieManger, str, tokenCertWith);
            return cookieUnsafe;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "gcoo", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_getCookie", tokenCertWith, e);
            return cookieUnsafe;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final Sensor getDefaultSensor(SensorManager sensorManager, int i, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
        Sensor defaultSensorUnsafe = null;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            defaultSensorUnsafe = SensorEntry.Companion.getDefaultSensorUnsafe(sensorManager, i, tokenCertWith);
            return defaultSensorUnsafe;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "getDefaultSensor", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_getDefaultSensor", tokenCertWith, e);
            return defaultSensorUnsafe;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final void listenPhoneState(TelephonyManager tm, PhoneStateListener listener, int i, String str) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(tm, "tm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                listener.onCallStateChanged(0, "");
            } else {
                TelephonyManagerEntry.Companion.listenUnsafe(tm, listener, i, tokenCertWith);
            }
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "listenPhoneState", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_listen", tokenCertWith, e);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService
    public final void setCookie(CookieManager cookieManger, String str, String str2, String str3) {
        TokenCert tokenCertWith;
        Intrinsics.checkNotNullParameter(cookieManger, "cookieManger");
        if (str3 != null) {
            tokenCertWith = TokenCert.Companion.with(str3);
        } else {
            tokenCertWith = null;
        }
        try {
            CookiesManagerEntry.Companion.setCookieUnsafe(cookieManger, str, str2, tokenCertWith);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.bdp31", "setCookie", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C1804870wxW.LIZ.onEvent("BdpBpeaDeviceInfoServiceImpl_setCookie", tokenCertWith, e);
        }
    }
}
