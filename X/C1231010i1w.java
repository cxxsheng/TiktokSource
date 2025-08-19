package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0i1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231010i1w extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ ListenAwemeFavoriteFlow a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1231010i1w(CoroutineExceptionHandler.Key key, ListenAwemeFavoriteFlow listenAwemeFavoriteFlow) {
        super(key);
        this.a = listenAwemeFavoriteFlow;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        CrashlyticsWrapper.log("ListenAwemeRecommendFlow", "ListenAwemeRecommendFlow crashed when requesting data");
        CrashlyticsWrapper.logException(th);
        ((C1231120i27) this.a.B.getValue()).LIZJ(th);
    }
}
