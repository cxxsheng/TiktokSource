package com.bytedance.android.ec.core.utils;

import Y.AConsumerS95S0100000_7;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ThreadUtilKt {
    public static final void LIZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0D4J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                action.invoke();
            }

            @Override // com.bytedance.android.ec.opt.asynctask.Task
            public final IReady policy() {
                return Policy.Companion.get().background();
            }
        });
    }

    public static final Disposable LIZIZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Disposable disposableSubscribe = Single.fromCallable(new Callable() { // from class: X.01ic
            @Override // java.util.concurrent.Callable
            public final Object call() {
                action.invoke();
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(29), 11), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(30), 11));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
