package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeMidRecommendFlow;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0i21, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231060i21 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ ListenAwemeMidRecommendFlow a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1231060i21(CoroutineExceptionHandler.Key key, ListenAwemeMidRecommendFlow listenAwemeMidRecommendFlow) {
        super(key);
        this.a = listenAwemeMidRecommendFlow;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        CrashlyticsWrapper.log("ListenMidAwemeRecommendFlow", "ListenAwemeRecommendFlow crashed when requesting data");
        CrashlyticsWrapper.logException(th);
        C20139813kP.LJIILIIL(-1, -1L, false, "crash", th.getMessage(), null);
        this.a.E.LIZJ(th);
    }
}
