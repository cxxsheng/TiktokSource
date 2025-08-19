package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0mGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393870mGc extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C1393870mGc(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("draftTrans coroutineExceptionHandler : ");
        sb.append(Log.getStackTraceString(th));
        interfaceC1382700lybLIZJ.e(StringBuilderCache.release(sb));
    }
}
