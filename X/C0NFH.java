package X;

import com.ss.android.ugc.aweme.thread.SuperThreadPoolMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: X.0NFH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NFH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Instrumentation a;
    public final /* synthetic */ long b;

    public C0NFH(Instrumentation instrumentation, long j) {
        this.a = instrumentation;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Instrumentation instrumentation = this.a;
        long j = this.b;
        SuperThreadPoolMonitor.LIZIZ(instrumentation, new JSONObject());
        ThreadPoolHelper.getScheduledExecutor().schedule(new C0NFH(instrumentation, j), j, TimeUnit.SECONDS);
    }
}
