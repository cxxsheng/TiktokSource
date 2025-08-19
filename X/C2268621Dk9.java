package X;

import Y.ACallableS435S0100000_49;
import Y.ARunnableS351S0100000_15;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.1Dk9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268621Dk9 {
    public static void LIZ(TransmitHandler transmitHandler, ARunnableS351S0100000_15 aRunnableS351S0100000_15) throws InterruptedException {
        final ACallableS435S0100000_49 aCallableS435S0100000_49 = new ACallableS435S0100000_49(aRunnableS351S0100000_15, 8);
        if (ThreadMethodProxy.getLooperThread(transmitHandler.getLooper()) == ThreadMethodProxy.currentThread()) {
            try {
                aCallableS435S0100000_49.call();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.t.ThreadUtils", "invokeAtFrontUninterruptibly", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        final C2268611Dk8 c2268611Dk8 = new C2268611Dk8();
        final C2268601Dk7 c2268601Dk7 = new C2268601Dk7();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (!transmitHandler.post(new Runnable() { // from class: X.1Dk6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    c2268611Dk8.LIZ = aCallableS435S0100000_49.call();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ieslivestreamsdk.t.ThreadUtils$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    c2268601Dk7.LIZ = e2;
                }
                countDownLatch.countDown();
            }
        })) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new Exception("Handler is invalid"));
            countDownLatch.countDown();
        }
        C2268631DkA c2268631DkA = new C2268631DkA(countDownLatch);
        boolean z = false;
        while (true) {
            try {
                c2268631DkA.LIZ.await();
                break;
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ieslivestreamsdk.t.ThreadUtils", "executeUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
                z = true;
            }
        }
        if (z) {
            ThreadMethodProxy.currentThread().interrupt();
        }
        if (c2268601Dk7.LIZ != null) {
            RuntimeException runtimeException = new RuntimeException(c2268601Dk7.LIZ);
            StackTraceElement[] stackTrace = c2268601Dk7.LIZ.getStackTrace();
            StackTraceElement[] stackTrace2 = runtimeException.getStackTrace();
            StackTraceElement[] stackTraceElementArr = new StackTraceElement[stackTrace.length + stackTrace2.length];
            System.arraycopy(stackTrace, 0, stackTraceElementArr, 0, stackTrace.length);
            System.arraycopy(stackTrace2, 0, stackTraceElementArr, stackTrace.length, stackTrace2.length);
            runtimeException.setStackTrace(stackTraceElementArr);
            throw runtimeException;
        }
    }
}
