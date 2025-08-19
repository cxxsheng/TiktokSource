package X;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: X.1EQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285241EQd {
    public static final TransmitScheduledThreadPoolExecutor LIZJ = new TransmitScheduledThreadPoolExecutor(4);
    public static C2285241EQd LIZLLL;
    public boolean LIZ;
    public Executor LIZIZ;

    public static synchronized C2285241EQd LIZIZ() {
        if (LIZLLL == null) {
            LIZLLL = new C2285241EQd();
        }
        return LIZLLL;
    }

    public final void LIZ(final Handler handler, final Callable callable, final int i) {
        if (this.LIZ) {
            this.LIZIZ.execute(new Runnable() { // from class: X.0AwU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    Handler handler2 = handler;
                    if (handler2 == null) {
                        try {
                            callable.call();
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.uti.thr2.TaskManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                    Message messageObtainMessage = handler2.obtainMessage(i);
                    try {
                        messageObtainMessage.obj = callable.call();
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.uti.thr2.TaskManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        messageObtainMessage.obj = e2;
                    }
                    handler.sendMessage(messageObtainMessage);
                }
            });
            return;
        }
        throw new IllegalStateException("TaskManager not init");
    }
}
