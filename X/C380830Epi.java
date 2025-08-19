package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.ObservableEmitter;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Epi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380830Epi extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ ObservableEmitter a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C380830Epi(CoroutineExceptionHandler.Key key, ObservableEmitter observableEmitter) {
        super(key);
        this.a = observableEmitter;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("suspend func error, ");
        sb.append(th.getMessage());
        C379350EnK.LIZIZ(StringBuilderCache.release(sb));
        this.a.onError(th);
    }
}
