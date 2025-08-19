package com.bytedance.android.ad.preload.session.generic;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ad.preload.session.generic.GenericAdPreloadSession$loadFromDisk$2", f = "GenericAdPreloadSession.kt", i = {0}, l = {91}, m = "invokeSuspend", n = {"checker"}, s = {"L$1"})
/* loaded from: classes26.dex */
public final class GenericAdPreloadSession$loadFromDisk$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ GenericAdPreloadSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericAdPreloadSession$loadFromDisk$2(GenericAdPreloadSession genericAdPreloadSession, Continuation<? super GenericAdPreloadSession$loadFromDisk$2> continuation) {
        super(2, continuation);
        this.this$0 = genericAdPreloadSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenericAdPreloadSession$loadFromDisk$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00da -> B:6:0x0019). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ad.preload.session.generic.GenericAdPreloadSession$loadFromDisk$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
