package X;

import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.097d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23618097d {
    public static final CoroutineScope LIZ(boolean z) {
        CompletableJob completableJobJob$default;
        if (z) {
            completableJobJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        } else {
            completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        }
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(completableJobJob$default).plus(new C23619097e(CoroutineExceptionHandler.Key)));
    }
}
