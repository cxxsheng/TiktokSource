package X;

import O.O;
import Y.ARunnableS167S0000000_45;
import Y.ARunnableS176S0200000_45;
import android.content.Context;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.scan.networklistener.NetworkManager;
import com.bytedance.bdlocation.sensor.SensorInfoManager;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.bdlocation.thread.ThreadLooperManager;
import com.bytedance.bdlocation.trace.StackTraceRecorder;
import com.bytedance.bdlocation.utils.background.ActivityLifecycleUtil;
import com.bytedance.bdlocation.utils.background.BackgroundProvider;
import com.bytedance.bdlocation.utils.background.DefaultBackgroundProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19zO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21761519zO {
    public static C21761519zO LJII;
    public final TransmitHandler LIZ;
    public final Context LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ = true;
    public boolean LJFF = true;
    public final C0H0T LJI = new C0H0T(this);

    public static void LIZJ() {
        if (LJII == null) {
            synchronized (C21761519zO.class) {
                if (LJII == null) {
                    LJII = new C21761519zO();
                }
            }
        }
    }

    public final void LIZ() {
        Context context = this.LIZIZ;
        if (context != null && !PermissionManager.hasLocationPermissions(context)) {
            if (LocationUtil.isMainThread()) {
                this.LIZ.post(new ARunnableS167S0000000_45(9));
            } else {
                LocationCache.getInstance().clearLocalLocationCache();
            }
        }
    }

    public final synchronized void LJFF() {
        C0H0T c0h0t;
        Logger.d("ColdBootManagerunRegisterLocationServiceObserver");
        try {
            if (this.LIZJ) {
                Context context = this.LIZIZ;
                if (context != null && (c0h0t = this.LJI) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, c0h0t);
                }
                this.LIZJ = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl2.se.col9", "unregloc1serobs1", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.i(O.C("unRegisterLocationServiceObserver error", th.toString()));
        }
    }

    public final synchronized void LIZLLL() {
        Logger.d("ColdBootManagerregisterLocationServiceObserver");
        if (this.LIZIZ != null && this.LJI != null && !this.LIZJ) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZIZ, this.LJI, new IntentFilter("android.location.MODE_CHANGED"));
                this.LIZJ = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl2.se.col9", "regloc1serobs1", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.i(O.C("registerLocationServiceObserver error", th.toString()));
            }
        }
    }

    public C21761519zO() {
        TransmitHandler transmitHandler = new TransmitHandler(ThreadLooperManager.getSchedulerWorker());
        QmiHandler.setName2(transmitHandler, "ColdBootManager_<init>_mHandler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZ = transmitHandler2;
        Context context = BDLocationConfig.getContext();
        this.LIZIZ = context;
        if (context == null) {
            StackTraceRecorder.setColdBootStackTrace(LocationUtil.getStackTrace());
        }
        LIZ();
        Logger.d("ColdBootManagersetLegitimate");
        transmitHandler2.postDelayed(new Runnable() { // from class: X.19zy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BDLocationConfig.setRequestLocation(true);
            }
        }, BDLocationConfig.getBootLegitimateTime());
        if (BDLocationConfig.isColdBootABTest()) {
            Logger.d("ColdBootManagerregisterBackgroundCallbackABTest");
            BackgroundProvider appBackgroundProvider = BDLocationConfig.getAppBackgroundProvider();
            BackgroundProvider backgroundProvider = appBackgroundProvider;
            if (appBackgroundProvider == null) {
                DefaultBackgroundProvider defaultBackgroundProvider = new DefaultBackgroundProvider();
                ActivityLifecycleUtil.register(defaultBackgroundProvider);
                ActivityLifecycleUtil.init();
                Logger.i("set default AppBackgroundProvider");
                BDLocationConfig.setAppBackgroundProvider(defaultBackgroundProvider);
                backgroundProvider = defaultBackgroundProvider;
            }
            backgroundProvider.addCallback(new C21762719za(this));
        } else {
            Logger.d("ColdBootManagerregisterBackgroundCallback");
            BackgroundProvider appBackgroundProvider2 = BDLocationConfig.getAppBackgroundProvider();
            BackgroundProvider backgroundProvider2 = appBackgroundProvider2;
            if (appBackgroundProvider2 == null) {
                DefaultBackgroundProvider defaultBackgroundProvider2 = new DefaultBackgroundProvider();
                ActivityLifecycleUtil.register(defaultBackgroundProvider2);
                ActivityLifecycleUtil.init();
                Logger.i("set default AppBackgroundProvider");
                BDLocationConfig.setAppBackgroundProvider(defaultBackgroundProvider2);
                backgroundProvider2 = defaultBackgroundProvider2;
            }
            backgroundProvider2.addCallback(new C21762119zU(this));
        }
        LIZLLL();
        Logger.d("ColdBootManagerinit`");
    }

    public final void LJ(Context context) {
        if (context == null) {
            return;
        }
        Logger.d("ColdBootManagerstartUploadTask");
        if (ProcessUtils.isMainProcess(context) && BDLocationConfig.isReportAtStart()) {
            this.LIZ.postDelayed(new ARunnableS176S0200000_45(this, context, 9), PageSessionHandleDelay.DEFAULT);
        }
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            Logger.i("outerBackgroundTaskTest enter background");
            BDLocationConfig.setRequestLocation(false);
            if (!BDLocationConfig.enableBackgroundLocation()) {
                C21762019zT.LIZ().LJI();
                LJFF();
                NetworkManager.getInstance().unRegisterObserver(this.LIZIZ);
                C21761319zM c21761319zMLJII = C21761319zM.LJII();
                c21761319zMLJII.getClass();
                TransmitHandler transmitHandler = C21761319zM.LJIIL;
                transmitHandler.post(new RunnableC21763919zm(c21761319zMLJII));
                C21761319zM c21761319zMLJII2 = C21761319zM.LJII();
                c21761319zMLJII2.getClass();
                transmitHandler.post(new RunnableC21762819zb(c21761319zMLJII2));
                SensorInfoManager.getInstance().unregisterListener(5);
                return;
            }
            return;
        }
        Logger.i("outerBackgroundTaskTest enter foreground");
        if (this.LJFF) {
            this.LJFF = false;
            Logger.i("cold boot upload info");
            LJ(this.LIZIZ);
        } else {
            BDLocationConfig.setFirstRequestLocation(true);
            LIZ();
            this.LIZ.postDelayed(new ARunnableS167S0000000_45(11), BDLocationConfig.getBootLegitimateTime());
            LIZLLL();
            Logger.i("outerBackgroundTaskTest upload info");
            LocationUtil.uploadDeviceStatus("bdlocation_background_switch", 0);
        }
    }
}
