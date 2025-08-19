package androidx.compose.foundation;

import X.C386730EzE;
import X.C386740EzF;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", f = "MutatorMutex.kt", i = {0, 0, 1, 1}, l = {220, 173}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class MutatorMutex$mutateWith$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public final /* synthetic */ Function2<Object, Continuation<Object>, Object> $block;
    public final /* synthetic */ MutatePriority $priority;
    public final /* synthetic */ Object $receiver;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ C386730EzE this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MutatorMutex$mutateWith$2(MutatePriority mutatePriority, C386730EzE c386730EzE, Function2<Object, ? super Continuation<Object>, ? extends Object> function2, Object obj, Continuation<? super MutatorMutex$mutateWith$2> continuation) {
        super(2, continuation);
        this.$priority = mutatePriority;
        this.this$0 = c386730EzE;
        this.$block = function2;
        this.$receiver = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MutatorMutex$mutateWith$2 mutatorMutex$mutateWith$2 = new MutatorMutex$mutateWith$2(this.$priority, this.this$0, this.$block, this.$receiver, continuation);
        mutatorMutex$mutateWith$2.L$0 = obj;
        return mutatorMutex$mutateWith$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00b0: INVOKE (r5 I:kotlinx.coroutines.sync.Mutex), (r3 I:java.lang.Object) INTERFACE call: kotlinx.coroutines.sync.Mutex.unlock(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:17170608), block:B:35:0x00b0 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutexUnlock;
        C386730EzE c386730EzE;
        Mutex mutex;
        Function2<Object, Continuation<Object>, Object> function2;
        Object obj2;
        Object obj3;
        AtomicReference<C386740EzF> atomicReference;
        Object obj4;
        AtomicReference<C386740EzF> atomicReference2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            c386730EzE = (C386730EzE) this.L$2;
                            mutex = (Mutex) this.L$1;
                            obj3 = this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                obj4 = obj3;
                                atomicReference2 = c386730EzE.LIZ;
                                while (!atomicReference2.compareAndSet(obj4, null) && atomicReference2.get() == obj4) {
                                }
                                mutex.unlock(null);
                                return obj;
                            } catch (Throwable th) {
                                th = th;
                                atomicReference = c386730EzE.LIZ;
                                while (!atomicReference.compareAndSet(obj3, null) && atomicReference.get() == obj3) {
                                }
                                throw th;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c386730EzE = (C386730EzE) this.L$4;
                    obj2 = this.L$3;
                    function2 = (Function2) this.L$2;
                    mutex = (Mutex) this.L$1;
                    Object obj5 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj3 = obj5;
                } else {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    MutatePriority mutatePriority = this.$priority;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.Key);
                    Intrinsics.checkNotNull(element);
                    C386740EzF c386740EzF = new C386740EzF(mutatePriority, (Job) element);
                    this.this$0.LIZJ(c386740EzF);
                    c386730EzE = this.this$0;
                    mutex = c386730EzE.LIZIZ;
                    function2 = this.$block;
                    obj2 = this.$receiver;
                    this.L$0 = c386740EzF;
                    this.L$1 = mutex;
                    this.L$2 = function2;
                    this.L$3 = obj2;
                    this.L$4 = c386730EzE;
                    this.label = 1;
                    obj3 = c386740EzF;
                    if (mutex.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.L$0 = obj3;
                this.L$1 = mutex;
                this.L$2 = c386730EzE;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
                obj = function2.invoke(obj2, this);
                obj4 = obj3;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                atomicReference2 = c386730EzE.LIZ;
                while (!atomicReference2.compareAndSet(obj4, null)) {
                }
                mutex.unlock(null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                atomicReference = c386730EzE.LIZ;
                while (!atomicReference.compareAndSet(obj3, null)) {
                }
                throw th;
            }
        } catch (Throwable th3) {
            mutexUnlock.unlock(null);
            throw th3;
        }
    }
}
