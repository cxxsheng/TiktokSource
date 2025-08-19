package X;

import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0mGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393850mGa extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C1393850mGa(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        BeautyLog.LIZ.getClass();
        BeautyLog.LIZ(th);
    }
}
