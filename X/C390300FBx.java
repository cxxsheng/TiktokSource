package X;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0FBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390300FBx {
    public static final C0FC3 LIZJ = new C0FC3(CoroutineExceptionHandler.Key);
    public final C390280FBv LIZ;
    public final CoroutineScope LIZIZ;

    public C390300FBx(C390280FBv c390280FBv) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        this.LIZ = c390280FBv;
        this.LIZIZ = CoroutineScopeKt.CoroutineScope(LIZJ.plus(C0FCA.LIZ).plus(emptyCoroutineContext).plus(SupervisorKt.SupervisorJob((Job) emptyCoroutineContext.get(Job.Key))));
    }
}
