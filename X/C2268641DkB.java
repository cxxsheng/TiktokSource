package X;

import Y.ACallableS427S0100000_40;
import android.os.Handler;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.1DkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268641DkB {
    public static void LIZ(Handler handler, Runnable runnable) {
        final ACallableS427S0100000_40 aCallableS427S0100000_40 = new ACallableS427S0100000_40(runnable, 40);
        if (ThreadMethodProxy.getLooperThread(handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            try {
                aCallableS427S0100000_40.call();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.vid.uti.ThreadUtils", "invokeAtFrontUninterruptibly", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        final C2268681DkF c2268681DkF = new C2268681DkF();
        final C2268661DkD c2268661DkD = new C2268661DkD();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (!handler.post(new Runnable() { // from class: X.1DkC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    c2268681DkF.LIZ = aCallableS427S0100000_40.call();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.vid.uti.ThreadUtils$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    c2268661DkD.LIZ = e2;
                }
                countDownLatch.countDown();
            }
        })) {
            Exception exc = new Exception("Handler is invalid");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(exc.getCause());
            sb.append(" ");
            sb.append(Log.getStackTraceString(exc));
            ALogger.i("ThreadUtils", StringBuilderCache.release(sb));
            countDownLatch.countDown();
        }
        C2268671DkE c2268671DkE = new C2268671DkE(countDownLatch);
        boolean z = false;
        while (true) {
            try {
                c2268671DkE.LIZ.await();
                break;
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.vid.uti.ThreadUtils", "executeUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
                z = true;
            }
        }
        if (z) {
            ThreadMethodProxy.currentThread().interrupt();
        }
        if (c2268661DkD.LIZ != null) {
            RuntimeException runtimeException = new RuntimeException(c2268661DkD.LIZ);
            StackTraceElement[] stackTrace = c2268661DkD.LIZ.getStackTrace();
            StackTraceElement[] stackTrace2 = runtimeException.getStackTrace();
            StackTraceElement[] stackTraceElementArr = new StackTraceElement[stackTrace.length + stackTrace2.length];
            System.arraycopy(stackTrace, 0, stackTraceElementArr, 0, stackTrace.length);
            System.arraycopy(stackTrace2, 0, stackTraceElementArr, stackTrace.length, stackTrace2.length);
            runtimeException.setStackTrace(stackTraceElementArr);
            throw runtimeException;
        }
    }
}
