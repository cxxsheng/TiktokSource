package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C04YG;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1466690oA4;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class TrackMiniGameCardService implements InterfaceC1466690oA4 {
    public final PluginContext a;
    public final Lazy b;

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    public final Map<String, String> LIZIZ() {
        return (Map) this.b.getValue();
    }

    public TrackMiniGameCardService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = pluginContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 405));
    }

    public final void LIZJ(boolean z) {
        String str;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZIZ());
        LIZ(linkedHashMap);
        if (z) {
            str = "cancel";
        } else {
            str = "confirm";
        }
        linkedHashMap.put("button", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_close_ad", linkedHashMap, Room.class, C274780Aj3.class);
    }

    public final void LIZLLL(boolean z) {
        String str;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZIZ());
        LIZ(linkedHashMap);
        if (z) {
            str = "cancel";
        } else {
            str = "confirm";
        }
        linkedHashMap.put("button", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_send_ad", linkedHashMap, Room.class, C274780Aj3.class);
    }

    public final void LIZ(Map<String, String> map) {
        Room value;
        String string;
        String ownerUserIdString;
        InterfaceC1162204Zt<Room> room;
        String idString = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a.getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        String str = "";
        if (value == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        if (this.a.isAnchor()) {
            map.put("anchor_id", idString);
            return;
        }
        map.put("user_id", idString);
        if (value != null && (ownerUserIdString = value.getOwnerUserIdString()) != null) {
            str = ownerUserIdString;
        }
        map.put("anchor_id", str);
    }
}
