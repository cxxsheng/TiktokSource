package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Gje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428030Gje extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C428040Gjf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C428030Gje(CoroutineExceptionHandler.Key key, C428040Gjf c428040Gjf) {
        super(key);
        this.a = c428040Gjf;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C0TF3 c0tf3 = this.a.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download error: ");
        sb.append(Log.getStackTraceString(th));
        c0tf3.LIZ(StringBuilderCache.release(sb));
        this.a.e = false;
        this.a.g = null;
    }
}
