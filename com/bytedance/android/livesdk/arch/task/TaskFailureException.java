package com.bytedance.android.livesdk.arch.task;

/* loaded from: classes27.dex */
public final class TaskFailureException extends Exception {
    public final Throwable throwable;

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public TaskFailureException(String str, Throwable th) {
        super(str, th);
        this.throwable = th;
    }
}
