package X;

import android.os.SystemClock;
import com.bytedance.crash.Npth;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.GcWatcherTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.GcWatcherTaskAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.14Dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20271814Dp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GcWatcherTask a;

    public RunnableC20271814Dp(GcWatcherTask gcWatcherTask) {
        this.a = gcWatcherTask;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C20272014Dr c20272014Dr = (C20272014Dr) GcWatcherTaskAB.LIZIZ.getValue();
        if (c20272014Dr != null) {
            GcWatcherTask gcWatcherTask = this.a;
            if (SystemClock.uptimeMillis() - gcWatcherTask.c < c20272014Dr.LIZJ()) {
                return;
            }
            Npth.addTag("last_gc_action_time", String.valueOf(SystemClock.uptimeMillis() - 0));
            gcWatcherTask.c = SystemClock.uptimeMillis();
            Runtime runtime = Runtime.getRuntime();
            long j = 1024;
            long jMaxMemory = ((runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory())) / j) / j;
            long j2 = gcWatcherTask.b.get();
            Iterator it = ((ArrayList) gcWatcherTask.d.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC20272114Ds) it.next()).LJLJLLL(jMaxMemory, j2);
            }
        }
    }
}
