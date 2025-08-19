package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0KdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526150KdW extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C526150KdW(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1868270ybm.LIZJ.LJI("album_livephoto", th);
    }
}
