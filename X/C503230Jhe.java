package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieScope;
import kotlin.Lazy;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Jhe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503230Jhe extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C503230Jhe(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        Lazy lazy = TabLottieScope.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scope error: ");
        sb.append(th);
        TabLottieScope.LIZ(StringBuilderCache.release(sb));
    }
}
