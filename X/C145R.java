package X;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.json.JSONException;

/* renamed from: X.145R, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C145R extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C145N a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C145R(CoroutineExceptionHandler.Key key, C145N c145n) {
        super(key);
        this.a = c145n;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) throws JSONException {
        C202508145n.LIZJ(0, null, "ad_request_end", th.toString(), "0", 0);
        C145N c145n = this.a;
        c145n.e = 2;
        if (c145n.d) {
            c145n.T();
        }
    }
}
