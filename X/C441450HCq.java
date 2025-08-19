package X;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0HCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441450HCq implements WeakHandler.IHandler {
    public static C441450HCq c;
    public WeakHandler a;
    public final Context b;

    public final void LIZ() {
        try {
            C441370HCi c441370HCiLIZJ = C441360HCh.LIZIZ(this.b).LIZJ();
            if (C0HZA.LIZ) {
                C0HZA.LIZIZ("MonitorLiveTimeHelper", "saveLiveTimeInternal() called processStartDbInfo = " + c441370HCiLIZJ);
            }
            if (c441370HCiLIZJ != null) {
                c441370HCiLIZJ.LIZJ = ToolUtils.LJFF();
                boolean zLJFF = C441360HCh.LIZIZ(this.b).LJFF(c441370HCiLIZJ);
                if (C0HZA.LIZ) {
                    C0HZA.LIZIZ("MonitorLiveTimeHelper", "saveLiveTime: result = " + zLJFF);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ali19.mon.MonitorLiveTimeHelper", "saveLiveTimeInternal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C441450HCq(Context context) {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "MonitorLiveTimeHelper_<init>_mHandler");
        this.a = weakHandler;
        ThreadMethodProxy.start(new TransmitThread() { // from class: X.0HCr
            public CallbackRunnable _d_p;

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
                if (C0HZA.LIZ) {
                    C0HZA.LIZIZ("MonitorLiveTimeHelper", "onStart");
                }
                try {
                    ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), "MonitorLiveTimeHelperThread");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                    C441450HCq c441450HCq = this.u;
                    WeakHandler weakHandler2 = new WeakHandler(Looper.myLooper(), this.u);
                    QmiHandler.setName2(weakHandler2, "MonitorLiveTimeHelper$HandleMessageThread_com_ss_alive_monitor_MonitorLiveTimeHelper$HandleMessageThread_fork_by_async_run");
                    c441450HCq.a = weakHandler2;
                    Looper.loop();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.ali19.mon.mon40", "com_ss_alive_monitor_MonitorLiveTimeHelper$HandleMessageThread_fork_by_async_run", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (C0HZA.LIZ) {
                    C0HZA.LIZIZ("MonitorLiveTimeHelper", "onEnd");
                }
            }
        });
        this.b = context;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 0) {
            try {
                if (C441470HCs.LIZ(this.b).LIZIZ().LIZ) {
                    if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HCu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZ();
                            }
                        });
                    } else {
                        LIZ();
                    }
                    this.a.sendEmptyMessageDelayed(0, C441470HCs.LIZ(this.b).LIZIZ().LIZIZ * 1000);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ali19.mon.MonitorLiveTimeHelper", "saveLiveTime", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
