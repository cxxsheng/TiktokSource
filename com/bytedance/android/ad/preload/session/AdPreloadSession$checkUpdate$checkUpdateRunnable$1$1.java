package com.bytedance.android.ad.preload.session;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ad.preload.session.AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1", f = "AdPreloadSession.kt", i = {0, 0}, l = {94, 149}, m = "invokeSuspend", n = {"$this$launch", "networkChecker"}, s = {"L$0", "L$1"})
/* loaded from: classes26.dex */
public final class AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ AdPreloadSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1(AdPreloadSession adPreloadSession, Continuation<? super AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1> continuation) {
        super(2, continuation);
        this.this$0 = adPreloadSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1 adPreloadSession$checkUpdate$checkUpdateRunnable$1$1 = new AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1(this.this$0, continuation);
        adPreloadSession$checkUpdate$checkUpdateRunnable$1$1.L$0 = obj;
        return adPreloadSession$checkUpdate$checkUpdateRunnable$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Object, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Object, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.preload.session.AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
