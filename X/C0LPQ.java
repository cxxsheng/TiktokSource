package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent;
import com.ss.android.ugc.aweme.detail.ultra.context.LoadingState;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LPQ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LPQ extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ RepositoryComponent a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LPQ(CoroutineExceptionHandler.Key key, RepositoryComponent repositoryComponent) {
        super(key);
        this.a = repositoryComponent;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request Error !!! Exception :");
        sb.append(th);
        C546670LPi.LIZ("Repository", StringBuilderCache.release(sb));
        int i = C546540LOv.LIZ[this.a.LJIL().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.a.LJIILL().M70(new C546490LOq(RequestType.LOAD_LATEST), IDispatcher.EventType.NONE);
                }
            } else {
                this.a.LJIILL().M70(new C546490LOq(RequestType.LOAD_MORE), IDispatcher.EventType.NONE);
            }
        } else {
            this.a.LJIILL().M70(new C546490LOq(RequestType.REFRESH), IDispatcher.EventType.NONE);
        }
        this.a.d.setValue(LoadingState.IDLE);
    }
}
