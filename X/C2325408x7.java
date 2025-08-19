package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.08x7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2325408x7 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ InterfaceC2325308x6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2325408x7(CoroutineExceptionHandler.Key key, InterfaceC2325308x6 interfaceC2325308x6) {
        super(key);
        this.a = interfaceC2325308x6;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.LIZ(th);
    }
}
