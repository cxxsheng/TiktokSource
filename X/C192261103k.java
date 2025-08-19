package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.103k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192261103k extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ InterfaceC192256103f a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C192261103k(CoroutineExceptionHandler.Key key, C192263103m c192263103m) {
        super(key);
        this.a = c192263103m;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.onError(th);
    }
}
