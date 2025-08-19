package com.amap.api.mapcore2d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationOption;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes41.dex */
public final class gi {
    public Context a;
    public boolean b;
    public go e;
    public gn f;
    public a g;
    public gq h;
    public ConnectivityManager i;
    public gs j;
    public Inner_3dMap_locationOption l;
    public StringBuilder k = new StringBuilder();
    public String c = null;

    /* renamed from: m, reason: collision with root package name */
    public gg f5194m = null;
    public long d = 0;
    public final String n = "\"status\":\"0\"";
    public final String o = "</body></html>";

    public gi(Context context) {
        this.l = null;
        try {
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            gy.b(applicationContext);
            a(this.a);
            this.l = new Inner_3dMap_locationOption();
            if (this.e == null) {
                go goVar = new go(this.a, (WifiManager) gy.a(this.a, "wifi"));
                this.e = goVar;
                goVar.a(this.b);
            }
            if (this.f == null) {
                this.f = new gn(this.a);
            }
            if (this.h == null) {
                this.h = gq.a(this.a);
            }
            if (this.i == null) {
                this.i = (ConnectivityManager) gy.a(this.a, "connectivity");
            }
            this.j = new gs();
            c();
        } catch (Throwable th) {
            gu.a(th, "MapNetLocation", "<init>");
        }
    }

    public static gg a(gg ggVar, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return gc.a().a(ggVar);
        }
        if (strArr[0].equals("shake")) {
            return gc.a().a(ggVar);
        }
        if (strArr[0].equals("fusion")) {
            gc.a();
            gc.b(ggVar);
        }
        return ggVar;
    }

    private void a(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(db.c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.b = true;
            }
        } catch (Throwable unused) {
        }
    }

    private boolean a(long j) {
        if (gy.b() - j < 800) {
            return !gk.a(this.f5194m) || gy.a() - this.f5194m.getTime() <= ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        return false;
    }

    private void c() {
        try {
            byte b = 0;
            if (this.g == null) {
                this.g = new a(this, b);
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.a, this.g, intentFilter);
            this.e.b(false);
            this.f.f();
        } catch (Throwable th) {
            gu.a(th, "MapNetLocation", "initBroadcastListener");
        }
    }

    private gg d() {
        byte[] bArr;
        String str;
        StringBuilder sb;
        String str2;
        gg ggVar = new gg("");
        go goVar = this.e;
        if (goVar != null && goVar.g()) {
            ggVar.setErrorCode(15);
            return ggVar;
        }
        try {
            if (this.j == null) {
                this.j = new gs();
            }
            this.j.a(this.a, this.l.isNeedAddress(), this.l.isOffset(), this.f, this.e, this.i, this.c);
            gj gjVar = new gj();
            try {
                try {
                    ey eyVarA = this.h.a(this.h.a(this.a, this.j.a(), gu.a()));
                    if (eyVarA != null) {
                        bArr = eyVarA.a;
                        str = eyVarA.c;
                    } else {
                        bArr = null;
                        str = "";
                    }
                    if (bArr == null || bArr.length == 0) {
                        ggVar.setErrorCode(4);
                        this.k.append("please check the network");
                        if (!TextUtils.isEmpty(str)) {
                            this.k.append(" #csid:" + str);
                        }
                        ggVar.setLocationDetail(this.k.toString());
                        return ggVar;
                    }
                    String str3 = new String(bArr, "UTF-8");
                    if (str3.contains("\"status\":\"0\"")) {
                        return gjVar.a(str3, this.a, eyVarA);
                    }
                    if (str3.contains("</body></html>")) {
                        ggVar.setErrorCode(5);
                        go goVar2 = this.e;
                        if (goVar2 == null || !goVar2.a(this.i)) {
                            sb = this.k;
                            str2 = "request may be intercepted";
                        } else {
                            sb = this.k;
                            str2 = "make sure you are logged in to the network";
                        }
                        sb.append(str2);
                        if (!TextUtils.isEmpty(str)) {
                            this.k.append(" #csid:" + str);
                        }
                        ggVar.setLocationDetail(this.k.toString());
                        return ggVar;
                    }
                    byte[] bArrA = gp.a(bArr);
                    if (bArrA == null) {
                        ggVar.setErrorCode(5);
                        this.k.append("decrypt response data error");
                        if (!TextUtils.isEmpty(str)) {
                            this.k.append(" #csid:" + str);
                        }
                        ggVar.setLocationDetail(this.k.toString());
                        return ggVar;
                    }
                    gg ggVarA = gjVar.a(bArrA);
                    if (ggVarA == null) {
                        gg ggVar2 = new gg("");
                        ggVar2.setErrorCode(5);
                        this.k.append("location is null");
                        if (!TextUtils.isEmpty(str)) {
                            this.k.append(" #csid:" + str);
                        }
                        ggVar2.setLocationDetail(this.k.toString());
                        return ggVar2;
                    }
                    this.c = ggVarA.a();
                    if (ggVarA.getErrorCode() != 0) {
                        if (!TextUtils.isEmpty(str)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(ggVarA.getLocationDetail());
                            sb2.append(" #csid:");
                            sb2.append(str);
                            ggVarA.setLocationDetail(StringBuilderCache.release(sb2));
                        }
                        return ggVarA;
                    }
                    if (!gk.a(ggVarA)) {
                        String strB = ggVarA.b();
                        ggVarA.setErrorCode(6);
                        StringBuilder sb3 = this.k;
                        StringBuilder sb4 = new StringBuilder("location faile retype:");
                        sb4.append(ggVarA.d());
                        sb4.append(" rdesc:");
                        if (strB == null) {
                            strB = "null";
                        }
                        sb4.append(strB);
                        sb3.append(sb4.toString());
                        if (!TextUtils.isEmpty(str)) {
                            this.k.append(" #csid:" + str);
                        }
                        ggVarA.setLocationDetail(this.k.toString());
                        return ggVarA;
                    }
                    ggVarA.e();
                    if (ggVarA.getErrorCode() == 0 && ggVarA.getLocationType() == 0) {
                        if ("-5".equals(ggVarA.d()) || ProfileManager.VERSION.equals(ggVarA.d()) || "2".equals(ggVarA.d()) || "14".equals(ggVarA.d()) || "24".equals(ggVarA.d()) || GeckoXAdapter.INVALID_BUCKET_ID.equals(ggVarA.d())) {
                            ggVarA.setLocationType(5);
                        } else {
                            ggVarA.setLocationType(6);
                        }
                        this.k.append(ggVarA.d());
                        if (!TextUtils.isEmpty(str)) {
                            this.k.append(" #csid:" + str);
                        }
                        ggVarA.setLocationDetail(this.k.toString());
                    }
                    return ggVarA;
                } catch (Throwable th) {
                    gu.a(th, "MapNetLocation", "getApsLoc req");
                    ggVar.setErrorCode(4);
                    this.k.append("please check the network");
                    ggVar.setLocationDetail(this.k.toString());
                    return ggVar;
                }
            } catch (Throwable th2) {
                gu.a(th2, "MapNetLocation", "getApsLoc buildV4Dot2");
                ggVar.setErrorCode(3);
                this.k.append("buildV4Dot2 error " + th2.getMessage());
                ggVar.setLocationDetail(this.k.toString());
                return ggVar;
            }
        } catch (Throwable th3) {
            gu.a(th3, "MapNetLocation", "getApsLoc");
            this.k.append("get parames error:" + th3.getMessage());
            ggVar.setErrorCode(3);
            ggVar.setLocationDetail(this.k.toString());
            return ggVar;
        }
    }

    public final Inner_3dMap_location a() {
        if (this.k.length() > 0) {
            StringBuilder sb = this.k;
            sb.delete(0, sb.length());
        }
        if (a(this.d) && gk.a(this.f5194m)) {
            return this.f5194m;
        }
        this.d = gy.b();
        if (this.a == null) {
            this.k.append("context is null");
            Inner_3dMap_location inner_3dMap_location = new Inner_3dMap_location("");
            inner_3dMap_location.setErrorCode(1);
            inner_3dMap_location.setLocationDetail(this.k.toString());
            return inner_3dMap_location;
        }
        try {
            this.f.f();
        } catch (Throwable th) {
            gu.a(th, "MapNetLocation", "getLocation getCgiListParam");
        }
        try {
            this.e.b(true);
        } catch (Throwable th2) {
            gu.a(th2, "MapNetLocation", "getLocation getScanResultsParam");
        }
        try {
            gg ggVarD = d();
            this.f5194m = ggVarD;
            this.f5194m = a(ggVarD, new String[0]);
        } catch (Throwable th3) {
            gu.a(th3, "MapNetLocation", "getLocation getScanResultsParam");
        }
        return this.f5194m;
    }

    public final void a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        this.l = inner_3dMap_locationOption;
        if (inner_3dMap_locationOption == null) {
            this.l = new Inner_3dMap_locationOption();
        }
        try {
            go goVar = this.e;
            this.l.isWifiActiveScan();
            goVar.c(this.l.isWifiScan());
        } catch (Throwable unused) {
        }
        try {
            this.h.a(this.l.getHttpTimeOut(), this.l.getLocationProtocol().equals(Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationProtocol.HTTPS));
        } catch (Throwable unused2) {
        }
    }

    public final void b() {
        a aVar;
        this.b = false;
        this.c = null;
        try {
            Context context = this.a;
            if (context != null && (aVar = this.g) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, aVar);
            }
            gn gnVar = this.f;
            if (gnVar != null) {
                gnVar.g();
            }
            go goVar = this.e;
            if (goVar != null) {
                goVar.h();
            }
            this.g = null;
        } catch (Throwable unused) {
            this.g = null;
        }
    }

    public class a extends BroadcastReceiver {
        public AsyncContext _async_context;

        public a() {
        }

        public /* synthetic */ a(gi giVar, byte b) {
            this();
        }

        public final void com_amap_api_mapcore2d_gi$a__onReceive$___twin___(Context context, Intent intent) {
            if (context == null || intent == null) {
                return;
            }
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                    if (gi.this.e != null) {
                        gi.this.e.c();
                    }
                } else {
                    if (!action.equals("android.net.wifi.WIFI_STATE_CHANGED") || gi.this.e == null) {
                        return;
                    }
                    gi.this.e.d();
                }
            } catch (Throwable th) {
                gu.a(th, "MapNetLocation", "onReceive");
            }
        }

        public final void com_amap_api_mapcore2d_gi$a_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_amap_api_mapcore2d_gi$a_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_amap_api_mapcore2d_gi$a_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public static void com_amap_api_mapcore2d_gi$a_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(a aVar, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_amap_api_mapcore2d_gi$a_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(aVar, context, intent);
        }

        public static void com_amap_api_mapcore2d_gi$a_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(a aVar, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            aVar.com_amap_api_mapcore2d_gi$a__onReceive$___twin___(context, intent);
        }
    }
}
