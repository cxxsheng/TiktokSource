package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Gn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430170Gn6 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C430170Gn6(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData() error, coroutineContext: ");
        sb.append(coroutineContext);
        sb.append(", throwable: ");
        sb.append(th.getMessage());
        PandaLog.LIZIZ("FireFoxFragment", StringBuilderCache.release(sb));
    }
}
