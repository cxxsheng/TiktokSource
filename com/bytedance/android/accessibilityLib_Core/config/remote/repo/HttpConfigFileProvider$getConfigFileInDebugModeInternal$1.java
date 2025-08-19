package com.bytedance.android.accessibilityLib_Core.config.remote.repo;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.accessibilityLib_Core.config.remote.repo.HttpConfigFileProvider", f = "HttpConfigFileProvider.kt", i = {0}, l = {285}, m = "getConfigFileInDebugModeInternal", n = {"this"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class HttpConfigFileProvider$getConfigFileInDebugModeInternal$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ HttpConfigFileProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpConfigFileProvider$getConfigFileInDebugModeInternal$1(HttpConfigFileProvider httpConfigFileProvider, Continuation<? super HttpConfigFileProvider$getConfigFileInDebugModeInternal$1> continuation) {
        super(continuation);
        this.this$0 = httpConfigFileProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
