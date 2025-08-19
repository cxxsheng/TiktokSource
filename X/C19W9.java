package X;

import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.experiment.FlowCardExecuteOptAB;
import com.ss.android.ugc.aweme.experiment.QPerformanceOptAB;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.freeflowcard.data.FreeflowNoticeApi;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19W9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19W9 extends C19WB {
    public static final C19W9 LIZLLL = new C19W9();

    @Override // X.C19WB, com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy
    public final boolean canHandle() {
        return NetworkStateManager.getInstance().LIZJ();
    }

    public static void LIZLLL() {
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C453690Hjw.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()));
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        IRetrofitService iRetrofitService = FreeflowNoticeApi.LIZ;
        Futures.addCallback(C19WA.LIZ(strRelease), new FutureCallback<BaseResponse>() { // from class: X.12kw
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final /* bridge */ /* synthetic */ void onSuccess(BaseResponse baseResponse) {
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.C19WB, com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy
    public final boolean shouldPlay(final boolean z) {
        Executor executor;
        if (QPerformanceOptAB.LIZ()) {
            Callable callable = new Callable() { // from class: X.19W1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    if (!super/*X.19WB*/.shouldPlay(z)) {
                        C19W9.LIZLLL();
                    }
                    return Unit.INSTANCE;
                }
            };
            if (!((Boolean) FlowCardExecuteOptAB.LIZ.getValue()).booleanValue() || (executor = (ThreadPoolExecutor) FlowCardExecuteOptAB.LIZIZ.getValue()) == null) {
                executor = Task.BACKGROUND_EXECUTOR;
            }
            Task.call(callable, executor);
            return true;
        }
        if (super.shouldPlay(z)) {
            return true;
        }
        LIZLLL();
        return true;
    }
}
