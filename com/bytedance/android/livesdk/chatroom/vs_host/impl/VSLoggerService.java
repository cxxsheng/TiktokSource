package com.bytedance.android.livesdk.chatroom.vs_host.impl;

import X.AbstractC1816306xC;
import X.C04YG;
import X.C06ZD;
import X.C076D;
import X.C076E;
import X.C07VH;
import X.C1020003s3;
import X.C18490075x;
import X.C2359291HGy;
import X.C274770Aj2;
import X.C274780Aj3;
import X.C930870aDq;
import X.InterfaceC1702406ep;
import X.InterfaceC18484075r;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.status.api.IAggregateService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS54S1000000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class VSLoggerService implements C07VH, InterfaceC18484075r {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18484075r
    public final JSONObject getPlayerStatsLog() {
        IAggregateService iAggregateService = (IAggregateService) ServiceManager.getService(IAggregateService.class);
        if (iAggregateService != null) {
            return iAggregateService.getPlayerStatsLog();
        }
        return null;
    }

    @Override // X.InterfaceC18484075r
    public final boolean LJII(Object obj) {
        if (obj == null) {
            return false;
        }
        return obj instanceof C274770Aj2;
    }

    @Override // X.InterfaceC18484075r
    public final Map<String, String> LJIIIIZZ(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        return VSRoomLog.LJJIL.buildVSRoomLog(room).LIZIZ();
    }

    @Override // X.InterfaceC18484075r
    public final ILiveLogFilter LJIILIIL(Class cls) {
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(cls);
        if (!(filter instanceof ILiveLogFilter)) {
            return null;
        }
        return filter;
    }

    @Override // X.InterfaceC18484075r
    public final void LIZIZ(DataCenter dataCenter) {
        InterfaceC1702406ep<C06ZD> interfaceC1702406epAm1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epAm1 = roomContextLIZLLL.am1()) != null) {
            interfaceC1702406epAm1.LIZ(new ALambdaS54S1000000_3("livesdk_screen_shot_icon_show", 5));
        }
    }

    @Override // X.InterfaceC18484075r
    public final InterfaceC1702406ep<C06ZD> LJIIJJI(DataCenter dataCenter) {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null) {
            return roomContextLIZLLL.am1();
        }
        return null;
    }

    @Override // X.InterfaceC18484075r
    public final Map<String, String> LIZLLL(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Room room = (Room) dataCenter.get("data_room");
        if (room == null) {
            return new LinkedHashMap();
        }
        LiveVSLog.p.getClass();
        return C930870aDq.LIZIZ(room).LIZ();
    }

    @Override // X.InterfaceC18484075r
    public final Map<String, String> LIZJ(VSLinkedRoomNode roomNode) {
        Long lValueOf;
        int i;
        String str;
        EpisodeMod episodeMod;
        Intrinsics.checkNotNullParameter(roomNode, "roomNode");
        String str2 = null;
        LiveVSLog liveVSLog = new LiveVSLog(null, null, null, null, 0, 8191);
        Episode episodeExtra = roomNode.getEpisodeExtra();
        if (episodeExtra != null) {
            lValueOf = Long.valueOf(episodeExtra.getId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        liveVSLog.c = strValueOf;
        Episode episodeExtra2 = roomNode.getEpisodeExtra();
        if (episodeExtra2 != null) {
            str2 = episodeExtra2.itemId;
        }
        String strValueOf2 = String.valueOf(str2);
        Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
        liveVSLog.a = strValueOf2;
        Episode episodeExtra3 = roomNode.getEpisodeExtra();
        int i2 = 0;
        if (episodeExtra3 != null && (episodeMod = episodeExtra3.episodeMod) != null) {
            i = episodeMod.episodeStage;
        } else {
            i = 0;
        }
        liveVSLog.g = i;
        Episode episodeExtra4 = roomNode.getEpisodeExtra();
        if (episodeExtra4 == null || (str = episodeExtra4.seasonId) == null) {
            str = "";
        }
        liveVSLog.d = str;
        Episode episodeExtra5 = roomNode.getEpisodeExtra();
        if (episodeExtra5 != null) {
            i2 = episodeExtra5.style;
        }
        liveVSLog.i = i2;
        return liveVSLog.LIZ();
    }

    @Override // X.InterfaceC18484075r
    public final String LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if ((obj instanceof AbstractC1816306xC) && !C1020003s3.LIZIZ(key)) {
            return ((AbstractC1816306xC) obj).LIZ.get(key);
        }
        return "";
    }

    @Override // X.InterfaceC18484075r
    public final boolean LJIIIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if ((obj instanceof AbstractC1816306xC) && !C1020003s3.LIZIZ(key)) {
            return ((AbstractC1816306xC) obj).LIZ.containsKey(key);
        }
        return false;
    }

    @Override // X.InterfaceC18484075r
    public final void LJIIJ(Class<?> cls, Map<String, String> map) {
        ILiveLogFilter filter;
        Map<String, String> map2;
        if (map != null && (filter = C2359291HGy.LIZLLL().getFilter(cls)) != null && (map2 = filter.getMap()) != null) {
            map2.putAll(map);
        }
    }

    @Override // X.InterfaceC18484075r
    public final void LJFF(final int i, final long j, DataCenter dataCenter) {
        Room room;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        C076D.LIZIZ("landscape_room_interaction_show", dataCenter, room, new Function1<C076E, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.vs_host.impl.VSLoggerService$landscapeInteractionShowLog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C076E c076e) {
                C076E eventReport = c076e;
                Intrinsics.checkNotNullParameter(eventReport, "$this$eventReport");
                eventReport.LIZJ.put("interaction_show_pv", Integer.valueOf(i));
                eventReport.LIZJ.put("interaction_show_duration", Long.valueOf(j));
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC18484075r
    public final void LJIILLIIL(DataCenter dataCenter, String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C18490075x.LIZ(dataCenter).LIZJ(eventName, map, new Object[0]);
    }

    @Override // X.InterfaceC18484075r
    public final void sendLog(String str, Map<String, String> map, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        C2359291HGy.LIZLLL().sendLog(str, map, Arrays.copyOf(args, args.length));
    }

    @Override // X.InterfaceC18484075r
    public final void LJIILJJIL(DataCenter dataCenter, String eventName, Map<String, String> map) {
        InterfaceC1702406ep<C06ZD> interfaceC1702406epAm1;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epAm1 = roomContextLIZLLL.am1()) != null) {
            interfaceC1702406epAm1.LIZ(new ALambdaS129S1100000_3(eventName, (String) map, (Map<String, String>) 15));
        }
    }

    @Override // X.InterfaceC18484075r
    public final void LJIILL(String str, String eventBelong, String eventType, String eventPage, Map map) {
        Intrinsics.checkNotNullParameter(eventBelong, "eventBelong");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = eventBelong;
        c274780Aj3.LJFF = eventType;
        c274780Aj3.LIZIZ = eventPage;
        iLiveLoggerLIZLLL.sendLogNoPrefix(str, map, c274780Aj3, Room.class);
    }
}
