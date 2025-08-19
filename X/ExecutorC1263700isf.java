package X;

import com.bytedance.lightleakcananry.leakcanary.internal.InternalAppWatcher;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* renamed from: X.0isf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class ExecutorC1263700isf implements Executor {
    public static final ExecutorC1263700isf a = new ExecutorC1263700isf();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        TransmitHandler transmitHandler = InternalAppWatcher.LIZJ;
        C1263710isg c1263710isg = C1263740isj.LIZ;
        transmitHandler.postDelayed(runnable, C1263740isj.LIZ.LJ);
    }
}
