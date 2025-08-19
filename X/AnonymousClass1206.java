package X;

import android.net.TrafficStats;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1206, reason: invalid class name */
/* loaded from: classes35.dex */
public class AnonymousClass1206 {
    public static long sPreviousBytes = -1;
    public final C2178041A5v mConnectionClassManager;
    public HandlerC1575605zT mHandler;
    public boolean mInvalid;
    public long mLastTimeReading;
    public AtomicInteger mSamplingCounter;
    public HandlerThread mThread;

    public static AnonymousClass1206 getInstance() {
        return AnonymousClass1207.LIZ;
    }

    public void addFinalSample() {
        addSample();
        sPreviousBytes = -1L;
    }

    public boolean isSampling() {
        if (this.mSamplingCounter.get() != 0) {
            return true;
        }
        return false;
    }

    public void addSample() {
        try {
            long totalRxBytes = TrafficStats.getTotalRxBytes();
            long j = sPreviousBytes;
            long j2 = totalRxBytes - j;
            if (j >= 0) {
                synchronized (this) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    this.mConnectionClassManager.LIZ(j2, jElapsedRealtime - this.mLastTimeReading);
                    this.mLastTimeReading = jElapsedRealtime;
                }
            }
            sPreviousBytes = totalRxBytes;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.connectionclass.DeviceBandwidthSampler", "addSample", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void startSampling() {
        try {
            if (!this.mInvalid && this.mSamplingCounter.getAndIncrement() == 0) {
                Logger.debug();
                sendEmptyMessage(1);
                this.mLastTimeReading = SystemClock.elapsedRealtime();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.connectionclass.DeviceBandwidthSampler", "startSampling", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void stopSampling() {
        try {
            if (!this.mInvalid && this.mSamplingCounter.decrementAndGet() == 0) {
                Logger.debug();
                HandlerC1575605zT handlerC1575605zT = this.mHandler;
                handlerC1575605zT.getClass();
                QmiHandler.removeMessages2(handlerC1575605zT, 1);
                addFinalSample();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.connectionclass.DeviceBandwidthSampler", "stopSampling", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public AnonymousClass1206(C2178041A5v c2178041A5v) {
        this.mConnectionClassManager = c2178041A5v;
        try {
            this.mSamplingCounter = new AtomicInteger();
            HandlerThread handlerThreadLIZ = C435380GvV.LIZ();
            this.mThread = handlerThreadLIZ;
            ThreadMethodProxy.start(handlerThreadLIZ);
            final Looper looper = this.mThread.getLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.05zT
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        try {
                            if (message.what == 1) {
                                this.r.addSample();
                                sendEmptyMessageDelayed(1, 1000L);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.connectionclass.DeviceBandwidthSampler$SamplingHandler", "com_bytedance_frameworks_baselib_network_connectionclass_DeviceBandwidthSampler$SamplingHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "DeviceBandwidthSampler_<init>_mHandler");
            this.mHandler = (HandlerC1575605zT) transmitHandler;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.connectionclass.DeviceBandwidthSampler", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            this.mInvalid = true;
        }
    }
}
