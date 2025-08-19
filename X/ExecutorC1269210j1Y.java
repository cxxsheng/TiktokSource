package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;
import leakcanary.internal.InternalAppWatcher;

/* renamed from: X.0j1Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class ExecutorC1269210j1Y implements Executor {
    public static final ExecutorC1269210j1Y a = new ExecutorC1269210j1Y();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        TransmitHandler transmitHandler = InternalAppWatcher.LJFF;
        C1269190j1W c1269190j1W = C1269200j1X.LIZ;
        transmitHandler.postDelayed(runnable, C1269200j1X.LIZ.LJ);
    }
}
