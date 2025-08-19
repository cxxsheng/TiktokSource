package X;

import O.O;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.0H9J, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H9J implements ThreadFactory {
    public final String a;

    public C0H9J(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("APM6-");
        sb.append(str);
        this.a = StringBuilderCache.release(sb);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("creating newThread ");
            sb.append(this.a);
            C1284320jPv.LIZ("APM-AsyncTask", StringBuilderCache.release(sb));
        }
        return new TransmitThread(new Runnable() { // from class: X.0H9I
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                try {
                    runnable.run();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm6.uti.timetask.SingleThreadFactory$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C1284320jPv.LIZJ("APM-AsyncTask", O.C("SingleThreadFactory error when running in thread ", this.b.a), th);
                }
            }
        }, this.a);
    }
}
