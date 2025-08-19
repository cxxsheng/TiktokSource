package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: X.0cEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008460cEz {
    public static volatile C1008460cEz LIZJ;
    public volatile boolean LIZ;
    public volatile Executor LIZIZ;

    public static C1008460cEz LIZIZ() {
        if (LIZJ == null) {
            synchronized (C1008460cEz.class) {
                if (LIZJ == null) {
                    LIZJ = new C1008460cEz();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZ(Handler handler, Callable<?> callable, int i) {
        RunnableC284830AzG runnableC284830AzG;
        if (!this.LIZ) {
            synchronized (this) {
                if (this.LIZIZ == null) {
                    this.LIZIZ = ThreadPoolHelper.getIOExecutor();
                    this.LIZ = true;
                }
            }
        }
        if (this.LIZIZ != null) {
            Executor executor = this.LIZIZ;
            if (handler == null) {
                runnableC284830AzG = new RunnableC284830AzG(callable, null);
            } else {
                runnableC284830AzG = new RunnableC284830AzG(callable, handler.obtainMessage(i));
            }
            executor.execute(runnableC284830AzG);
        }
    }
}
