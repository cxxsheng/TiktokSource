package X;

import androidx.compose.animation.core.MutatePriority;
import androidx.compose.animation.core.MutatorMutex$mutate$2;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* renamed from: X.0EzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386710EzC {
    public final AtomicReference<C386720EzD> LIZ = new AtomicReference<>(null);
    public final Mutex LIZIZ = MutexKt.Mutex$default(false, 1, null);

    public static Object LIZ(C386710EzC c386710EzC, Function1 function1, Continuation continuation) {
        MutatePriority mutatePriority = MutatePriority.Default;
        c386710EzC.getClass();
        return CoroutineScopeKt.coroutineScope(new MutatorMutex$mutate$2(mutatePriority, c386710EzC, function1, null), continuation);
    }
}
