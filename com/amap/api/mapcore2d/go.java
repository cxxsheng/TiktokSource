package com.amap.api.mapcore2d;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

/* loaded from: classes41.dex */
public final class go {
    public static long c;
    public static long d;
    public static long e;
    public static long f;
    public static long g;
    public static HashMap<String, Long> q = new HashMap<>(36);
    public static long r = 0;
    public static int s = 0;
    public WifiManager a;
    public Context h;
    public ArrayList<ScanResult> b = new ArrayList<>();
    public boolean i = false;
    public StringBuilder j = null;
    public boolean k = true;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5198m = true;
    public volatile WifiInfo v = null;
    public String n = null;
    public TreeMap<Integer, ScanResult> o = null;
    public boolean p = true;

    /* renamed from: t, reason: collision with root package name */
    public ConnectivityManager f5199t = null;
    public long w = 30000;
    public volatile boolean u = false;

    public go(Context context, WifiManager wifiManager) {
        this.a = wifiManager;
        this.h = context;
    }

    public static boolean a(int i) {
        try {
            return WifiManager.calculateSignalLevel(i, 20) > 0;
        } catch (ArithmeticException e2) {
            gu.a(e2, "Aps", "wifiSigFine");
            return true;
        }
    }

    public static boolean a(WifiInfo wifiInfo) {
        return (wifiInfo == null || TextUtils.isEmpty(DeviceInfoProxy.getSSID(wifiInfo, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_go_a_android_net_wifi_WifiInfo_getSSID"))) || !gy.a(DeviceInfoProxy.getBSSID(wifiInfo, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_go_a_android_net_wifi_WifiInfo_getBSSID")))) ? false : true;
    }

    /* renamed from: com_amap_api_mapcore2d_go_-543581151_android_net_wifi_ScanResult_BSSID, reason: not valid java name */
    public static String m191x36854731(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101103, scanResult)) {
            return scanResult.BSSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101103, scanResult, objArr)) {
            return scanResult.BSSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-543581151);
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

    public static int com_amap_api_mapcore2d_go_907278681_android_net_wifi_WifiManager_getWifiState(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102305, wifiManager)) {
            return wifiManager.getWifiState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102305, wifiManager, objArr)) {
            return wifiManager.getWifiState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(907278681);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102305, "android/net/wifi/WifiManager", "getWifiState", wifiManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : wifiManager.getWifiState();
    }

    public static String com_amap_api_mapcore2d_go_907278698_android_net_wifi_ScanResult_BSSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101103, scanResult)) {
            return scanResult.BSSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101103, scanResult, objArr)) {
            return scanResult.BSSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(907278698);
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

    public static String com_amap_api_mapcore2d_go_907278698_android_net_wifi_ScanResult_SSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101005, scanResult)) {
            return scanResult.SSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101005, scanResult, objArr)) {
            return scanResult.SSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(907278698);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = scanResult.SSID;
        heliosApiHook.postInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, str, extraInfo, true);
        return str;
    }

    public static void com_amap_api_mapcore2d_go_907278698_android_net_wifi_ScanResult_SSID(ScanResult scanResult, String str) {
        if (HeliosOptimize.shouldSkip(101005, scanResult)) {
            scanResult.SSID = str;
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101005, scanResult, objArr)) {
            scanResult.SSID = str;
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(907278698);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            resultPreInvoke.getReturnValue();
        } else {
            scanResult.SSID = str;
            heliosApiHook.postInvoke(101005, "android/net/wifi/ScanResult", "SSID", scanResult, objArr, null, extraInfo, true);
        }
    }

    private void d(boolean z) {
        this.k = z;
        this.l = true;
        this.f5198m = true;
        this.w = 30000L;
    }

    public static String i() {
        return String.valueOf(gy.b() - f);
    }

    private List<ScanResult> j() {
        WifiManager wifiManager = this.a;
        if (wifiManager != null) {
            try {
                List<ScanResult> scanResults = DeviceInfoProxy.getScanResults(wifiManager, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_go_j_android_net_wifi_WifiManager_getScanResults"));
                HashMap<String, Long> map = new HashMap<>(36);
                for (ScanResult scanResult : scanResults) {
                    map.put(m191x36854731(scanResult), Long.valueOf(scanResult.timestamp));
                }
                if (q.isEmpty() || !q.equals(map)) {
                    q = map;
                    r = gy.b();
                }
                this.n = null;
                return scanResults;
            } catch (SecurityException e2) {
                this.n = e2.getMessage();
                return null;
            } catch (Throwable th) {
                this.n = null;
                gu.a(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    private WifiInfo k() {
        try {
            WifiManager wifiManager = this.a;
            if (wifiManager != null) {
                return DeviceInfoProxy.getConnectionInfo(wifiManager, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_go_k_android_net_wifi_WifiManager_getConnectionInfo"));
            }
            return null;
        } catch (Throwable th) {
            gu.a(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    private int l() {
        WifiManager wifiManager = this.a;
        if (wifiManager != null) {
            return com_amap_api_mapcore2d_go_907278681_android_net_wifi_WifiManager_getWifiState(wifiManager);
        }
        return 4;
    }

    private boolean m() {
        long jB = gy.b() - c;
        if (jB < 4900) {
            return false;
        }
        if (n() && jB < 9900) {
            return false;
        }
        if (s > 1) {
            long jB2 = this.w;
            if (jB2 == 30000) {
                jB2 = gt.b() != -1 ? gt.b() : 30000L;
            }
            if (Build.VERSION.SDK_INT >= 28 && jB < jB2) {
                return false;
            }
        }
        if (this.a == null) {
            return false;
        }
        c = gy.b();
        int i = s;
        if (i < 2) {
            s = i + 1;
        }
        return DeviceInfoProxy.startScan(this.a, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_go_m_android_net_wifi_WifiManager_startScan")).booleanValue();
    }

    private boolean n() {
        if (this.f5199t == null) {
            this.f5199t = (ConnectivityManager) gy.a(this.h, "connectivity");
        }
        return a(this.f5199t);
    }

    private boolean o() {
        if (this.a == null) {
            return false;
        }
        return gy.c(this.h);
    }

    private void p() {
        String strValueOf;
        ArrayList<ScanResult> arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (gy.b() - f > 3600000) {
            b();
        }
        if (this.o == null) {
            this.o = new TreeMap<>(Collections.reverseOrder());
        }
        this.o.clear();
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            ScanResult scanResult = this.b.get(i);
            if (gy.a(scanResult != null ? com_amap_api_mapcore2d_go_907278698_android_net_wifi_ScanResult_BSSID(scanResult) : "") && (size <= 20 || a(scanResult.level))) {
                if (!TextUtils.isEmpty(com_amap_api_mapcore2d_go_907278698_android_net_wifi_ScanResult_SSID(scanResult))) {
                    strValueOf = "<unknown ssid>".equals(com_amap_api_mapcore2d_go_907278698_android_net_wifi_ScanResult_SSID(scanResult)) ? "unkwn" : String.valueOf(i);
                    this.o.put(Integer.valueOf((scanResult.level * 25) + i), scanResult);
                }
                com_amap_api_mapcore2d_go_907278698_android_net_wifi_ScanResult_SSID(scanResult, strValueOf);
                this.o.put(Integer.valueOf((scanResult.level * 25) + i), scanResult);
            }
        }
        this.b.clear();
        Iterator<ScanResult> it = this.o.values().iterator();
        while (it.hasNext()) {
            this.b.add(it.next());
        }
        this.o.clear();
    }

    private void q() {
        if (t()) {
            long jB = gy.b();
            if (jB - d >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                this.b.clear();
                g = f;
            }
            r();
            if (jB - d >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                int i = 20;
                while (f == g) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                    i--;
                    if (i <= 0) {
                        return;
                    }
                }
            }
        }
    }

    private void r() {
        if (t()) {
            try {
                if (m()) {
                    e = gy.b();
                }
            } catch (Throwable th) {
                gu.a(th, "WifiManager", "wifiScan");
            }
        }
    }

    private void s() {
        List<ScanResult> listJ;
        if (g != f) {
            try {
                listJ = j();
            } catch (Throwable th) {
                gu.a(th, "WifiManager", "updateScanResult");
                listJ = null;
            }
            g = f;
            if (listJ == null) {
                this.b.clear();
            } else {
                this.b.clear();
                this.b.addAll(listJ);
            }
        }
    }

    private boolean t() {
        boolean zO = o();
        this.p = zO;
        if (!zO || !this.k) {
            return false;
        }
        if (e != 0) {
            if (gy.b() - e < 4900 || gy.b() - f < 1500) {
                return false;
            }
            gy.b();
        }
        return true;
    }

    public final ArrayList<ScanResult> a() {
        if (this.b == null) {
            return null;
        }
        ArrayList<ScanResult> arrayList = new ArrayList<>();
        if (!this.b.isEmpty()) {
            arrayList.addAll(this.b);
        }
        return arrayList;
    }

    public final void a(boolean z) {
        Context context = this.h;
        if (!gt.a() || !this.f5198m || this.a == null || context == null || !z || gy.c() <= 17) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (((Integer) gw.a("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, (Class<?>[]) new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                gw.a("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, (Class<?>[]) new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
        } catch (Throwable th) {
            gu.a(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
        }
    }

    public final boolean a(ConnectivityManager connectivityManager) {
        WifiManager wifiManager = this.a;
        if (wifiManager == null) {
            return false;
        }
        try {
            if (gy.a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == 1) {
                return a(DeviceInfoProxy.getConnectionInfo(wifiManager, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_go_a_android_net_wifi_WifiManager_getConnectionInfo")));
            }
            return false;
        } catch (Throwable th) {
            gu.a(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    public final void b() {
        this.v = null;
        this.b.clear();
    }

    public final void b(boolean z) {
        if (z) {
            q();
        } else {
            r();
        }
        if (this.u) {
            this.u = false;
            b();
        }
        s();
        if (gy.b() - f > 20000) {
            this.b.clear();
        }
        d = gy.b();
        if (this.b.isEmpty()) {
            f = gy.b();
            List<ScanResult> listJ = j();
            if (listJ != null) {
                this.b.addAll(listJ);
            }
        }
        p();
    }

    public final void c() {
        if (this.a != null && gy.b() - f > 4900) {
            f = gy.b();
        }
    }

    public final void c(boolean z) {
        d(z);
    }

    public final void d() {
        int iL;
        if (this.a == null) {
            return;
        }
        try {
            iL = l();
        } catch (Throwable th) {
            gu.a(th, "Aps", "onReceive part");
            iL = 4;
        }
        if (this.b == null) {
            this.b = new ArrayList<>();
        }
        if (iL == 0 || iL == 1 || iL == 4) {
            this.u = true;
        }
    }

    public final boolean e() {
        return this.p;
    }

    public final WifiInfo f() {
        this.v = k();
        return this.v;
    }

    public final boolean g() {
        return this.i;
    }

    public final void h() {
        b();
        this.b.clear();
    }
}
