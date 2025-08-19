package com.bytedance.android.livesdk.arch.task;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes27.dex */
public abstract class TaskResult {
    public static final /* synthetic */ int LIZJ = 0;
    public final TaskId LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(16));

    public TaskResult(TaskId taskId) {
        this.LIZ = taskId;
    }
}
