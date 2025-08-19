package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.09Gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2386909Gu extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C2386909Gu(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1776240wDL.LIZJ.LJI("ILAAlbumAggregateRepo", th);
    }
}
