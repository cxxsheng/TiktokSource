package X;

import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$1$1;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0LPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546800LPv extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C546830LPy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C546800LPv(CoroutineExceptionHandler.Key key, C546830LPy c546830LPy) {
        super(key);
        this.a = c546830LPy;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.a), Dispatchers.getMain(), null, new FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$1$1(this.a, th, null), 2, null);
    }
}
