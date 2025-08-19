package com.bytedance.android.accessibilityLib_Core.config.remote.repo;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.accessibilityLib_Core.config.remote.repo.HttpConfigFileProvider", f = "HttpConfigFileProvider.kt", i = {0, 1, 1}, l = {193, 218}, m = "getConfigFileInReleaseModeInternal", n = {"this", "this", "labelId"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes17.dex */
public final class HttpConfigFileProvider$getConfigFileInReleaseModeInternal$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ HttpConfigFileProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpConfigFileProvider$getConfigFileInReleaseModeInternal$1(HttpConfigFileProvider httpConfigFileProvider, Continuation<? super HttpConfigFileProvider$getConfigFileInReleaseModeInternal$1> continuation) {
        super(continuation);
        this.this$0 = httpConfigFileProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
