package androidx.compose.foundation.gestures;

import X.C0EYM;
import X.InterfaceC371030EZu;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TapGestureDetectorKt$NoPressGesture$1 extends SuspendLambda implements Function3<InterfaceC371030EZu, C0EYM, Continuation<? super Unit>, Object> {
    public int label;

    public TapGestureDetectorKt$NoPressGesture$1(Continuation<? super TapGestureDetectorKt$NoPressGesture$1> continuation) {
        super(3, continuation);
    }

    /* renamed from: invoke-d-4ec7I, reason: not valid java name */
    public final Object m66invoked4ec7I(InterfaceC371030EZu interfaceC371030EZu, long j, Continuation<? super Unit> continuation) {
        return new TapGestureDetectorKt$NoPressGesture$1(continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // kotlin.jvm.functions.Function3
    public /* synthetic */ Object invoke(InterfaceC371030EZu interfaceC371030EZu, C0EYM c0eym, Continuation<? super Unit> continuation) {
        return m66invoked4ec7I(interfaceC371030EZu, c0eym.LIZ, continuation);
    }
}
