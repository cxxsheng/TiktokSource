package X;

import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Euo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383990Euo extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C383990Euo(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) throws Throwable {
        if (!CukaieManifest.LIZJ()) {
        } else {
            throw th;
        }
    }
}
