package X;

import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* renamed from: X.0T1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744230T1e {
    public static final CoroutineScope LIZ() {
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        return CoroutineScopeKt.CoroutineScope(C0MDO.LIZ.plus(completableJobJob$default).plus(new C744240T1f(CoroutineExceptionHandler.Key)));
    }
}
