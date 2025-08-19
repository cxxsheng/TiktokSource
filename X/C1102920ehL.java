package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0ehL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102920ehL extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C1102910ehK a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1102920ehL(CoroutineExceptionHandler.Key key, C1102910ehK c1102910ehK) {
        super(key);
        this.a = c1102910ehK;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.getClass();
        C1102910ehK.LIZ(th);
    }
}
