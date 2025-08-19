package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.xtab.newtab.api.LiveTabFeedChannelApi;
import com.ss.android.ugc.aweme.xtab.newtab.middleware.FeedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2;
import com.ss.android.ugc.aweme.xtab.newtab.response.FeedFollowUpVisitResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;

/* renamed from: X.0aI4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933490aI4 implements InterfaceC934050aIy<C933160aHX, AbstractC933120aHT> {
    public Job LIZ;
    public final C933610aIG LIZIZ = new FlowUseCase<C933810aIa, FeedFollowUpVisitResponse>() { // from class: X.0aIG
        {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        }

        @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
        public final Flow<C09I5<FeedFollowUpVisitResponse>> LIZ(C933810aIa parameters) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            LiveTabFeedChannelApi.LIZ.getClass();
            return ResultKt.LIZ(C928810aAW.LIZIZ.getRevisitStartLiveInfo());
        }
    };

    @Override // X.InterfaceC934050aIy
    public final Class<AbstractC933120aHT> LIZ() {
        return AbstractC933120aHT.class;
    }

    @Override // X.InterfaceC934050aIy
    public final Object LIZIZ(C0M4N c0m4n, Object obj, InterfaceC23656098p interfaceC23656098p, Continuation continuation) {
        Job job;
        if (interfaceC23656098p instanceof C933110aHS) {
            Job job2 = this.LIZ;
            if (job2 != null && job2.isActive()) {
                JobKt__JobKt.cancel$default(job2, "normal cancel", null, 2, null);
            }
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new FeedFollowUpDataMiddleWareKt$FeedFollowUpDataMiddleWare$1$doRequest$2(this, c0m4n, null), continuation);
            if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCoroutineScope = Unit.INSTANCE;
            }
            if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return Unit.INSTANCE;
            }
            return objCoroutineScope;
        }
        if ((interfaceC23656098p instanceof C933100aHR) && (job = this.LIZ) != null && job.isActive()) {
            JobKt__JobKt.cancel$default(job, "normal cancel", null, 2, null);
        }
        return Unit.INSTANCE;
    }
}
