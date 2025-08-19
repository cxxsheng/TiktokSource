package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0mHo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394610mHo extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C1394610mHo(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1G59.LJIIIIZZ(C0UAS.LIZIZ, "tarot_meta_info_task", th);
    }
}
