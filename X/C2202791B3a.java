package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.api.PadMLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLRecommendUserResponse;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* renamed from: X.1B3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202791B3a extends FlowUseCase<C405990FpC, PadMLRecommendUserResponse> {
    public C2202791B3a() {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
    public final Flow<C09I5<PadMLRecommendUserResponse>> LIZ(C405990FpC c405990FpC) {
        C405990FpC parameters = c405990FpC;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        PadMLVideoChannelApi.LIZ.getClass();
        return ResultKt.LIZ(C20293514Ly.LIZIZ.getRecommendUser(parameters.LIZ, parameters.LIZIZ));
    }
}
