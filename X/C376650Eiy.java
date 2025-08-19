package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Eiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376650Eiy extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C376650Eiy(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(th.getMessage());
        sb.append("");
        LocalizeLog.LIZIZ(StringBuilderCache.release(sb));
    }
}
