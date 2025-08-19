package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.api.PadMLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLWatchHistoryResponse;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* renamed from: X.1B3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202801B3b extends FlowUseCase<C09FF, PadMLWatchHistoryResponse> {
    public C2202801B3b() {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
    public final Flow<C09I5<PadMLWatchHistoryResponse>> LIZ(C09FF c09ff) {
        C09FF parameters = c09ff;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        PadMLVideoChannelApi.LIZ.getClass();
        return ResultKt.LIZ(C20293514Ly.LIZIZ.getWatchHistory(parameters.LIZ, parameters.LIZIZ));
    }
}
