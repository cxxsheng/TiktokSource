package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent;
import com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$1$1;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0LQA, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LQA extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ LifecycleCoroutineScope a;
    public final /* synthetic */ C0LQB b;
    public final /* synthetic */ FireFoxCommonDataComponent c;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        BuildersKt__Builders_commonKt.launch$default(this.a, Dispatchers.getMain(), null, new FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$1$1(coroutineContext, th, this.b, this.c, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LQA(CoroutineExceptionHandler.Key key, LifecycleCoroutineScope lifecycleCoroutineScope, C2262591DaQ c2262591DaQ, FireFoxCommonDataComponent fireFoxCommonDataComponent) {
        super(key);
        this.a = lifecycleCoroutineScope;
        this.b = c2262591DaQ;
        this.c = fireFoxCommonDataComponent;
    }
}
