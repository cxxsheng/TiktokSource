package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0PCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645280PCp {
    public ILivePlayerClient LIZ;
    public final C08II LIZIZ = C08II.a;

    public final ILivePlayerClient LIZ() {
        ILivePlayerClient iLivePlayerClientPlayer;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playerMute;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> playerMute2;
        if (this.LIZ == null) {
            ILivePlatformPlayerProxy iLivePlatformPlayerProxyCurRoomPlayer = C662830PsU.a.curRoomPlayer();
            Boolean value = null;
            if (iLivePlatformPlayerProxyCurRoomPlayer != null) {
                iLivePlayerClientPlayer = iLivePlatformPlayerProxyCurRoomPlayer.player();
            } else {
                iLivePlayerClientPlayer = null;
            }
            this.LIZ = iLivePlayerClientPlayer;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLivePlayerClient, isMute: ");
            ILivePlayerClient iLivePlayerClient = this.LIZ;
            if (iLivePlayerClient != null && (eventHub2 = iLivePlayerClient.getEventHub()) != null && (playerMute2 = eventHub2.getPlayerMute()) != null) {
                value = playerMute2.getValue();
            }
            sb.append(value);
            ALogger.i("AdventureMediaManager", StringBuilderCache.release(sb));
            ILivePlayerClient iLivePlayerClient2 = this.LIZ;
            if (iLivePlayerClient2 != null && (eventHub = iLivePlayerClient2.getEventHub()) != null && (playerMute = eventHub.getPlayerMute()) != null) {
                playerMute.observeForever(this.LIZIZ);
            }
        }
        return this.LIZ;
    }
}
