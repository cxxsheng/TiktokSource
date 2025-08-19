package com.bytedance.android.live.revenue.core.util;

import X.C07VH;
import X.C095C;
import X.C1635590sYU;
import X.InterfaceC1634610sWu;
import Y.AObjectS199S0200000_32;
import com.bytedance.android.live.revenue.core.util.AsyncService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AsyncService implements C07VH, C095C {
    public Object b;
    public final C1635590sYU a = new C1635590sYU();
    public final List<Continuation<Unit>> c = new ArrayList();

    public abstract Object LIZJ(Continuation<? super Unit> continuation);

    @Override // X.C07VH
    public final void onStart() {
        ContinuationKt.startCoroutine(new AnonymousClass1(this), new Continuation<Unit>() { // from class: X.0sWw
            @Override // kotlin.coroutines.Continuation
            public final CoroutineContext getContext() {
                return this.a.a;
            }

            @Override // kotlin.coroutines.Continuation
            public final void resumeWith(Object obj) {
                AsyncService asyncService = this.a;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
                if (thM1869exceptionOrNullimpl != null) {
                    obj = thM1869exceptionOrNullimpl;
                }
                asyncService.b = obj;
                Object obj2 = this.a.b;
                if (Intrinsics.areEqual(obj2, Unit.INSTANCE)) {
                    Iterator<Continuation<Unit>> it = this.a.c.iterator();
                    while (it.hasNext()) {
                        C1635580sYT.LIZ(Unit.INSTANCE, it.next());
                    }
                    ((ArrayList) this.a.c).clear();
                    return;
                }
                if (obj2 instanceof Throwable) {
                    for (Continuation<Unit> continuation : this.a.c) {
                        Object objCreateFailure = ResultKt.createFailure((Throwable) obj2);
                        Result.m1866constructorimpl(objCreateFailure);
                        continuation.resumeWith(objCreateFailure);
                    }
                }
            }
        });
    }

    @Override // X.C07VH
    public void onStop() {
        this.a.a = true;
        ((ArrayList) this.c).clear();
    }

    @Override // X.C095C
    public final boolean LIZIZ() {
        Object obj = this.b;
        if (obj == null || (obj instanceof Throwable) || Intrinsics.areEqual(obj, Boolean.valueOf(this.a.a))) {
            return false;
        }
        if (Intrinsics.areEqual(obj, Unit.INSTANCE)) {
            return true;
        }
        throw new AssertionError();
    }

    /* renamed from: com.bytedance.android.live.revenue.core.util.AsyncService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
        public AnonymousClass1(Object obj) {
            super(1, obj, AsyncService.class, "onStartAsync", "onStartAsync(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AsyncService) this.receiver).LIZJ(continuation);
        }
    }

    @Override // X.C095C
    public final Object LIZ(Continuation<? super Unit> continuation) {
        if (LIZIZ()) {
            return Unit.INSTANCE;
        }
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ((ArrayList) this.c).add(safeContinuation);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return orThrow;
        }
        return Unit.INSTANCE;
    }

    public final void LIZLLL(InterfaceC1634610sWu interfaceC1634610sWu, AObjectS199S0200000_32 block) {
        Intrinsics.checkNotNullParameter(interfaceC1634610sWu, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (interfaceC1634610sWu.LIZIZ()) {
            block.invoke(interfaceC1634610sWu);
            return;
        }
        AsyncService$use$1 asyncService$use$1 = new AsyncService$use$1(interfaceC1634610sWu, block, null);
        if (this.a.a) {
            return;
        }
        ContinuationKt.startCoroutine(asyncService$use$1, new Continuation<Unit>() { // from class: X.0sWz
            @Override // kotlin.coroutines.Continuation
            public final CoroutineContext getContext() {
                return this.a.a;
            }

            @Override // kotlin.coroutines.Continuation
            public final void resumeWith(Object obj) throws Throwable {
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
                if (thM1869exceptionOrNullimpl != null && !(thM1869exceptionOrNullimpl instanceof CancellationException)) {
                    throw thM1869exceptionOrNullimpl;
                }
            }
        });
    }
}
