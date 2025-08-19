package X;

import com.ss.android.ugc.aweme.port.BridgeCallback;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0L7C, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7C extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ BridgeCallback a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0L7C(CoroutineExceptionHandler.Key key, BridgeCallback bridgeCallback) {
        super(key);
        this.a = bridgeCallback;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1387700m6f.LJFF(th);
        BridgeCallback bridgeCallback = this.a;
        if (bridgeCallback != null) {
            bridgeCallback.finishCall();
        }
    }
}
