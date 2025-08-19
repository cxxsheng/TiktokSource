package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadType;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendResp;
import com.ss.android.ugc.aweme.lvideo.theater.repository.TheaterApiV2;
import com.ss.android.ugc.aweme.lvideo.theater.repository.sub.RecommendRepository$getRecommend$1;
import java.util.List;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.09I3, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09I3 implements C09JE {
    public final MutableStateFlow<C09I5<List<InterfaceC2383809Fp>>> LIZ;
    public final StateFlow<C09I5<List<InterfaceC2383809Fp>>> LIZIZ;
    public final C09I4 LIZJ;
    public boolean LIZLLL;
    public int LJ;

    @Override // X.C09JE
    public final StateFlow<C09I5<List<InterfaceC2383809Fp>>> Li() {
        return this.LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.09I4] */
    public C09I3(final TheaterApiV2 api) {
        Intrinsics.checkNotNullParameter(api, "api");
        MutableStateFlow<C09I5<List<InterfaceC2383809Fp>>> MutableStateFlow = StateFlowKt.MutableStateFlow(C09I6.LIZIZ);
        this.LIZ = MutableStateFlow;
        this.LIZIZ = FlowKt.asStateFlow(MutableStateFlow);
        this.LIZJ = new FlowUseCase<Integer, RecommendResp>(api) { // from class: X.09I4
            public final TheaterApiV2 LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
                Intrinsics.checkNotNullParameter(api, "api");
                this.LIZIZ = api;
            }

            @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
            public final Flow<C09I5<RecommendResp>> LIZ(Integer num) {
                return ResultKt.LIZ(this.LIZIZ.getRecommendV1(num.intValue(), 1));
            }
        };
    }

    @Override // X.C09JE
    public final Flow LIZ(LoadType loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (loadType == LoadType.REFRESH) {
            this.LJ = 0;
            this.LIZ.setValue(C09I6.LIZIZ);
        }
        return ResultKt.LJI(FlowKt.onEach(LIZIZ(Integer.valueOf(this.LJ)), new RecommendRepository$getRecommend$1(System.currentTimeMillis(), loadType, this, null)), new ALambdaS477S0200000_4(loadType, this, 93));
    }
}
