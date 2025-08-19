package X;

import Y.AObjectS146S0100000_6;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298990Bh0 {
    public final LifecycleOwner LIZ;
    public boolean LIZIZ;
    public ILivePlayerClient LIZJ;
    public final AObjectS146S0100000_6 LIZLLL;

    public final ILivePlayerClient LIZ() {
        ILivePlayerClient iLivePlayerClientPlayer;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playerMute;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> playerMute2;
        if (this.LIZJ == null) {
            ILivePlatformPlayerProxy iLivePlatformPlayerProxyCurRoomPlayer = C662830PsU.a.curRoomPlayer();
            Boolean value = null;
            if (iLivePlatformPlayerProxyCurRoomPlayer != null) {
                iLivePlayerClientPlayer = iLivePlatformPlayerProxyCurRoomPlayer.player();
            } else {
                iLivePlayerClientPlayer = null;
            }
            this.LIZJ = iLivePlayerClientPlayer;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLivePlayerClient, isMute: ");
            ILivePlayerClient iLivePlayerClient = this.LIZJ;
            if (iLivePlayerClient != null && (eventHub2 = iLivePlayerClient.getEventHub()) != null && (playerMute2 = eventHub2.getPlayerMute()) != null) {
                value = playerMute2.getValue();
            }
            sb.append(value);
            ALogger.i("LivePlayerMediaManager", StringBuilderCache.release(sb));
            ILivePlayerClient iLivePlayerClient2 = this.LIZJ;
            if (iLivePlayerClient2 != null && (eventHub = iLivePlayerClient2.getEventHub()) != null && (playerMute = eventHub.getPlayerMute()) != null) {
                ALogger.i("LivePlayerMediaManager", "add playerMuteObserver");
                playerMute.observe(this.LIZ, this.LIZLLL);
            }
        }
        return this.LIZJ;
    }

    public C298990Bh0(LifecycleOwner liveCycleOwner) {
        Intrinsics.checkNotNullParameter(liveCycleOwner, "liveCycleOwner");
        this.LIZ = liveCycleOwner;
        this.LIZLLL = new AObjectS146S0100000_6(this, 139);
    }

    public final void LIZIZ(boolean z) {
        this.LIZIZ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteLiveRoom, isMute: ");
        sb.append(z);
        ALogger.i("LivePlayerMediaManager", StringBuilderCache.release(sb));
        if (z) {
            ILivePlayerClient iLivePlayerClientLIZ = LIZ();
            if (iLivePlayerClientLIZ != null) {
                iLivePlayerClientLIZ.mute("LivePlayerMediaManager.mute");
                return;
            }
            return;
        }
        ILivePlayerClient iLivePlayerClientLIZ2 = LIZ();
        if (iLivePlayerClientLIZ2 == null) {
            return;
        }
        iLivePlayerClientLIZ2.unmute("LivePlayerMediaManager.mute");
    }
}
