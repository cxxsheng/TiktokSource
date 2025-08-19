package androidx.compose.animation.core;

import X.C386710EzC;
import X.C386720EzD;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {184, 132}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class MutatorMutex$mutate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public final /* synthetic */ Function1<Continuation<Object>, Object> $block;
    public final /* synthetic */ MutatePriority $priority;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ C386710EzC this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MutatorMutex$mutate$2(MutatePriority mutatePriority, C386710EzC c386710EzC, Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super MutatorMutex$mutate$2> continuation) {
        super(2, continuation);
        this.$priority = mutatePriority;
        this.this$0 = c386710EzC;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MutatorMutex$mutate$2 mutatorMutex$mutate$2 = new MutatorMutex$mutate$2(this.$priority, this.this$0, this.$block, continuation);
        mutatorMutex$mutate$2.L$0 = obj;
        return mutatorMutex$mutate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00e6: INVOKE (r3 I:kotlinx.coroutines.sync.Mutex), (r4 I:java.lang.Object) INTERFACE call: kotlinx.coroutines.sync.Mutex.unlock(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:17170662), block:B:55:0x00e6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutexUnlock;
        C386720EzD c386720EzD;
        boolean z;
        C386710EzC c386710EzC;
        Mutex mutex;
        Function1<Continuation<Object>, Object> function1;
        boolean z2;
        Object obj2;
        AtomicReference<C386720EzD> atomicReference;
        Object obj3;
        AtomicReference<C386720EzD> atomicReference2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            c386710EzC = (C386710EzC) this.L$2;
                            mutex = (Mutex) this.L$1;
                            obj2 = this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                obj3 = obj2;
                                atomicReference2 = c386710EzC.LIZ;
                                while (!atomicReference2.compareAndSet(obj3, null) && atomicReference2.get() == obj3) {
                                }
                                mutex.unlock(null);
                                return obj;
                            } catch (Throwable th) {
                                th = th;
                                atomicReference = c386710EzC.LIZ;
                                while (!atomicReference.compareAndSet(obj2, null)) {
                                }
                                throw th;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c386710EzC = (C386710EzC) this.L$3;
                    function1 = (Function1) this.L$2;
                    mutex = (Mutex) this.L$1;
                    Object obj4 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj4;
                } else {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    MutatePriority mutatePriority = this.$priority;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.Key);
                    Intrinsics.checkNotNull(element);
                    C386720EzD c386720EzD2 = new C386720EzD(mutatePriority, (Job) element);
                    C386710EzC c386710EzC2 = this.this$0;
                    do {
                        c386720EzD = c386710EzC2.LIZ.get();
                        z = false;
                        if (c386720EzD != null) {
                            if (c386720EzD2.LIZ.compareTo(c386720EzD.LIZ) >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        AtomicReference<C386720EzD> atomicReference3 = c386710EzC2.LIZ;
                        while (true) {
                            if (atomicReference3.compareAndSet(c386720EzD, c386720EzD2)) {
                                z = true;
                                break;
                            }
                            if (atomicReference3.get() != c386720EzD) {
                                break;
                            }
                        }
                    } while (!z);
                    if (c386720EzD != null) {
                        c386720EzD.LIZIZ.cancel((CancellationException) new MutationInterruptedException());
                    }
                    c386710EzC = this.this$0;
                    mutex = c386710EzC.LIZIZ;
                    function1 = this.$block;
                    this.L$0 = c386720EzD2;
                    this.L$1 = mutex;
                    this.L$2 = function1;
                    this.L$3 = c386710EzC;
                    this.label = 1;
                    obj2 = c386720EzD2;
                    if (mutex.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.L$0 = obj2;
                this.L$1 = mutex;
                this.L$2 = c386710EzC;
                this.L$3 = null;
                this.label = 2;
                obj = function1.invoke(this);
                obj3 = obj2;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                atomicReference2 = c386710EzC.LIZ;
                while (!atomicReference2.compareAndSet(obj3, null)) {
                }
                mutex.unlock(null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                atomicReference = c386710EzC.LIZ;
                while (!atomicReference.compareAndSet(obj2, null) && atomicReference.get() == obj2) {
                }
                throw th;
            }
        } catch (Throwable th3) {
            mutexUnlock.unlock(null);
            throw th3;
        }
    }
}
