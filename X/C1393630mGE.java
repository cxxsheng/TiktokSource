package X;

import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* renamed from: X.0mGE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393630mGE {
    public static final CoroutineScope LIZ() {
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        return CoroutineScopeKt.CoroutineScope(C0MDR.LIZ.plus(completableJobJob$default).plus(new C1393850mGa(CoroutineExceptionHandler.Key)));
    }
}
