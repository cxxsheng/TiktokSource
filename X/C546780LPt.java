package X;

import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectTabVideoManageViewModel$doDeleteRequestOpt$1$1;
import java.util.List;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0LPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546780LPt extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C546840LPz a;
    public final /* synthetic */ List b;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.a), Dispatchers.getMain(), null, new CollectTabVideoManageViewModel$doDeleteRequestOpt$1$1(this.a, this.b, th, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C546780LPt(CoroutineExceptionHandler.Key key, C546840LPz c546840LPz, List list) {
        super(key);
        this.a = c546840LPz;
        this.b = list;
    }
}
