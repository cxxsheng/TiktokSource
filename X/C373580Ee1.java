package X;

import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0Ee1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373580Ee1 {
    public static CoroutineScope LIZ() {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C373570Ee0(CoroutineExceptionHandler.Key)));
    }
}
