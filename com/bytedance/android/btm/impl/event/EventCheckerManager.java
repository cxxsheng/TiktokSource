package com.bytedance.android.btm.impl.event;

import X.C1F07;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.ErrInfo;
import com.bytedance.android.btm.api.model.EventChecker;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EventCheckerManager extends TransmitThread {
    public static volatile boolean w;
    public CallbackRunnable _d_p;
    public static final EventCheckerManager y = new EventCheckerManager();
    public static final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(119));
    public static final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(120));
    public static final Object x = new Object();

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
            throw null;
        } catch (Throwable th) {
            StackCarrier.restore((IContextGetter) this);
            throw th;
        }
    }

    public EventCheckerManager() {
        super("BtmSDK-Event-Checker");
    }

    public final void LIZLLL() throws InterruptedException {
        super.run();
        try {
            Thread.sleep(BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIIJ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.ev.eve8", "com_bytedance_android_btm_impl_event_EventCheckerManager_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "EventCheckerManager#onLooperPrepared", null, e, false, 20, null);
        }
        synchronized (x) {
            w = true;
        }
        while (true) {
            try {
                C1F07 model = (C1F07) ((LinkedBlockingDeque) v.getValue()).take();
                Intrinsics.checkExpressionValueIsNotNull(model, "model");
                Iterator<T> it = model.LIZIZ.iterator();
                while (it.hasNext()) {
                    ErrInfo errInfoCheck = ((EventChecker) it.next()).check(model.LIZ);
                    if (errInfoCheck != null) {
                        BtmMonitor btmMonitor = BtmMonitor.LIZJ;
                        int errorCode = errInfoCheck.getErrorCode();
                        String msg = errInfoCheck.getMsg();
                        if (msg == null) {
                            msg = "";
                        }
                        IMonitor.DefaultImpls.monitor$default(btmMonitor, errorCode, msg, null, null, false, errInfoCheck.getCategoryCallback(), 28, null);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.bt.im.ev.eve8", "com_bytedance_android_btm_impl_event_EventCheckerManager_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "EventCheckerManager#run", null, e2, false, 20, null);
            }
        }
    }
}
