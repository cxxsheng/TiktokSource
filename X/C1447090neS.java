package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.minigame.MiniGameStartLiveViewModel;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.livesdkapi.minigame.CanStartLiveStatus;
import com.bytedance.bpea.cert.token.TokenCert;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0neS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447090neS extends AbstractC1446310ndC {
    public MiniGameStartLiveViewModel LIZ;
    public final TokenCert LIZIZ = TokenCert.Companion.with("bpea-live_start_live_network_check");

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL chain) {
        InterfaceC1162204Zt<CanStartLiveStatus> interfaceC1162204ZtBl1;
        InterfaceC1162204Zt<CanStartLiveStatus> interfaceC1162204ZtBl12;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Context context = chain.LIZJ.LIZ;
        if (!NetworkUtils.LJ(context)) {
            MiniGameStartLiveViewModel miniGameStartLiveViewModel = this.LIZ;
            if (miniGameStartLiveViewModel != null && (interfaceC1162204ZtBl12 = miniGameStartLiveViewModel.bl1()) != null) {
                interfaceC1162204ZtBl12.setValue(CanStartLiveStatus.NO_NETWORK);
                return;
            }
            return;
        }
        if (NetworkUtils.LIZIZ(context, this.LIZIZ) == NetworkUtils.NetworkType.MOBILE_2G) {
            MiniGameStartLiveViewModel miniGameStartLiveViewModel2 = this.LIZ;
            if (miniGameStartLiveViewModel2 != null && (interfaceC1162204ZtBl1 = miniGameStartLiveViewModel2.bl1()) != null) {
                interfaceC1162204ZtBl1.setValue(CanStartLiveStatus.BAD_NETWORK);
                return;
            }
            return;
        }
        chain.process();
    }
}
