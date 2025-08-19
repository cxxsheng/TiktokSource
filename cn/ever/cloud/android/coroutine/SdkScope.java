package cn.ever.cloud.android.coroutine;

import java.util.concurrent.CancellationException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;

/* loaded from: classes6.dex */
public final class SdkScope {
    public static final Companion Companion = new Companion();
    public final CoroutineContext coroutineContext;

    public static final class Companion {
    }

    public final void async() {
        throw new NotImplementedError(null, 1, null);
    }

    public final void tearDown() {
        JobKt__JobKt.cancel$default(this.coroutineContext, (CancellationException) null, 1, (Object) null);
    }

    public final CoroutineScope newScope() {
        CoroutineContext coroutineContext = this.coroutineContext;
        return CoroutineScopeKt.CoroutineScope(coroutineContext.plus(SupervisorKt.SupervisorJob(JobKt.getJob(coroutineContext))));
    }

    public final Job launch(CoroutineContext context, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(context), context, null, block, 2, null);
    }

    public SdkScope(int i, CoroutineDispatcher coroutineDispatcher, CoroutineExceptionHandler exceptionHandler) {
        Intrinsics.checkNotNullParameter(exceptionHandler, "exceptionHandler");
        this.coroutineContext = (coroutineDispatcher == null ? ThreadPoolDispatcherKt.newFixedThreadPoolContext(i, "EverCloudSdk") : coroutineDispatcher).plus(exceptionHandler).plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
    }
}
