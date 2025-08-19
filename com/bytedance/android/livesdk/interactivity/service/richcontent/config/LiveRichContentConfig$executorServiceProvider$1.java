package com.bytedance.android.livesdk.interactivity.service.richcontent.config;

import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveRichContentConfig$executorServiceProvider$1 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(352));

    public final ExecutorService LIZ() {
        ExecutorService executorService = (ExecutorService) this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(executorService, "<get-executor>(...)");
        return executorService;
    }
}
