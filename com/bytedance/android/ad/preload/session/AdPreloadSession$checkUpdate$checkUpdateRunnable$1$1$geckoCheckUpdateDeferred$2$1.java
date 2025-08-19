package com.bytedance.android.ad.preload.session;

import X.C1561370qcm;
import com.bytedance.android.ad.preload.gecko.GeckoDelegate;
import com.bytedance.geckox.model.UpdatePackage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ad.preload.session.AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$geckoCheckUpdateDeferred$2$1", f = "AdPreloadSession.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$geckoCheckUpdateDeferred$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UpdatePackage>, Object> {
    public int label;
    public final /* synthetic */ AdPreloadSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$geckoCheckUpdateDeferred$2$1(AdPreloadSession adPreloadSession, Continuation<? super AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$geckoCheckUpdateDeferred$2$1> continuation) {
        super(2, continuation);
        this.this$0 = adPreloadSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdPreloadSession$checkUpdate$checkUpdateRunnable$1$1$geckoCheckUpdateDeferred$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UpdatePackage> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            AdPreloadSession adPreloadSession = this.this$0;
            String str = adPreloadSession.c;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            GeckoDelegate geckoDelegate = adPreloadSession.i;
            if (geckoDelegate != null) {
                geckoDelegate.LIZ(str, new C1561370qcm(adPreloadSession.f, cancellableContinuationImpl));
            }
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
