package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GC1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GC1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0GC1(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter draft box page error: ");
        sb.append(Log.getStackTraceString(th));
        C1G59.LJI(c418110GKw, StringBuilderCache.release(sb));
    }
}
