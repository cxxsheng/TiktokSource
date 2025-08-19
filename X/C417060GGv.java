package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit.AIGCSubmitTaskManager;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417060GGv extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C417060GGv(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        AIGCSubmitTaskManager aIGCSubmitTaskManager = AIGCSubmitTaskManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitTask scope receive exception ");
        sb.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        aIGCSubmitTaskManager.getClass();
        AIGCSubmitTaskManager.LJI(strRelease);
    }
}
