package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.utils;

import X.C1616140s37;
import X.C1616200s3D;
import X.C274780Aj3;
import X.C944720aaB;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import com.bytedance.android.live.base.model.message.IMatchHotMessage;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.MatchData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MatchLogHelper {
    public static final Boolean LIZ = new SettingKey<Boolean>() { // from class: X.0Unh
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event ImgDownloadFailed;
        public static final Event ImgDownloadSuccess;
        public final LiveTracingMonitor.EventModule eventModule;
        public final String eventName;
        public final boolean extraALog;
        public final boolean reportInLocalTest;

        public Event() {
            throw null;
        }

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public final LiveTracingMonitor.EventModule getEventModule() {
            return this.eventModule;
        }

        public final String getEventName() {
            return this.eventName;
        }

        public final boolean getExtraALog() {
            return this.extraALog;
        }

        public final boolean getReportInLocalTest() {
            return this.reportInLocalTest;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.MATCH_TRAY;
            Event event = new Event("ImgDownloadSuccess", 0, "live_match_tray_download_success", eventModule, false, false, 12, null);
            ImgDownloadSuccess = event;
            Event event2 = new Event("ImgDownloadFailed", 1, "live_match_tray_download_failed", eventModule, false, false, 12, null);
            ImgDownloadFailed = event2;
            Event[] eventArr = {event, event2};
            $VALUES = eventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i, String str2, LiveTracingMonitor.EventModule eventModule, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            z = (i2 & 4) != 0 ? false : z;
            z2 = (i2 & 8) != 0 ? true : z2;
            this.eventName = str2;
            this.eventModule = eventModule;
            this.extraALog = z;
            this.reportInLocalTest = z2;
        }
    }

    public static void LIZLLL(String str, Map map) {
        MiddlewareLiveLogger.inst().sendLog(str, map, IRoom.class, C274780Aj3.class);
    }

    public static void LIZJ(HotMsgType msg, int i, String tryTimes) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tryTimes, "tryTimes");
        if (!LIZ.booleanValue()) {
            return;
        }
        Event event = Event.ImgDownloadSuccess;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        IRoom value = null;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            value = room.getValue();
        }
        LIZ(event, value, msg, i, tryTimes).LIZ().LIZ();
    }

    public static void LIZIZ(HotMsgType msg, int i, String tryTimes, String exception) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tryTimes, "tryTimes");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (!LIZ.booleanValue()) {
            return;
        }
        Event event = Event.ImgDownloadFailed;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        IRoom value = null;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null) {
            value = room.getValue();
        }
        C944720aaB c944720aaBLIZ = LIZ(event, value, msg, i, tryTimes);
        c944720aaBLIZ.LJIIIIZZ(exception, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
        c944720aaBLIZ.LIZ().LIZ();
    }

    public static C944720aaB LIZ(Event event, IRoom iRoom, HotMsgType hotMsgType, int i, String str) {
        String str2;
        String str3;
        IMatchRoomInfo matchRoomInfo;
        MatchRoomInfo matchRoomInfo2;
        MatchData matchData;
        C944720aaB c944720aaB = new C944720aaB(event.getEventName(), event.getEventModule());
        if (iRoom != null) {
            c944720aaB.LJIIIIZZ(String.valueOf(iRoom.getRoomId()), "room_id");
            IEpisodeExtraInfo episodeExtra = iRoom.getEpisodeExtra();
            Long lValueOf = null;
            if (episodeExtra != null) {
                matchRoomInfo = episodeExtra.getMatchRoomInfo();
            } else {
                matchRoomInfo = null;
            }
            if ((matchRoomInfo instanceof MatchRoomInfo) && (matchRoomInfo2 = (MatchRoomInfo) matchRoomInfo) != null && (matchData = matchRoomInfo2.getMatchData()) != null) {
                lValueOf = Long.valueOf(matchData.getMatchId());
            }
            c944720aaB.LJIIIIZZ(lValueOf, "match_id");
        }
        if (hotMsgType == HotMsgType.AggregateMsg) {
            str2 = "polymerize";
        } else if (hotMsgType == HotMsgType.ConfrontMsg) {
            str2 = "battle";
        } else {
            str2 = "null";
        }
        c944720aaB.LJ("tray_type", str2);
        if (i == 0) {
            str3 = "background";
        } else {
            str3 = "icon";
        }
        c944720aaB.LJ("img_type", str3);
        c944720aaB.LJ("try_times", str);
        c944720aaB.LJFF = event.getExtraALog();
        c944720aaB.LJI = event.getReportInLocalTest();
        return c944720aaB;
    }

    public static void LJ(HotMsgType msg, DataCenter dataCenter, boolean z, C1616200s3D c1616200s3D, long j) {
        String content;
        IMatchHotMessage curShowMsg;
        IMatchHotMessage curShowMsg2;
        String string;
        IMatchHotMessage curShowMsg3;
        Long lValueOf;
        String matchAgainstLeftName;
        String content2;
        Long lValueOf2;
        Long lValueOf3;
        String matchAgainstRightName;
        String content3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Long lValueOf4 = null;
        String str = "";
        if (msg == HotMsgType.ConfrontMsg) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("sequence_type", "battle");
            linkedHashMap.put("team_type", "home_team");
            IMatchHotMessage iMatchHotMessage = C1616140s37.LIZJ;
            if (iMatchHotMessage != null) {
                lValueOf = Long.valueOf(iMatchHotMessage.getSequenceId());
            } else {
                lValueOf = null;
            }
            linkedHashMap.put("sequence_id", String.valueOf(lValueOf));
            IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
            if (iInteractivityInjectService == null || (matchAgainstLeftName = iInteractivityInjectService.getMatchAgainstLeftName(dataCenter)) == null) {
                matchAgainstLeftName = "";
            }
            linkedHashMap.put("team_name", matchAgainstLeftName);
            IMatchHotMessage iMatchHotMessage2 = C1616140s37.LIZJ;
            if (iMatchHotMessage2 == null || (content2 = iMatchHotMessage2.getContent()) == null) {
                content2 = "";
            }
            linkedHashMap.put("prompt", content2);
            if (z) {
                LIZLLL("livesdk_live_message_collection_show", linkedHashMap);
            } else {
                linkedHashMap.put("duration", String.valueOf(j));
                IMatchHotMessage iMatchHotMessage3 = C1616140s37.LIZJ;
                if (iMatchHotMessage3 != null) {
                    lValueOf2 = Long.valueOf(iMatchHotMessage3.getCount());
                } else {
                    lValueOf2 = null;
                }
                linkedHashMap.put("message_num", String.valueOf(lValueOf2));
                LIZLLL("livesdk_live_message_collection_imp", linkedHashMap);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("sequence_type", "battle");
            linkedHashMap2.put("team_type", "guest_team");
            IMatchHotMessage iMatchHotMessage4 = C1616140s37.LIZLLL;
            if (iMatchHotMessage4 != null) {
                lValueOf3 = Long.valueOf(iMatchHotMessage4.getSequenceId());
            } else {
                lValueOf3 = null;
            }
            linkedHashMap2.put("sequence_id", String.valueOf(lValueOf3));
            IInteractivityInjectService iInteractivityInjectService2 = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
            if (iInteractivityInjectService2 == null || (matchAgainstRightName = iInteractivityInjectService2.getMatchAgainstRightName(dataCenter)) == null) {
                matchAgainstRightName = "";
            }
            linkedHashMap2.put("team_name", matchAgainstRightName);
            IMatchHotMessage iMatchHotMessage5 = C1616140s37.LIZLLL;
            if (iMatchHotMessage5 != null && (content3 = iMatchHotMessage5.getContent()) != null) {
                str = content3;
            }
            linkedHashMap2.put("prompt", str);
            if (z) {
                LIZLLL("livesdk_live_message_collection_show", linkedHashMap2);
                return;
            }
            linkedHashMap2.put("duration", String.valueOf(j));
            IMatchHotMessage iMatchHotMessage6 = C1616140s37.LIZLLL;
            if (iMatchHotMessage6 != null) {
                lValueOf4 = Long.valueOf(iMatchHotMessage6.getCount());
            }
            linkedHashMap2.put("message_num", String.valueOf(lValueOf4));
            LIZLLL("livesdk_live_message_collection_imp", linkedHashMap2);
            return;
        }
        if (msg != HotMsgType.AggregateMsg) {
            return;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (c1616200s3D == null || (curShowMsg3 = c1616200s3D.getCurShowMsg()) == null || (content = curShowMsg3.getContent()) == null) {
            content = "";
        }
        linkedHashMap3.put("prompt", content);
        linkedHashMap3.put("sequence_type", "polymerize");
        if (c1616200s3D != null && (curShowMsg2 = c1616200s3D.getCurShowMsg()) != null && (string = Long.valueOf(curShowMsg2.getSequenceId()).toString()) != null) {
            str = string;
        }
        linkedHashMap3.put("sequence_id", str);
        if (z) {
            LIZLLL("livesdk_live_message_collection_show", linkedHashMap3);
            return;
        }
        linkedHashMap3.put("duration", String.valueOf(j));
        if (c1616200s3D != null && (curShowMsg = c1616200s3D.getCurShowMsg()) != null) {
            lValueOf4 = Long.valueOf(curShowMsg.getCount());
        }
        linkedHashMap3.put("message_num", String.valueOf(lValueOf4));
        LIZLLL("livesdk_live_message_collection_imp", linkedHashMap3);
    }
}
