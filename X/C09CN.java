package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.longervideo.landscape.datasource.LandscapeDefaultDataSource;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.09CN, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09CN extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ LandscapeDefaultDataSource a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09CN(CoroutineExceptionHandler.Key key, LandscapeDefaultDataSource landscapeDefaultDataSource) {
        super(key);
        this.a = landscapeDefaultDataSource;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.LJFF = null;
        EnsureManager.ensureNotReachHere(th, "LandscapeDefault preLoad failed");
    }
}
