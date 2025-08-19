package X;

import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1;
import java.util.List;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0LPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546790LPu extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C546830LPy a;
    public final /* synthetic */ List b;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.a), Dispatchers.getMain(), null, new FireFoxTabVideoManageViewModel$doDeleteRequestOpt$1$1(this.a, this.b, th, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C546790LPu(CoroutineExceptionHandler.Key key, C546830LPy c546830LPy, List list) {
        super(key);
        this.a = c546830LPy;
        this.b = list;
    }
}
