package X;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.apm.MonitorCoreExceptionManager;
import com.bytedance.apm.thread.ThreadWithHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;

/* renamed from: X.0jTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class HandlerThreadC1286720jTn extends TransmitHandlerThread {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ThreadWithHandler b;

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
            throw null;
        } catch (Throwable th) {
            StackCarrier.restore((IContextGetter) this);
            throw th;
        }
    }

    public final void LIZLLL() {
        super.onLooperPrepared();
        synchronized (this.b.lock) {
            ThreadWithHandler threadWithHandler = this.b;
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "ThreadWithHandler$InnerThread_com_bytedance_apm_thread_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared_mRealHandler");
            threadWithHandler.mRealHandler = transmitHandler;
        }
        Handler handler = this.b.mRealHandler;
        final ThreadWithHandler threadWithHandler2 = this.b;
        handler.post(new Runnable() { // from class: X.0jU1
            public CallbackRunnable _d_p;

            public final void LIZ() {
                while (!threadWithHandler2.mCacheQueue.isEmpty()) {
                    synchronized (threadWithHandler2.lock) {
                        C1287050jUK c1287050jUKPoll = threadWithHandler2.mCacheQueue.poll();
                        if (threadWithHandler2.mRealHandler != null) {
                            threadWithHandler2.mRealHandler.sendMessageAtTime(c1287050jUKPoll.LIZ, c1287050jUKPoll.LIZIZ);
                        }
                    }
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                while (!threadWithHandler2.mFrontCacheQueue.isEmpty()) {
                    synchronized (threadWithHandler2.lock) {
                        if (threadWithHandler2.mRealHandler != null) {
                            AsyncStackHandler.sendMessageAtFrontOfQueue(threadWithHandler2.mRealHandler, threadWithHandler2.mFrontCacheQueue.poll());
                        }
                    }
                }
                LIZ();
            }
        });
        while (true) {
            try {
                Looper.loop();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.thr2.thr6", "com_bytedance_apm_thread_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared", "java/lang/Throwable", ProfileManager.VERSION);
                MonitorCoreExceptionManager.getInstance().directReportError(th, "apm_error");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC1286720jTn(ThreadWithHandler threadWithHandler, String str) {
        super(str);
        this.b = threadWithHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC1286720jTn(ThreadWithHandler threadWithHandler, String str, int i) {
        super(str, i);
        this.b = threadWithHandler;
    }
}
