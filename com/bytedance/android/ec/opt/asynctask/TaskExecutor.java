package com.bytedance.android.ec.opt.asynctask;

import X.C462380Hxx;
import X.RejectedExecutionHandlerC462370Hxw;
import X.ThreadFactoryC462390Hxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class TaskExecutor {
    public static final Companion Companion = new Companion();
    public static final Lazy<TaskExecutor> LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS306S0000000_10.get$arr$(8));
    public final C462380Hxx LIZ = new C462380Hxx(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC462390Hxy("django_bg", 1));
    public final C462380Hxx LIZIZ;
    public final C462380Hxx LIZJ;
    public final Map<String, ThreadPoolExecutor> LIZLLL;

    public final ThreadPoolExecutor getCommonExecutor() {
        return this.LIZIZ;
    }

    public static final class Companion {
        public final TaskExecutor get() {
            return TaskExecutor.LJ.getValue();
        }
    }

    public TaskExecutor() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.LIZIZ = new C462380Hxx(2, 2, 60L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC462390Hxy("django_common", 5));
        this.LIZJ = new C462380Hxx(0, UserPublishActiveness.INVALID_VALUE, timeUnit, new SynchronousQueue(), new ThreadFactoryC462390Hxy("django_urgent_heavy", 10), new RejectedExecutionHandlerC462370Hxw());
        this.LIZLLL = new LinkedHashMap();
    }

    public final void LIZIZ(String key, Task task) {
        boolean zRemove;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(task, "task");
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) ((LinkedHashMap) this.LIZLLL).get(key);
        if (threadPoolExecutor != null) {
            zRemove = threadPoolExecutor.remove(task);
        } else {
            zRemove = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Django: AsyncTaskManager: remove: ");
        sb.append(zRemove);
        System.out.println((Object) StringBuilderCache.release(sb));
    }

    public final void LIZ(String key, Task task) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(task, "task");
        if (!this.LIZLLL.containsKey(key)) {
            this.LIZLLL.put(key, new C462380Hxx(1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC462390Hxy("django_high_freq", 10), new RejectedExecutionHandlerC462370Hxw()));
        }
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) ((LinkedHashMap) this.LIZLLL).get(key);
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(task);
        }
    }
}
