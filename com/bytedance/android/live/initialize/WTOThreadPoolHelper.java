package com.bytedance.android.live.initialize;

import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class WTOThreadPoolHelper {
    public static final WTOThreadPoolHelper INSTANCE = new WTOThreadPoolHelper();
    public static final int higPriorityThreadPoolSize = 5;
    public static final Lazy mCpuMixedCommonThreadPool$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(22));
    public static final Lazy mIOThreadPool$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(24));
    public static final Lazy mCpuMixedHighPriorityThreadPool$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(23));

    public final int getHigPriorityThreadPoolSize() {
        return higPriorityThreadPoolSize;
    }

    public final ExecutorService getMCpuMixedCommonThreadPool() {
        Object value = mCpuMixedCommonThreadPool$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    public final ExecutorService getMCpuMixedHighPriorityThreadPool() {
        Object value = mCpuMixedHighPriorityThreadPool$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    public final ExecutorService getMIOThreadPool() {
        Object value = mIOThreadPool$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }
}
