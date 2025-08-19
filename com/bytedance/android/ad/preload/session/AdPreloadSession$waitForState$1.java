package com.bytedance.android.ad.preload.session;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.ad.preload.session.AdPreloadSession", f = "AdPreloadSession.kt", i = {0, 0}, l = {298}, m = "waitForState", n = {"state", "subscription"}, s = {"L$0", "L$1"})
/* loaded from: classes26.dex */
public final class AdPreloadSession$waitForState$1<T> extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AdPreloadSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPreloadSession$waitForState$1(AdPreloadSession adPreloadSession, Continuation<? super AdPreloadSession$waitForState$1> continuation) {
        super(continuation);
        this.this$0 = adPreloadSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, this);
    }
}
