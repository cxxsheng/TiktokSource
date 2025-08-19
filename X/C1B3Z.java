package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* renamed from: X.1B3Z, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B3Z extends FlowUseCase<C2202831B3e, MLViewChannelResponse> {
    public C1B3Z() {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
    public final Flow<C09I5<MLViewChannelResponse>> LIZ(C2202831B3e c2202831B3e) {
        C2202831B3e parameters = c2202831B3e;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return ResultKt.LIZ(C2202821B3d.LIZ(parameters.LIZ, parameters.LIZIZ));
    }
}
