package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C04YG;
import X.C0JUG;
import X.C1428370nAG;
import X.C1474880oNH;
import X.InterfaceC1162204Zt;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466690oA4;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService;
import com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.LiveCloudGameStartParam;
import com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.LiveGameOrientation;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CloudGameService implements InterfaceC1466690oA4, InterfaceC1466590o9u {
    public final /* synthetic */ C1428370nAG a;
    public final PluginContext b;
    public String c;
    public LiveCloudGameStartParam d;
    public final NextLiveData<Runnable> e;

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void launch() {
    }

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
        this.a.LIZIZ();
        NextLiveData<Runnable> nextLiveData = this.e;
        Object context = this.b.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        nextLiveData.removeObservers((LifecycleOwner) context);
    }

    @Override // X.InterfaceC1466590o9u
    public final void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public CloudGameService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = new C1428370nAG();
        this.b = pluginContext;
        this.c = "";
        NextLiveData<Runnable> nextLiveData = new NextLiveData<>();
        this.e = nextLiveData;
        Object context = pluginContext.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        nextLiveData.observe((LifecycleOwner) context, new Observer() { // from class: X.0oNI
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Runnable runnable = (Runnable) obj;
                C1474880oNH.LIZ("CloudGameService", "back call remove");
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
    }

    public final void LIZ(final String gameName, final String gameIcon, final String gameId, final String channelId, final List<? extends Pair<String, ? extends Object>> list, final Map<String, String> map, final LiveGameOrientation gameOrientation, final String roundId) {
        Map<String, Object> mapCreateStartParams;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(gameOrientation, "gameOrientation");
        Intrinsics.checkNotNullParameter(roundId, "roundId");
        if (!C0JUG.LIZ(this.b.getContext())) {
            C1474880oNH.LIZ("CloudGameService", "openCloudGame isAppBackground");
            this.e.postValue(new Runnable() { // from class: X.0oNK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ(gameName, gameIcon, gameId, channelId, list, map, gameOrientation, roundId);
                }
            });
            return;
        }
        this.c = gameId;
        this.d = new LiveCloudGameStartParam(gameName, gameIcon, gameId, channelId, list, map, gameOrientation);
        IGameCPCloudGameService cloudGameService = ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).getCloudGameService();
        if (cloudGameService != null && (mapCreateStartParams = cloudGameService.createStartParams(gameName, gameIcon, gameId, channelId, list, map, gameOrientation.getType(), false)) != null) {
            mapCreateStartParams.put("round_id", roundId);
            String ownerUserIdString = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, this.b.getRoomId(), 1);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            mapCreateStartParams.put("anchor_id", ownerUserIdString);
            mapCreateStartParams.put("start_type", "small_game_play");
        }
    }
}
