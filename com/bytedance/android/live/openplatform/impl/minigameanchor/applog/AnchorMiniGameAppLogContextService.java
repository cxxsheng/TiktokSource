package com.bytedance.android.live.openplatform.impl.minigameanchor.applog;

import X.AbstractC1465370o7w;
import X.C04YG;
import X.C0C7G;
import X.C1461850o2G;
import X.C1461910o2M;
import X.C1462970o44;
import X.C1467750oBm;
import X.C1469660oEr;
import X.C1929407aL;
import X.C2359291HGy;
import X.C268930AZc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorMiniGameAppLogContextService extends AbstractC1465370o7w {
    public final String TAG;
    public C1467750oBm microGameInfo;

    public final C1467750oBm getMicroGameInfo() {
        return this.microGameInfo;
    }

    public final Map<String, String> getPreviewMgCommonLogMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(getCommonParams());
        addTaskEntranceInfo(linkedHashMap);
        return linkedHashMap;
    }

    private final Map<String, String> getCommonParams() {
        LiveMode value;
        Object objLIZ;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        String frameScale;
        AnchorData anchorData;
        InterfaceC1162304Zu interfaceC1162304Zu;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_game");
        C1469660oEr.LJ(getOpenPlatformContext().g, linkedHashMap);
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c1461850o2GLIZ.c.LIZ(c1461850o2GLIZ, C1461850o2G.p[0])) == null || (objLIZ = interfaceC1162304Zu.getValue()) == null) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, getOpenPlatformContext().c, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) != null) {
                value = interfaceC1702306eoYl1.getValue();
            } else {
                value = null;
            }
            objLIZ = C0C7G.LIZ(value);
        }
        linkedHashMap.put("live_type", objLIZ);
        linkedHashMap.put("user_type", "anchor");
        Room room = getOpenPlatformContext().g;
        if (room == null || (anchorData = room.anchorData) == null || (frameScale = anchorData.getFrameScale()) == null) {
            frameScale = "";
        }
        linkedHashMap.put("frame_scale", frameScale);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorMiniGameAppLogContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.TAG = "AnchorMiniGameAppLogContextService";
    }

    public final void setMicroGameInfo(C1467750oBm c1467750oBm) {
        if (c1467750oBm != null) {
            this.microGameInfo = c1467750oBm;
        } else {
            this.microGameInfo = null;
        }
    }

    private final void addTaskEntranceInfo(Map<String, String> map) {
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        OpenPlatformMgInfoModel value;
        String string;
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
            String appId = value.getAppId();
            String str = "";
            if (appId == null) {
                appId = "";
            }
            map.put("mp_id", appId);
            String appName = value.getAppName();
            if (appName == null) {
                appName = "";
            }
            map.put("mp_name", appName);
            String gameType = value.getGameType();
            if (gameType == null) {
                gameType = "";
            }
            map.put("game_type", gameType);
            String taskId = value.getTaskId();
            if (taskId == null) {
                taskId = "";
            }
            map.put("task_id", taskId);
            String panelFrom = value.getPanelFrom();
            if (panelFrom == null) {
                panelFrom = "";
            }
            map.put("panel_from", panelFrom);
            Integer bidType = value.getBidType();
            if (bidType != null && (string = bidType.toString()) != null) {
                str = string;
            }
            map.put("bid_type", str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addInteractPanelGameInfo(Map<String, String> map) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Pair pair;
        Object first;
        String value;
        String string;
        InterfaceC1162204Zt<String> interfaceC1162204ZtRl1;
        C1467750oBm c1467750oBm = this.microGameInfo;
        String str = "";
        if (c1467750oBm != null) {
            String str2 = c1467750oBm.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            map.put("mp_id", str2);
            String str3 = c1467750oBm.LIZIZ;
            if (str3 == null) {
                str3 = "";
            }
            map.put("mp_name", str3);
            String str4 = c1467750oBm.LIZLLL;
            if (str4 == null) {
                str4 = "micro_game";
            }
            map.put("game_type", str4);
            String str5 = c1467750oBm.LIZ;
            if (str5 == null) {
                str5 = "";
            }
            map.put("game_id", str5);
            String str6 = c1467750oBm.LIZIZ;
            if (str6 == null) {
                str6 = "";
            }
            map.put("game_name", str6);
            map.put("game_category", "micro_game");
            map.put("user_type", "anchor");
            String str7 = c1467750oBm.LJIILL;
            if (str7 == null) {
                str7 = "";
            }
            map.put("source", str7);
            String str8 = c1467750oBm.LJ;
            if (str8 == null) {
                str8 = "";
            }
            map.put("task_id", str8);
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ == null || (interfaceC1162204ZtRl1 = c1462970o44LIZ.rl1()) == null || (value = interfaceC1162204ZtRl1.getValue()) == null) {
                value = "";
            }
            map.put("search_word", value);
            Integer num = c1467750oBm.LJIILJJIL;
            if (num == null || (string = num.toString()) == null) {
                string = "";
            }
            map.put("bid_type", string);
        }
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1461850o2GLIZ.i.LIZ(c1461850o2GLIZ, C1461850o2G.p[6])) != null && (pair = (Pair) interfaceC1162304Zu.getValue()) != null && (first = pair.getFirst()) != null) {
            map.put("source", first);
            Object second = pair.getSecond();
            if (second != 0) {
                str = second;
            }
            map.put("oe_source", str);
        }
    }

    public final void reportLiveRoomMgAppLog(String event, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live room event: ");
        sb.append(event);
        sb.append(", extra:");
        sb.append(map);
        C268930AZc.LIZJ(str, StringBuilderCache.release(sb));
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(getCommonParams());
        addTaskEntranceInfo(linkedHashMap);
        addInteractPanelGameInfo(linkedHashMap);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(event, false, linkedHashMap, Room.class);
    }

    public final void reportPreviewMgAppLog(String event, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preview event: ");
        sb.append(event);
        sb.append(", extra:");
        sb.append(map);
        C268930AZc.LIZJ(str, StringBuilderCache.release(sb));
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(getCommonParams());
        addTaskEntranceInfo(linkedHashMap);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(event, false, linkedHashMap, new Object[0]);
    }
}
