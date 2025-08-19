package X;

import com.ss.android.ugc.aweme.utils.Logger;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Epy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380990Epy extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C380990Epy(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        Logger.e("IMContactsAdapt", message);
    }
}
