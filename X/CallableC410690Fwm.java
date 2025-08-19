package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.profile.privateForward.ForwardAwemeApi;
import com.ss.android.ugc.aweme.profile.privateForward.ForwardAwemeList;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class CallableC410690Fwm<V> implements Callable {
    public final /* synthetic */ int a;

    public CallableC410690Fwm(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C410700Fwn c410700Fwn = ForwardAwemeApi.LIZ;
        int i = this.a;
        c410700Fwn.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(ForwardAwemeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ListenableFuture<ForwardAwemeList> listenableFutureQueryForwardAwemeList = ((ForwardAwemeApi) objCreate).queryForwardAwemeList(12, i);
        if (listenableFutureQueryForwardAwemeList != null) {
            return listenableFutureQueryForwardAwemeList.get();
        }
        return null;
    }
}
