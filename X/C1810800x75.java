package X;

import android.content.Context;
import com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService;
import com.byted.mgl.merge.service.api.liveplayer.IGameLivePlayerDns;
import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;
import com.bytedance.bdp.service.plug.liveplayer.ttlive.BDPGameLivePlayerFactory;

/* renamed from: X.0x75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810800x75 implements BdpGameLivePlayerService {
    @Override // com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService
    public final IGameLivePlayerDns getLivePlayerDnsOptimizer(Context context) {
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService
    public final boolean isSupportNativeLivePlayer() {
        return true;
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService
    public final IGameTTLivePlayer createLivePlayer(Context context) {
        if (context != null) {
            return BDPGameLivePlayerFactory.Companion.createDefault(context);
        }
        return null;
    }
}
