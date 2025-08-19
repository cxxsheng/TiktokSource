package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GC5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GC5 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C0GC5(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download error: ");
        sb.append(Log.getStackTraceString(th));
        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
    }
}
