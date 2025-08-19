package com.bytedance.android.accessibilityLib_Core.config.remote.repo;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.accessibilityLib_Core.config.remote.repo.HttpConfigFileProvider", f = "HttpConfigFileProvider.kt", i = {}, l = {331}, m = "getLabelUrlResponse", n = {}, s = {})
/* loaded from: classes17.dex */
public final class HttpConfigFileProvider$getLabelUrlResponse$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ HttpConfigFileProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpConfigFileProvider$getLabelUrlResponse$1(HttpConfigFileProvider httpConfigFileProvider, Continuation<? super HttpConfigFileProvider$getLabelUrlResponse$1> continuation) {
        super(continuation);
        this.this$0 = httpConfigFileProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, this);
    }
}
