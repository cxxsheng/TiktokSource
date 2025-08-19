package com.bytedance.android.ec.core.opt.asynctask;

import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AsyncTaskKt {
    public static final void asyncEvent(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        asyncEvent("", runnable);
    }

    public static final void asyncEvent(String name, Runnable runnable) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        runnable.run();
    }

    public static final void LIZ(final Runnable runnable, final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0D4G
            public CallbackRunnable _d_p;

            @Override // com.bytedance.android.ec.opt.asynctask.Task
            public final IReady policy() {
                return Policy.Companion.get().background();
            }

            @Override // java.lang.Runnable
            public final void run() {
                runnable.run();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Django: Task: fps event async: ");
                sb.append(name);
                System.out.println((Object) StringBuilderCache.release(sb));
            }
        });
    }

    public static final void asyncEventWithoutLibra(final String name, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (BusinessSample.getLIVE_PROMOTION_ITEM_ASYNC_EVENT() == 1) {
            ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0DYy
                public CallbackRunnable _d_p;

                @Override // com.bytedance.android.ec.opt.asynctask.Task
                public final IReady policy() {
                    return Policy.Companion.get().timeliness().highFreq("django_live_event");
                }

                @Override // java.lang.Runnable
                public final void run() {
                    runnable.run();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Django: Task: event async: ");
                    sb.append(name);
                    System.out.println((Object) StringBuilderCache.release(sb));
                }
            });
        } else {
            runnable.run();
        }
    }
}
