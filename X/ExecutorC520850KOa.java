package X;

import java.util.concurrent.Executor;

/* renamed from: X.0KOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class ExecutorC520850KOa implements Executor {
    public static final ExecutorC520850KOa a = new ExecutorC520850KOa();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
