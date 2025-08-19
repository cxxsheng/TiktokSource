package X;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutationInterruptedException;
import androidx.compose.foundation.MutatorMutex$mutate$2;
import androidx.compose.foundation.MutatorMutex$mutateWith$2;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* renamed from: X.0EzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386730EzE {
    public final AtomicReference<C386740EzF> LIZ = new AtomicReference<>(null);
    public final Mutex LIZIZ = MutexKt.Mutex$default(false, 1, null);

    public final void LIZJ(C386740EzF c386740EzF) {
        while (true) {
            C386740EzF c386740EzF2 = this.LIZ.get();
            if (c386740EzF2 != null && c386740EzF.LIZ.compareTo(c386740EzF2.LIZ) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            AtomicReference<C386740EzF> atomicReference = this.LIZ;
            while (!atomicReference.compareAndSet(c386740EzF2, c386740EzF)) {
                if (atomicReference.get() != c386740EzF2) {
                    break;
                }
            }
            if (c386740EzF2 != null) {
                c386740EzF2.LIZIZ.cancel((CancellationException) new MutationInterruptedException());
                return;
            }
            return;
        }
    }

    public static Object LIZ(C386730EzE c386730EzE, Function1 function1, Continuation continuation) {
        MutatePriority mutatePriority = MutatePriority.Default;
        c386730EzE.getClass();
        return CoroutineScopeKt.coroutineScope(new MutatorMutex$mutate$2(mutatePriority, c386730EzE, function1, null), continuation);
    }

    public final Object LIZIZ(C371180Ea9 c371180Ea9, MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new MutatorMutex$mutateWith$2(mutatePriority, this, function2, c371180Ea9, null), continuation);
    }
}
