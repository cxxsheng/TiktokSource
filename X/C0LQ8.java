package X;

import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$1$1;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0LQ8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LQ8 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ FireFoxAwemeListFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LQ8(CoroutineExceptionHandler.Key key, FireFoxAwemeListFragment fireFoxAwemeListFragment) {
        super(key);
        this.a = fireFoxAwemeListFragment;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.a), Dispatchers.getMain(), null, new FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$1$1(coroutineContext, th, this.a, null), 2, null);
    }
}
