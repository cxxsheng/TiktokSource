package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Looper;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0HSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445690HSy extends BroadcastReceiver {
    public static C445690HSy LJIIIIZZ;
    public int LIZ = 1000;
    public int LIZIZ = 10;
    public final Lock LIZJ = new ReentrantLock();
    public final ArrayList<WeakReference<InterfaceC445700HSz>> LIZLLL = new ArrayList<>();
    public int LJ = 0;
    public C445670HSw LJFF = null;
    public boolean LJI = false;
    public boolean LJII;
    public AsyncContext _async_context;

    public static int LIZLLL(int i) {
        if (i == 20) {
            return 4;
        }
        switch (i) {
            case 1:
            case 2:
            case 7:
            case 11:
            case 16:
                return 2;
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return 3;
            case 13:
                return 1;
            default:
                return 6;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZJ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final int LJ() {
        return this.LIZ;
    }

    public static synchronized C445690HSy LJFF() {
        if (LJIIIIZZ == null) {
            LJIIIIZZ = new C445690HSy();
        }
        return LJIIIIZZ;
    }

    public final void LJIIJ(WeakReference<InterfaceC445700HSz> weakReference) {
        if (weakReference == null) {
            return;
        }
        ((ReentrantLock) this.LIZJ).lock();
        this.LIZLLL.add(weakReference);
        ((ReentrantLock) this.LIZJ).unlock();
    }

    public final synchronized void LJIIIZ(final Context context) {
        if (this.LJ != 0) {
            return;
        }
        this.LJ = 1;
        this.LJII = C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 128L);
        ThreadMethodProxy.start(new TransmitThread(context, this) { // from class: X.0HSx
            public CallbackRunnable _d_p;
            public final WeakReference<Context> u;
            public final WeakReference<C445690HSy> v;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public final void LIZLLL() {
                if (Looper.myLooper() == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                }
                int iLIZLLL = C0HKT.LIZLLL();
                if (iLIZLLL == 1 || iLIZLLL == 2 || iLIZLLL == 3) {
                    C445690HSy.LJFF().LJI = true;
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("is wifi sensitive mode:");
                        sb.append(iLIZLLL);
                        TTVideoEngineLog.i("TTNetWorkListener", StringBuilderCache.release(sb));
                    }
                }
                C445690HSy c445690HSyLJFF = C445690HSy.LJFF();
                Context context2 = this.u.get();
                c445690HSyLJFF.getClass();
                try {
                    TTVideoEngineLog.d("TTNetWorkListener", "enter start listen");
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context2, c445690HSyLJFF, intentFilter);
                    c445690HSyLJFF.LJIIL(C445690HSy.LJI(context2));
                    if (c445690HSyLJFF.LIZ == 0) {
                        c445690HSyLJFF.LIZIZ = c445690HSyLJFF.LJIIIIZZ(context2, null);
                    }
                    C445670HSw c445670HSw = new C445670HSw(context2, c445690HSyLJFF);
                    c445690HSyLJFF.LJFF = c445670HSw;
                    if (!c445690HSyLJFF.LJI && c445670HSw.LIZ != null) {
                        try {
                            TTVideoEngineLog.d("TTNetWorkListener", "start listen signal strength");
                            c445670HSw.LIZIZ(context2, c445670HSw, 256);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.ttn5", "reg", "java/lang/Exception", ProfileManager.VERSION);
                            TTVideoEngineLog.e("TTNetWorkListener", "listen signal strength failed");
                        }
                        c445670HSw.LIZIZ(context2, c445670HSw, 64);
                    }
                    c445690HSyLJFF.LJ = 1;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.tt.ttn2", "reglis", "java/lang/Exception", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e2);
                    TTVideoEngineLog.d("TTNetWorkListener", "start listen network state failed");
                }
                Looper.loop();
                C445690HSy c445690HSy = this.v.get();
                if (c445690HSy != null) {
                    c445690HSy.LJIIJJI(this.u.get());
                }
            }

            {
                this.u = new WeakReference<>(context.getApplicationContext());
                this.v = new WeakReference<>(this);
            }
        });
    }

    public final void LJIIJJI(Context context) {
        if (context != null && this.LJFF != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, this);
                C445670HSw c445670HSw = this.LJFF;
                if (c445670HSw.LIZ != null) {
                    c445670HSw.LIZIZ(context, c445670HSw, 0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttn2", "unr1lis", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.e("TTNetWorkListener", "Receiver has been unregistered!");
            }
        }
    }

    public final void LIZ(int i) {
        if (i != this.LIZIZ) {
            ((ReentrantLock) this.LIZJ).lock();
            int i2 = this.LIZIZ;
            this.LIZIZ = i;
            if (!this.LJII && TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("strength changed, from: ");
                sb.append(i2);
                sb.append(" to: ");
                sb.append(this.LIZIZ);
                sb.append(" callback list size: ");
                sb.append(this.LIZLLL.size());
                TTVideoEngineLog.i("TTNetWorkListener", StringBuilderCache.release(sb));
            }
            Iterator<WeakReference<InterfaceC445700HSz>> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                InterfaceC445700HSz interfaceC445700HSz = it.next().get();
                if (interfaceC445700HSz == null) {
                    it.remove();
                } else {
                    interfaceC445700HSz.LIZ(1, i2, this.LIZIZ);
                }
            }
            ((ReentrantLock) this.LIZJ).unlock();
        }
    }

    public final void LJIIL(int i) {
        if (i != this.LIZ) {
            ((ReentrantLock) this.LIZJ).lock();
            int i2 = this.LIZ;
            this.LIZ = i;
            if (!this.LJII && TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("access changed, from: ");
                sb.append(i2);
                sb.append(" to: ");
                sb.append(this.LIZ);
                sb.append(" callback list size: ");
                sb.append(this.LIZLLL.size());
                TTVideoEngineLog.d("TTNetWorkListener", StringBuilderCache.release(sb));
            }
            Iterator<WeakReference<InterfaceC445700HSz>> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                InterfaceC445700HSz interfaceC445700HSz = it.next().get();
                if (interfaceC445700HSz == null) {
                    it.remove();
                } else {
                    interfaceC445700HSz.LIZ(0, i2, this.LIZ);
                }
            }
            ((ReentrantLock) this.LIZJ).unlock();
        }
    }

    public static int LJI(Context context) {
        NetworkInfo.State state;
        if (context == null) {
            return 1000;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            TTVideoEngineLog.d("TTNetWorkListener", "disconnect");
            return -1;
        }
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, 1);
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo != null && (state = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.getState()) != null && (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
                    TTVideoEngineLog.d("TTNetWorkListener", "wifi");
                    return 0;
                }
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, 0);
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo2 != null) {
                    NetworkInfo.State state2 = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo2.getState();
                    int subtype = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtype();
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d("TTNetWorkListener", "state: " + state2 + ", subtype: " + subtype);
                    }
                    if (state2 != null && (state2 == NetworkInfo.State.CONNECTED || state2 == NetworkInfo.State.CONNECTING)) {
                        return LIZLLL(subtype);
                    }
                }
                return 1000;
            }
            TTVideoEngineLog.d("TTNetWorkListener", "disconnect 1");
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttn2", "gnetty", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.e("TTNetWorkListener", e.toString());
            return 1000;
        }
    }

    public final void LIZIZ(int i, int i2) {
        ((ReentrantLock) this.LIZJ).lock();
        Iterator<WeakReference<InterfaceC445700HSz>> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            InterfaceC445700HSz interfaceC445700HSz = it.next().get();
            if (interfaceC445700HSz == null) {
                it.remove();
            } else {
                interfaceC445700HSz.LIZIZ(i, i2);
            }
        }
        ((ReentrantLock) this.LIZJ).unlock();
    }

    public static int LJII(Context context, ConnectivityManager connectivityManager) {
        WifiInfo wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo;
        NetworkCapabilities networkCapabilities;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, 1);
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.isConnected() && context.getPackageManager().checkPermission("android.permission.ACCESS_WIFI_STATE", context.getPackageName()) == 0) {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            if ((Build.VERSION.SDK_INT >= 29 && (networkCapabilities = connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager))) != null && (wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo = (WifiInfo) networkCapabilities.getTransportInfo()) != null) || (wifiManager != null && (wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(wifiManager)) != null)) {
                return wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo.getRssi();
            }
            return -1;
        }
        return -1;
    }

    public final int LJIIIIZZ(Context context, Intent intent) {
        int iLJII;
        int i = 10;
        if (context == null) {
            return 10;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return 10;
            }
            if (intent != null) {
                iLJII = intent.getIntExtra("newRssi", -70);
            } else if (!this.LJI) {
                iLJII = LJII(context, connectivityManager);
            } else {
                iLJII = -1;
            }
            int iCalculateSignalLevel = WifiManager.calculateSignalLevel(iLJII, 4);
            if (!this.LJII && TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("TTNetWorkListener", "wifi dbm:" + iLJII + ", level:" + iCalculateSignalLevel);
            }
            i = iCalculateSignalLevel + 1;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttn2", "gwifisig1str19", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.e("TTNetWorkListener", e.toString());
            return i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.content.Context r6, android.content.Intent r7) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r7)
            com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r7)
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            boolean r0 = r0.isAppBackground()
            if (r0 != 0) goto L27
            if (r7 == 0) goto L27
            java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList
            java.lang.String r0 = r7.getAction()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L27
            java.lang.String r0 = "onBroadcastReceiverReceive"
            boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()
        L27:
            boolean r0 = r5.isInitialStickyBroadcast()
            if (r0 != 0) goto L6b
            if (r7 == 0) goto L6b
            java.lang.String r1 = "android.net.wifi.RSSI_CHANGED"
            java.lang.String r0 = r7.getAction()
            boolean r0 = r1.equals(r0)
            r4 = 0
            if (r0 == 0) goto L6c
            com.ss.ttvideoengine.EngineGlobalConfig r0 = com.ss.ttvideoengine.EngineGlobalConfig.getInstance()
            int r0 = r0.LJIL
            long r2 = (long) r0
            r0 = 1
            boolean r0 = X.C0HKT.LJ(r2, r0)
            if (r0 == 0) goto L52
            int r0 = r5.LJIIIIZZ(r6, r7)
            r5.LIZIZ(r4, r0)
        L52:
            int r0 = r5.LIZ
            if (r0 != 0) goto L6b
            com.ss.ttvideoengine.EngineGlobalConfig r0 = com.ss.ttvideoengine.EngineGlobalConfig.getInstance()
            long r2 = r0.LJIIL
            r0 = 32
            boolean r0 = X.C0HKT.LJ(r2, r0)
            if (r0 != 0) goto L6b
            int r0 = r5.LJIIIIZZ(r6, r7)
            r5.LIZ(r0)
        L6b:
            return
        L6c:
            java.lang.String r1 = "android.net.conn.CONNECTIVITY_CHANGE"
            java.lang.String r0 = r7.getAction()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L6b
            com.ss.ttvideoengine.EngineGlobalConfig r0 = com.ss.ttvideoengine.EngineGlobalConfig.getInstance()
            long r2 = r0.LJIIL
            r0 = 128(0x80, double:6.32E-322)
            boolean r0 = X.C0HKT.LJ(r2, r0)
            r5.LJII = r0
            if (r0 == 0) goto Lb8
            java.lang.String r1 = "networkType"
            r0 = -1
            int r2 = r7.getIntExtra(r1, r0)
            java.lang.String r0 = "networkInfo"
            android.os.Parcelable r1 = r7.getParcelableExtra(r0)
            android.net.NetworkInfo r1 = (android.net.NetworkInfo) r1
            if (r1 == 0) goto La4
            boolean r0 = r1.isConnected()
            if (r0 != 0) goto La4
            r4 = -1
        La0:
            r5.LJIIL(r4)
            return
        La4:
            if (r2 != 0) goto Lb1
            if (r1 == 0) goto Lb5
            int r0 = r1.getSubtype()
            int r4 = LIZLLL(r0)
            goto La0
        Lb1:
            r0 = 1
            if (r2 != r0) goto Lb5
            goto La0
        Lb5:
            r4 = 1000(0x3e8, float:1.401E-42)
            goto La0
        Lb8:
            int r0 = LJI(r6)
            r5.LJIIL(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445690HSy.LIZJ(android.content.Context, android.content.Intent):void");
    }
}
