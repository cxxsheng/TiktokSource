package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Eck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372790Eck extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ Function2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C372790Eck(CoroutineExceptionHandler.Key key, Function2 function2) {
        super(key);
        this.a = function2;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.invoke(coroutineContext, th);
    }
}
