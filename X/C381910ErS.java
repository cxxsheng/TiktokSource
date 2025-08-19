package X;

import io.reactivex.ObservableEmitter;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0ErS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381910ErS extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ ObservableEmitter a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C381910ErS(CoroutineExceptionHandler.Key key, ObservableEmitter observableEmitter) {
        super(key);
        this.a = observableEmitter;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.onError(th);
    }
}
