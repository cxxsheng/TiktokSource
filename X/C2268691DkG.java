package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.1DkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268691DkG {
    public static <V> V LIZ(Handler handler, final Callable<V> callable) {
        if (ThreadMethodProxy.getLooperThread(handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            try {
                return callable.call();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.velivepusher.ut.ThreadUtils", "invokeAtFrontUninterruptibly", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        final C2268731DkK c2268731DkK = new C2268731DkK();
        final C2268711DkI c2268711DkI = new C2268711DkI();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (!handler.post(new Runnable() { // from class: X.1DkH
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v4, types: [V, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    c2268731DkK.LIZ = callable.call();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.velivepusher.ut.ThreadUtils$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    c2268711DkI.LIZ = e2;
                }
                countDownLatch.countDown();
            }
        })) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new Exception("Handler is invalid"));
            countDownLatch.countDown();
        }
        C2268721DkJ c2268721DkJ = new C2268721DkJ(countDownLatch);
        boolean z = false;
        while (true) {
            try {
                c2268721DkJ.LIZ.await();
                break;
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.velivepusher.ut.ThreadUtils", "executeUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
                z = true;
            }
        }
        if (z) {
            ThreadMethodProxy.currentThread().interrupt();
        }
        if (c2268711DkI.LIZ == null) {
            return c2268731DkK.LIZ;
        }
        RuntimeException runtimeException = new RuntimeException(c2268711DkI.LIZ);
        StackTraceElement[] stackTrace = c2268711DkI.LIZ.getStackTrace();
        StackTraceElement[] stackTrace2 = runtimeException.getStackTrace();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[stackTrace.length + stackTrace2.length];
        System.arraycopy(stackTrace, 0, stackTraceElementArr, 0, stackTrace.length);
        System.arraycopy(stackTrace2, 0, stackTraceElementArr, stackTrace.length, stackTrace2.length);
        runtimeException.setStackTrace(stackTraceElementArr);
        throw runtimeException;
    }
}
