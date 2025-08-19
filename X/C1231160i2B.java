package X;

import com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0i2B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231160i2B extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C1231160i2B(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        BgPlayAwemeRecommendFlow.i.getClass();
        CrashlyticsWrapper.log(BgPlayAwemeRecommendFlow.j, "BgPlayAwemeRecommendFlow crashed when requesting data");
        CrashlyticsWrapper.logException(th);
    }
}
