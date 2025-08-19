package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeListFlow;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0i1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231020i1x extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ ListenAwemeListFlow a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1231020i1x(CoroutineExceptionHandler.Key key, ListenAwemeListFlow listenAwemeListFlow) {
        super(key);
        this.a = listenAwemeListFlow;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        CrashlyticsWrapper.log("ListenAwemeRecommendFlow", "ListenAwemeRecommendFlow crashed when requesting data");
        CrashlyticsWrapper.logException(th);
        this.a.B.LIZJ(th);
    }
}
