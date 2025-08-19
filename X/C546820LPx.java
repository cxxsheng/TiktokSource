package X;

import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavTabVideoManageViewModel;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus;
import java.util.List;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546820LPx extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ FavTabVideoManageViewModel a;
    public final /* synthetic */ List b;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE_FAILED, null, "", this.b));
        PandaLog.LIZIZ(FunctoolsKt.LIZIZ(this.a), th.getMessage());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C546820LPx(CoroutineExceptionHandler.Key key, FavTabVideoManageViewModel favTabVideoManageViewModel, List list) {
        super(key);
        this.a = favTabVideoManageViewModel;
        this.b = list;
    }
}
