package com.amap.api.mapcore2d;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* loaded from: classes41.dex */
public final class gs {

    /* renamed from: J, reason: collision with root package name */
    public static String f5201J;
    public static String L;
    public String A;
    public String B;
    public short b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f5203m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f5204t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public int z;
    public String a = ProfileManager.VERSION;
    public ArrayList<gm> C = new ArrayList<>();
    public String D = null;
    public String E = null;
    public ArrayList<ScanResult> F = new ArrayList<>();
    public String G = null;
    public String H = null;
    public byte[] I = null;

    /* renamed from: O, reason: collision with root package name */
    public byte[] f5202O = null;
    public int P = 0;
    public String K = null;
    public String M = null;
    public String N = null;

    public static int a(String str, byte[] bArr, int i) {
        try {
        } catch (Throwable th) {
            gu.a(th, "Req", "copyContentWithByteLen");
            bArr[i] = 0;
        }
        if (TextUtils.isEmpty(str)) {
            bArr[i] = 0;
            return i + 1;
        }
        byte[] bytes = str.getBytes("GBK");
        int length = bytes.length;
        if (length > 127) {
            length = NitaOptAB.OPEN_ALL;
        }
        bArr[i] = (byte) length;
        int i2 = i + 1;
        System.arraycopy(bytes, 0, bArr, i2, length);
        return i2 + length;
    }

    private String a(String str, int i) {
        String[] strArrSplit = this.B.split("\\*")[i].split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if ("lac".equals(str)) {
            return strArrSplit[0];
        }
        if ("cellid".equals(str)) {
            return strArrSplit[1];
        }
        if ("signal".equals(str)) {
            return strArrSplit[2];
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:4:0x000c, B:10:0x001c, B:12:0x001f, B:14:0x0028, B:15:0x0030, B:6:0x000f, B:8:0x0014), top: B:19:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ":"
            java.lang.String[] r5 = r7.split(r0)
            r2 = 6
            byte[] r4 = new byte[r2]
            r3 = 0
            if (r5 == 0) goto Lf
            int r0 = r5.length     // Catch: java.lang.Throwable -> L3e
            if (r0 == r2) goto L1b
        Lf:
            java.lang.String[] r5 = new java.lang.String[r2]     // Catch: java.lang.Throwable -> L3e
            r1 = 0
        L12:
            if (r1 >= r2) goto L1b
            java.lang.String r0 = "0"
            r5[r1] = r0     // Catch: java.lang.Throwable -> L3e
            int r1 = r1 + 1
            goto L12
        L1b:
            r2 = 0
        L1c:
            int r0 = r5.length     // Catch: java.lang.Throwable -> L3e
            if (r2 >= r0) goto L50
            r0 = r5[r2]     // Catch: java.lang.Throwable -> L3e
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L3e
            r1 = 2
            if (r0 <= r1) goto L30
            r0 = r5[r2]     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = r0.substring(r3, r1)     // Catch: java.lang.Throwable -> L3e
            r5[r2] = r0     // Catch: java.lang.Throwable -> L3e
        L30:
            r1 = r5[r2]     // Catch: java.lang.Throwable -> L3e
            r0 = 16
            int r0 = java.lang.Integer.parseInt(r1, r0)     // Catch: java.lang.Throwable -> L3e
            byte r0 = (byte) r0     // Catch: java.lang.Throwable -> L3e
            r4[r2] = r0     // Catch: java.lang.Throwable -> L3e
            int r2 = r2 + 1
            goto L1c
        L3e:
            r2 = move-exception
            java.lang.String r0 = "getMacBa "
            java.lang.String r1 = r0.concat(r7)
            java.lang.String r0 = "Req"
            com.amap.api.mapcore2d.gu.a(r2, r0, r1)
            java.lang.String r0 = "00:00:00:00:00:00"
            byte[] r4 = r6.a(r0)
        L50:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.gs.a(java.lang.String):byte[]");
    }

    private String b(String str) {
        String str2 = this.A;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(">");
        if (!str2.contains(StringBuilderCache.release(sb))) {
            return "0";
        }
        String str3 = this.A;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(">");
        return this.A.substring(str3.indexOf(StringBuilderCache.release(sb2)) + str.length() + 1, this.A.indexOf("</" + str));
    }

    private void b() {
        if (TextUtils.isEmpty(this.a)) {
            this.a = "";
        }
        if (TextUtils.isEmpty(this.c)) {
            this.c = "";
        }
        if (TextUtils.isEmpty(this.d)) {
            this.d = "";
        }
        if (TextUtils.isEmpty(this.e)) {
            this.e = "";
        }
        if (TextUtils.isEmpty(this.f)) {
            this.f = "";
        }
        if (TextUtils.isEmpty(this.g)) {
            this.g = "";
        }
        if (TextUtils.isEmpty(this.h)) {
            this.h = "";
        }
        if (TextUtils.isEmpty(this.i)) {
            this.i = "";
        }
        if (TextUtils.isEmpty(this.j) || (!"0".equals(this.j) && !"2".equals(this.j))) {
            this.j = "0";
        }
        if (TextUtils.isEmpty(this.k) || (!"0".equals(this.k) && !ProfileManager.VERSION.equals(this.k))) {
            this.k = "0";
        }
        if (TextUtils.isEmpty(this.l)) {
            this.l = "";
        }
        if (TextUtils.isEmpty(this.f5203m)) {
            this.f5203m = "";
        }
        if (TextUtils.isEmpty(this.n)) {
            this.n = "";
        }
        if (TextUtils.isEmpty(this.o)) {
            this.o = "";
        }
        if (TextUtils.isEmpty(this.p)) {
            this.p = "";
        }
        if (TextUtils.isEmpty(this.q)) {
            this.q = "";
        }
        if (TextUtils.isEmpty(this.r)) {
            this.r = "";
        }
        if (TextUtils.isEmpty(this.s)) {
            this.s = "";
        }
        if (TextUtils.isEmpty(this.f5204t)) {
            this.f5204t = "";
        }
        if (TextUtils.isEmpty(this.u)) {
            this.u = "";
        }
        if (TextUtils.isEmpty(this.v)) {
            this.v = "";
        }
        if (TextUtils.isEmpty(this.w)) {
            this.w = "";
        }
        if (TextUtils.isEmpty(this.x)) {
            this.x = "";
        }
        if (TextUtils.isEmpty(this.y) || (!ProfileManager.VERSION.equals(this.y) && !"2".equals(this.y))) {
            this.y = "0";
        }
        if (!gn.a(this.z)) {
            this.z = 0;
        }
        if (TextUtils.isEmpty(this.A)) {
            this.A = "";
        }
        if (TextUtils.isEmpty(this.B)) {
            this.B = "";
        }
        if (TextUtils.isEmpty(this.E)) {
            this.E = "";
        }
        if (TextUtils.isEmpty(this.G)) {
            this.G = "";
        }
        if (TextUtils.isEmpty(this.H)) {
            this.H = "";
        }
        if (TextUtils.isEmpty(f5201J)) {
            f5201J = "";
        }
        if (this.I == null) {
            this.I = new byte[0];
        }
        if (TextUtils.isEmpty(this.N)) {
            this.N = "";
        }
    }

    public static String com_amap_api_mapcore2d_gs_908472818_android_net_wifi_ScanResult_BSSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101103, scanResult)) {
            return scanResult.BSSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101103, scanResult, objArr)) {
            return scanResult.BSSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(908472818);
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

    public static String com_amap_api_mapcore2d_gs_908472818_android_net_wifi_ScanResult_SSID(ScanResult scanResult) {
        if (HeliosOptimize.shouldSkip(101005, scanResult)) {
            return scanResult.SSID;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101005, scanResult, objArr)) {
            return scanResult.SSID;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(908472818);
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

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.net.ConnectivityManager] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.String] */
    public final void a(Context context, boolean z, boolean z2, gn gnVar, go goVar, ConnectivityManager connectivityManager, String str) {
        String str2;
        String str3;
        ?? r5;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        ConnectivityManager connectivityManager2;
        String strB;
        String string;
        ArrayList<ScanResult> arrayList;
        String strF = cq.f(context);
        int iF = gy.f();
        this.K = str;
        if (z2) {
            str2 = "api_serverSDK_130905";
            str3 = "S128DF1572465B890OE3F7A13167KLEI";
        } else {
            str2 = "UC_nlp_20131029";
            str3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        StringBuilder sb = new StringBuilder();
        int iC = gnVar.c();
        int iD = gnVar.d();
        TelephonyManager telephonyManagerE = gnVar.e();
        ArrayList<gm> arrayListA = gnVar.a();
        ArrayList<gm> arrayListB = gnVar.b();
        ArrayList<ScanResult> arrayListA2 = goVar.a();
        String str4 = ProfileManager.VERSION;
        String str5 = iD == 2 ? ProfileManager.VERSION : "0";
        if (telephonyManagerE != null) {
            if (TextUtils.isEmpty(gu.d)) {
                try {
                    gu.d = cu.v(context);
                } catch (Throwable th) {
                    gu.a(th, "Aps", "getApsReq part4");
                }
            }
            r5 = "888888888888888";
            if (TextUtils.isEmpty(gu.d) && Build.VERSION.SDK_INT < 29) {
                gu.d = "888888888888888";
            }
            if (TextUtils.isEmpty(gu.e)) {
                try {
                    gu.e = DeviceInfoProxy.getSubscriberId(telephonyManagerE, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gs_a_android_telephony_TelephonyManager_getSubscriberId"));
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    gu.a(th2, "Aps", "getApsReq part2");
                }
            }
            if (TextUtils.isEmpty(gu.e) && Build.VERSION.SDK_INT < 29) {
                gu.e = "888888888888888";
            }
        }
        try {
            r5 = connectivityManager;
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(r5);
            connectivityManager2 = r5;
        } catch (Throwable th3) {
            gu.a(th3, "Aps", "getApsReq part");
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = null;
            connectivityManager2 = r5;
        }
        boolean zA = goVar.a(connectivityManager2);
        if (gy.a(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo) != -1) {
            strB = gy.b(telephonyManagerE);
            if (zA) {
                str4 = "2";
            }
        } else {
            strB = "";
            str4 = "";
        }
        if (arrayListA.isEmpty()) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            if (iD == 1) {
                gm gmVar = arrayListA.get(0);
                sb2.delete(0, sb2.length());
                sb2.append("<mcc>");
                sb2.append(gmVar.a);
                sb2.append("</mcc>");
                sb2.append("<mnc>");
                sb2.append(gmVar.b);
                sb2.append("</mnc>");
                sb2.append("<lac>");
                sb2.append(gmVar.c);
                sb2.append("</lac>");
                sb2.append("<cellid>");
                sb2.append(gmVar.d);
                sb2.append("</cellid>");
                sb2.append("<signal>");
                sb2.append(gmVar.j);
                sb2.append("</signal>");
                string = sb2.toString();
                for (int i = 1; i < arrayListA.size(); i++) {
                    gm gmVar2 = arrayListA.get(i);
                    sb.append(gmVar2.c);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(gmVar2.d);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(gmVar2.j);
                    if (i < arrayListA.size() - 1) {
                        sb.append("*");
                    }
                }
            } else if (iD != 2) {
                string = "";
            } else {
                gm gmVar3 = arrayListA.get(0);
                sb2.delete(0, sb2.length());
                sb2.append("<mcc>");
                sb2.append(gmVar3.a);
                sb2.append("</mcc>");
                sb2.append("<sid>");
                sb2.append(gmVar3.g);
                sb2.append("</sid>");
                sb2.append("<nid>");
                sb2.append(gmVar3.h);
                sb2.append("</nid>");
                sb2.append("<bid>");
                sb2.append(gmVar3.i);
                sb2.append("</bid>");
                if (gmVar3.f > 0 && gmVar3.e > 0) {
                    sb2.append("<lon>");
                    sb2.append(gmVar3.f);
                    sb2.append("</lon>");
                    sb2.append("<lat>");
                    sb2.append(gmVar3.e);
                    sb2.append("</lat>");
                }
                sb2.append("<signal>");
                sb2.append(gmVar3.j);
                sb2.append("</signal>");
                string = sb2.toString();
            }
            sb2.delete(0, sb2.length());
        }
        if ((iC & 4) != 4 || arrayListB.isEmpty()) {
            this.C.clear();
        } else {
            this.C.clear();
            this.C.addAll(arrayListB);
        }
        StringBuilder sb3 = new StringBuilder();
        if (goVar.e()) {
            if (zA) {
                WifiInfo wifiInfoF = goVar.f();
                if (go.a(wifiInfoF)) {
                    sb3.append(DeviceInfoProxy.getBSSID(wifiInfoF, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gs_a_android_net_wifi_WifiInfo_getBSSID")));
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    int rssi = wifiInfoF.getRssi();
                    if (rssi < -128 || rssi > 127) {
                        rssi = 0;
                    }
                    sb3.append(rssi);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    String ssid = DeviceInfoProxy.getSSID(wifiInfoF, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gs_a_android_net_wifi_WifiInfo_getSSID"));
                    if (DeviceInfoProxy.getSSID(wifiInfoF, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gs_a_android_net_wifi_WifiInfo_getSSID")).getBytes("UTF-8").length >= 32) {
                        ssid = "unkwn";
                    }
                    sb3.append(ssid.replace("*", "."));
                }
            }
            if (arrayListA2 != null && (arrayList = this.F) != null) {
                arrayList.clear();
                this.F.addAll(arrayListA2);
            }
        } else {
            goVar.b();
            ArrayList<ScanResult> arrayList2 = this.F;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.b = (short) 0;
        if (!z) {
            this.b = (short) 2;
        }
        this.c = str2;
        this.d = str3;
        this.f = gy.d();
        this.g = "android" + gy.e();
        this.h = gy.b(context);
        this.i = str5;
        this.j = "0";
        this.k = "0";
        this.l = "0";
        this.f5203m = "0";
        this.n = "0";
        this.o = strF;
        this.p = gu.d;
        this.q = gu.e;
        this.s = String.valueOf(iF);
        this.f5204t = gy.d(context);
        this.v = "4.7.0";
        this.w = null;
        this.u = "";
        this.x = strB;
        this.y = str4;
        this.z = iC;
        this.A = string;
        this.B = sb.toString();
        this.D = gnVar.i();
        this.G = go.i();
        this.E = sb3.toString();
        try {
            if (TextUtils.isEmpty(f5201J)) {
                f5201J = cu.h(context);
            }
        } catch (Throwable unused2) {
        }
        try {
            if (TextUtils.isEmpty(L)) {
                L = cu.b(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(this.N)) {
                this.N = cu.i(context);
            }
        } catch (Throwable unused4) {
        }
        sb.delete(0, sb.length());
        sb3.delete(0, sb3.length());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:152|155|156|192|157|(1:159)|160|(5:206|161|163|(2:188|165)|166)|201|169|170|194|171|172|(1:174)(1:183)|175|(1:177)|178|(1:180)|181|182) */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x047e A[Catch: all -> 0x048e, TryCatch #9 {all -> 0x048e, blocks: (B:148:0x0470, B:152:0x047e, B:153:0x0481), top: B:205:0x0470 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0481 A[Catch: all -> 0x048e, TRY_LEAVE, TryCatch #9 {all -> 0x048e, blocks: (B:148:0x0470, B:152:0x047e, B:153:0x0481), top: B:205:0x0470 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04a0 A[Catch: all -> 0x04c3, TryCatch #2 {all -> 0x04c3, blocks: (B:157:0x0498, B:159:0x04a0), top: B:192:0x0498 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x020f A[PHI: r1
      0x020f: PHI (r1v41 int) = (r1v40 int), (r1v40 int), (r1v101 int) binds: [B:35:0x0156, B:37:0x015e, B:187:0x020f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0336  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] a() throws java.lang.NumberFormatException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 1339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.gs.a():byte[]");
    }
}
