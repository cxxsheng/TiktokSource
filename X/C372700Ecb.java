package X;

import com.GlobalProxyLancet;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Ecb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372700Ecb extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C372700Ecb(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
    }
}
