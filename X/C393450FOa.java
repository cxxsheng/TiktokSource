package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.0FOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393450FOa implements C0FO6 {
    public final Function0<Unit> a;
    public Throwable c;
    public final Object b = new Object();
    public List<C393460FOb<?>> d = new ArrayList();
    public List<C393460FOb<?>> e = new ArrayList();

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

    public C393450FOa(Function0<Unit> function0) {
        this.a = function0;
    }

    public final void LIZJ(Throwable th) {
        synchronized (this.b) {
            if (this.c != null) {
                return;
            }
            this.c = th;
            List<C393460FOb<?>> list = this.d;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Continuation<?> continuation = list.get(i).LIZIZ;
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                continuation.resumeWith(objCreateFailure);
            }
            this.d.clear();
        }
    }

    public final void LIZLLL(long j) {
        Object objCreateFailure;
        synchronized (this.b) {
            List<C393460FOb<?>> list = this.d;
            this.d = this.e;
            this.e = list;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C393460FOb<?> c393460FOb = list.get(i);
                Continuation<?> continuation = c393460FOb.LIZIZ;
                try {
                    objCreateFailure = c393460FOb.LIZ.invoke(Long.valueOf(j));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                continuation.resumeWith(objCreateFailure);
            }
            list.clear();
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.DefaultImpls.fold(this, r, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, X.0FOb] */
    @Override // X.C0FO6
    public final Object LIZ(Continuation continuation, Function1 function1) {
        boolean z;
        C393460FOb<?> c393460FOb;
        Function0<Unit> function0;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.b) {
            Throwable th = this.c;
            if (th != null) {
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                cancellableContinuationImpl.resumeWith(objCreateFailure);
            } else {
                objectRef.element = new C393460FOb(function1, cancellableContinuationImpl);
                if (!this.d.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                List<C393460FOb<?>> list = this.d;
                T t2 = objectRef.element;
                if (t2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("awaiter");
                    c393460FOb = null;
                } else {
                    c393460FOb = (C393460FOb) t2;
                }
                list.add(c393460FOb);
                boolean z2 = !z;
                cancellableContinuationImpl.invokeOnCancellation(new ALambdaS481S0200000_8(this, (C393450FOa) objectRef, (Ref.ObjectRef<C393460FOb<Object>>) 22));
                if (z2 && (function0 = this.a) != null) {
                    try {
                        function0.invoke();
                    } catch (Throwable th2) {
                        LIZJ(th2);
                    }
                }
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
