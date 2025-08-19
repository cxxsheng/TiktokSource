package androidx.arch.core.executor;

/* loaded from: classes32.dex */
public abstract class TaskExecutor {
    public abstract void LIZ(Runnable runnable);

    public abstract boolean LIZIZ();

    public abstract void postToMainThread(Runnable runnable);

    public void executeOnMainThread(Runnable runnable) {
        if (LIZIZ()) {
            runnable.run();
        } else {
            postToMainThread(runnable);
        }
    }
}
