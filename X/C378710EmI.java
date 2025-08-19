package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0EmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378710EmI extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C378710EmI(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(th.getMessage());
        sb.append("");
        UserCenterUtils.LJFF(StringBuilderCache.release(sb));
    }
}
