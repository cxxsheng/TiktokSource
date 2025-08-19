package X;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.scan.networklistener.NetworkManager;
import com.bytedance.bdlocation.scan.networklistener.WifiChangeListener;
import com.bytedance.bdlocation.thread.ThreadLooperManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.19zT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21762019zT implements WifiChangeListener {
    public static volatile C21762019zT LJ;
    public static long LJFF;
    public volatile boolean LIZ;
    public RunnableC21761919zS LIZIZ;
    public final TransmitHandler LIZJ;
    public volatile long LIZLLL;

    public final synchronized boolean LIZJ() {
        return this.LIZ;
    }

    public C21762019zT() {
        TransmitHandler transmitHandler = new TransmitHandler(ThreadLooperManager.getPollUploadWorker());
        QmiHandler.setName2(transmitHandler, "PollingUploadManager_<init>_controllerTaskHandler");
        this.LIZJ = transmitHandler;
        NetworkManager.getInstance().setListener(this);
    }

    public static C21762019zT LIZ() {
        if (LJ == null) {
            synchronized (C21762019zT.class) {
                if (LJ == null) {
                    LJ = new C21762019zT();
                }
            }
        }
        return LJ;
    }

    public final long LIZIZ() {
        if (this.LIZLLL == 0) {
            this.LIZLLL = BDLocationConfig.getUploadInterval();
        }
        return this.LIZLLL;
    }

    public final synchronized void LJI() {
        if (this.LIZIZ != null && this.LIZ) {
            long uploadInterval = BDLocationConfig.getUploadInterval();
            if (uploadInterval >= 0) {
                this.LIZLLL = uploadInterval;
            }
            RunnableC21761919zS runnableC21761919zS = this.LIZIZ;
            runnableC21761919zS.getClass();
            Logger.i("BDLocation_LocationScheduler_pollupload:onCancel");
            runnableC21761919zS.b = true;
            QmiHandler.removeCallbacksAndMessages2(runnableC21761919zS.e.LIZJ, null);
            this.LIZ = false;
        }
    }

    public final void LJFF() {
        if (LIZIZ() != BDLocationConfig.getNetworkStatusChangeUploadInterval() && this.LIZ) {
            long uploadInterval = BDLocationConfig.getUploadInterval();
            if (uploadInterval >= 0) {
                this.LIZLLL = uploadInterval;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - LJFF;
            if (jCurrentTimeMillis >= BDLocationConfig.getNetworkStatusChangeUploadInterval()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BDLocation_UploadScheduleController_pollupload resetPollUploadScheduleNetWorkChange:onStart");
                sb.append(LIZIZ());
                Logger.i(StringBuilderCache.release(sb));
                LJ(100L, "network_change_cert");
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BDLocation_UploadScheduleController_pollupload resetPollUploadScheduleNetWorkChange:resetControllerIntervalMs");
            sb2.append(LIZIZ());
            Logger.i(StringBuilderCache.release(sb2));
            LJ(BDLocationConfig.getNetworkStatusChangeUploadInterval() - jCurrentTimeMillis, "network_change_cert");
        }
    }

    @Override // com.bytedance.bdlocation.scan.networklistener.WifiChangeListener
    public final void notifyWifiChangedTwo(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isAvailable()) {
            Logger.i("UploadScheduleController notifyWifiChanged two");
            LJFF();
        }
    }

    public final synchronized void LIZLLL(long j) {
        if (!this.LIZ) {
            if (j >= 0) {
                this.LIZLLL = j;
            }
            if (this.LIZIZ == null) {
                this.LIZIZ = new RunnableC21761919zS(this);
            }
            this.LIZJ.post(this.LIZIZ);
            this.LIZ = true;
        }
    }

    @Override // com.bytedance.bdlocation.scan.networklistener.WifiChangeListener
    public final void notifyWifiChanged(Network network, NetworkCapabilities networkCapabilities) {
        if (networkCapabilities.hasCapability(16)) {
            Logger.i("UploadScheduleController notifyWifiChanged");
            LJFF();
        }
    }

    public final void LJ(long j, String str) {
        RunnableC21761919zS runnableC21761919zS = this.LIZIZ;
        if (runnableC21761919zS != null) {
            runnableC21761919zS.d = str;
            runnableC21761919zS.c = j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDLocation_LocationScheduler_pollupload resetIntervalMs intervalMs：");
            sb.append(j);
            Logger.i(StringBuilderCache.release(sb));
            QmiHandler.removeCallbacksAndMessages2(runnableC21761919zS.e.LIZJ, null);
            runnableC21761919zS.e.LIZJ.postDelayed(runnableC21761919zS, j);
        }
    }
}
