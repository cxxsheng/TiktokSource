package X;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0FO5, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FO5 implements C0FO6 {
    public final C0FO6 a;
    public final C0FO4 b = new C0FO4();

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key getKey() {
        return C0FO6.LIZLLL;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) CoroutineContext.Element.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return CoroutineContext.Element.DefaultImpls.minusKey(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.plus(this, coroutineContext);
    }

    public C0FO5(C0FO6 c0fo6) {
        this.a = c0fo6;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.DefaultImpls.fold(this, r, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    @Override // X.C0FO6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation r8, kotlin.jvm.functions.Function1 r9) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1
            if (r0 == 0) goto L8e
            r4 = r8
            androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1 r4 = (androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 2
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 == r1) goto L26
            if (r0 != r3) goto L95
            kotlin.ResultKt.throwOnFailure(r2)
        L25:
            return r2
        L26:
            java.lang.Object r9 = r4.L$1
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r0 = r4.L$0
            X.0FO5 r0 = (X.C0FO5) r0
            kotlin.ResultKt.throwOnFailure(r2)
            goto L7e
        L32:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0FO4 r6 = r7.b
            r4.L$0 = r7
            r4.L$1 = r9
            r4.label = r1
            boolean r0 = r6.LIZ()
            if (r0 == 0) goto L48
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L45:
            if (r1 != r5) goto L7d
            return r5
        L48:
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
            r2.<init>(r0, r1)
            r2.initCancellability()
            java.lang.Object r1 = r6.LIZ
            monitor-enter(r1)
            java.util.List<kotlin.coroutines.Continuation<kotlin.Unit>> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L9d
            r0.add(r2)     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r1)
            kotlin.jvm.internal.ALambdaS481S0200000_8 r1 = new kotlin.jvm.internal.ALambdaS481S0200000_8
            r0 = 23
            r1.<init>(r6, r2, r0)
            r2.invokeOnCancellation(r1)
            java.lang.Object r1 = r2.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L74
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L74:
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L45
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L45
        L7d:
            r0 = r7
        L7e:
            X.0FO6 r1 = r0.a
            r0 = 0
            r4.L$0 = r0
            r4.L$1 = r0
            r4.label = r3
            java.lang.Object r2 = r1.LIZ(r4, r9)
            if (r2 != r5) goto L25
            return r5
        L8e:
            androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1 r4 = new androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1
            r4.<init>(r7, r8)
            goto L12
        L95:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L9d:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FO5.LIZ(kotlin.coroutines.Continuation, kotlin.jvm.functions.Function1):java.lang.Object");
    }
}
