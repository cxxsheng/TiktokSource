package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.091k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23469091k extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C23469091k(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IMUserRepository.LIZIZ);
        sb.append(", IMUserRepository exception");
        C0FS6.LJ(StringBuilderCache.release(sb), th);
    }
}
