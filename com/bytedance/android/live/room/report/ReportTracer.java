package com.bytedance.android.live.room.report;

import X.C076L;
import X.C2237351Cao;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C914880Zo3;
import X.C929660aBt;
import X.C929670aBu;
import X.InterfaceC1485280oe3;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ReportTracer {
    public static Map<String, String> LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CallFunction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CallFunction[] $VALUES;
        public static final CallFunction report;
        public static final CallFunction reportWithReportAnchorEvent;
        public static final CallFunction reportWithUserProfileEvent;
        public static final CallFunction screenShotReport;

        public static EnumEntries<CallFunction> getEntries() {
            return $ENTRIES;
        }

        public static CallFunction[] values() {
            return (CallFunction[]) $VALUES.clone();
        }

        static {
            CallFunction callFunction = new CallFunction("reportWithUserProfileEvent", 0);
            reportWithUserProfileEvent = callFunction;
            CallFunction callFunction2 = new CallFunction("report", 1);
            report = callFunction2;
            CallFunction callFunction3 = new CallFunction("reportWithReportAnchorEvent", 2);
            reportWithReportAnchorEvent = callFunction3;
            CallFunction callFunction4 = new CallFunction("screenShotReport", 3);
            screenShotReport = callFunction4;
            CallFunction[] callFunctionArr = {callFunction, callFunction2, callFunction3, callFunction4};
            $VALUES = callFunctionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(callFunctionArr);
        }

        public static CallFunction valueOf(String str) {
            return (CallFunction) Enum.valueOf(CallFunction.class, str);
        }

        public CallFunction(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventName[] $VALUES;
        public static final EventName call_end;
        public static final EventName call_function;
        public static final EventName call_start;
        public static final EventName direct_report_anchor;
        public static final EventName failed_reason;
        public static final EventName generate_report_anchor_dialog;
        public static final EventName generate_report_anchor_url_builder;
        public static final EventName generate_report_comment_url;
        public static final EventName generate_report_params;
        public static final EventName generate_screen_shot_report_url;
        public static final EventName get_report_object;
        public static final EventName on_report_configuration_changed;
        public static final EventName open_report_comment_page;
        public static final EventName open_report_hotsoon_page;
        public static final EventName open_report_user_page;
        public static final EventName open_screen_shot_report_page;
        public static final EventName params_check;
        public static final EventName report_DHXT_link;
        public static final EventName report_DHXT_pk;
        public static final EventName report_anchor_dialog_show;
        public static final EventName report_anchor_for_anchor;
        public static final EventName report_anchor_for_audience;
        public static final EventName report_anchor_report_scene;
        public static final EventName report_anchor_report_type;
        public static final EventName report_anchor_request_page;
        public static final EventName report_anchor_url;
        public static final EventName report_full_link;
        public static final EventName report_object;
        public static final EventName report_pk_liveroomid;
        public static final EventName result;
        public static final EventName set_room_mute;
        public static final EventName switch_to_portrait;

        public static EnumEntries<EventName> getEntries() {
            return $ENTRIES;
        }

        public static EventName[] values() {
            return (EventName[]) $VALUES.clone();
        }

        static {
            EventName eventName = new EventName("call_start", 0);
            call_start = eventName;
            EventName eventName2 = new EventName("call_end", 1);
            call_end = eventName2;
            EventName eventName3 = new EventName("call_function", 2);
            call_function = eventName3;
            EventName eventName4 = new EventName("params_check", 3);
            params_check = eventName4;
            EventName eventName5 = new EventName("result", 4);
            result = eventName5;
            EventName eventName6 = new EventName("failed_reason", 5);
            failed_reason = eventName6;
            EventName eventName7 = new EventName("generate_report_params", 6);
            generate_report_params = eventName7;
            EventName eventName8 = new EventName("report_full_link", 7);
            report_full_link = eventName8;
            EventName eventName9 = new EventName("direct_report_anchor", 8);
            direct_report_anchor = eventName9;
            EventName eventName10 = new EventName("get_report_object", 9);
            get_report_object = eventName10;
            EventName eventName11 = new EventName("report_object", 10);
            report_object = eventName11;
            EventName eventName12 = new EventName("report_DHXT_link", 11);
            report_DHXT_link = eventName12;
            EventName eventName13 = new EventName("report_DHXT_pk", 12);
            report_DHXT_pk = eventName13;
            EventName eventName14 = new EventName("report_pk_liveroomid", 13);
            report_pk_liveroomid = eventName14;
            EventName eventName15 = new EventName("report_anchor_report_type", 14);
            report_anchor_report_type = eventName15;
            EventName eventName16 = new EventName("report_anchor_request_page", 15);
            report_anchor_request_page = eventName16;
            EventName eventName17 = new EventName("report_anchor_report_scene", 16);
            report_anchor_report_scene = eventName17;
            EventName eventName18 = new EventName("report_anchor_for_anchor", 17);
            report_anchor_for_anchor = eventName18;
            EventName eventName19 = new EventName("report_anchor_for_audience", 18);
            report_anchor_for_audience = eventName19;
            EventName eventName20 = new EventName("generate_report_anchor_url_builder", 19);
            generate_report_anchor_url_builder = eventName20;
            EventName eventName21 = new EventName("generate_report_anchor_dialog", 20);
            generate_report_anchor_dialog = eventName21;
            EventName eventName22 = new EventName("report_anchor_dialog_show", 21);
            report_anchor_dialog_show = eventName22;
            EventName eventName23 = new EventName("report_anchor_url", 22);
            report_anchor_url = eventName23;
            EventName eventName24 = new EventName("switch_to_portrait", 23);
            switch_to_portrait = eventName24;
            EventName eventName25 = new EventName("on_report_configuration_changed", 24);
            on_report_configuration_changed = eventName25;
            EventName eventName26 = new EventName("generate_report_comment_url", 25);
            generate_report_comment_url = eventName26;
            EventName eventName27 = new EventName("open_report_comment_page", 26);
            open_report_comment_page = eventName27;
            EventName eventName28 = new EventName("open_report_hotsoon_page", 27);
            open_report_hotsoon_page = eventName28;
            EventName eventName29 = new EventName("set_room_mute", 28);
            set_room_mute = eventName29;
            EventName eventName30 = new EventName("open_report_user_page", 29);
            open_report_user_page = eventName30;
            EventName eventName31 = new EventName("generate_screen_shot_report_url", 30);
            generate_screen_shot_report_url = eventName31;
            EventName eventName32 = new EventName("open_screen_shot_report_page", 31);
            open_screen_shot_report_page = eventName32;
            EventName[] eventNameArr = {eventName, eventName2, eventName3, eventName4, eventName5, eventName6, eventName7, eventName8, eventName9, eventName10, eventName11, eventName12, eventName13, eventName14, eventName15, eventName16, eventName17, eventName18, eventName19, eventName20, eventName21, eventName22, eventName23, eventName24, eventName25, eventName26, eventName27, eventName28, eventName29, eventName30, eventName31, eventName32};
            $VALUES = eventNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventNameArr);
        }

        public static EventName valueOf(String str) {
            return (EventName) Enum.valueOf(EventName.class, str);
        }

        public EventName(String str, int i) {
        }
    }

    public static void LJI() {
        LIZLLL(EventName.result, ProfileManager.VERSION);
        LIZIZ(EventName.call_end);
        LJ();
    }

    public static void LJ() {
        String currentUserIdStr;
        String ownerUserIdString;
        String idStr;
        C2359291HGy.LIZLLL().sendLog("livesdk_experience_link_report", LIZ, new Object[0]);
        Map<String, String> map = LIZ;
        if (new SSettingKey<Boolean>() { // from class: X.07ef
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            Room currentRoomFromRoomContext = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoomFromRoomContext();
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ("livesdk_experience_link_report", "live_report");
            c929660aBtLIZ.LJ = "webcast_client_community";
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            String currentUserIdStr2 = null;
            if (interfaceC1485280oe3User != null) {
                currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
            if (currentRoomFromRoomContext != null) {
                ownerUserIdString = currentRoomFromRoomContext.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            c929660aBtLIZ.LJII = ownerUserIdString;
            if (currentRoomFromRoomContext != null) {
                idStr = currentRoomFromRoomContext.getIdStr();
            } else {
                idStr = null;
            }
            c929660aBtLIZ.LJI = idStr;
            InterfaceC1485280oe3 interfaceC1485280oe3User2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            if (interfaceC1485280oe3User2 != null) {
                currentUserIdStr2 = interfaceC1485280oe3User2.getCurrentUserIdStr();
            }
            c929660aBtLIZ.LIZJ = currentUserIdStr2;
            C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
            try {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject, "message", String.valueOf(map));
                C914880Zo3.LIZIZ(c2237351CaoLIZ, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.rep1.rep71", "ltra1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("livesdk_experience_link_report", "IllegalArgumentException error: " + e);
            }
        }
    }

    public static void LIZIZ(EventName eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LIZLLL(eventName, String.valueOf(System.currentTimeMillis()));
    }

    public static void LJFF(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZLLL(EventName.result, "0");
        LIZLLL(EventName.failed_reason, reason);
        LIZIZ(EventName.call_end);
        LJ();
    }

    public static void LIZJ(EventName eventName, CallFunction value) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZLLL(eventName, value.name());
    }

    public static void LIZLLL(EventName eventName, String value) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, String> map = LIZ;
        if (map != null) {
            map.put(eventName.name(), value);
        }
    }

    public static void LJII(ReportConstant$BusinessSource businessSource, IBaseUser iBaseUser, IRoom iRoom) {
        IBaseUser owner;
        String ownerUserIdString;
        Long lValueOf;
        String secUid;
        String idString;
        String secUid2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        String idString2;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        IUser currentUser2;
        Intrinsics.checkNotNullParameter(businessSource, "businessSource");
        Map<String, String> map = LIZ;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        String secUid3 = null;
        LIZ = null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        String businessType = businessSource.getBusinessType();
        Intrinsics.checkNotNullExpressionValue(businessType, "getBusinessType(...)");
        linkedHashMap.put("business_source", businessType);
        Map<String, String> map2 = LIZ;
        if (map2 != null) {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null && (currentUser2 = interfaceC1485280oe3User2.getCurrentUser()) != null) {
                idString2 = currentUser2.getIdString();
            } else {
                idString2 = null;
            }
            map2.put("current_user_id", String.valueOf(idString2));
        }
        Map<String, String> map3 = LIZ;
        if (map3 != null) {
            IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
                secUid2 = currentUser.getSecUid();
            } else {
                secUid2 = null;
            }
            map3.put("sec_current_user_id", String.valueOf(secUid2));
        }
        Map<String, String> map4 = LIZ;
        if (map4 != null) {
            if (iBaseUser != null) {
                idString = iBaseUser.getIdString();
            } else {
                idString = null;
            }
            map4.put("target_user_id", String.valueOf(idString));
        }
        Map<String, String> map5 = LIZ;
        if (map5 != null) {
            if (iBaseUser != null) {
                secUid = iBaseUser.getSecUid();
            } else {
                secUid = null;
            }
            map5.put("sec_target_user_id", String.valueOf(secUid));
        }
        Map<String, String> map6 = LIZ;
        if (map6 != null) {
            if (iRoom != null) {
                lValueOf = Long.valueOf(iRoom.getId());
            } else {
                lValueOf = null;
            }
            map6.put("room_id", String.valueOf(lValueOf));
        }
        Map<String, String> map7 = LIZ;
        if (map7 != null) {
            if (iRoom != null) {
                ownerUserIdString = iRoom.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            map7.put("anchor_id", String.valueOf(ownerUserIdString));
        }
        Map<String, String> map8 = LIZ;
        if (map8 != null) {
            if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                secUid3 = owner.getSecUid();
            }
            map8.put("sec_anchor_id", String.valueOf(secUid3));
        }
        Map<String, String> map9 = LIZ;
        if (map9 != null) {
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
            if (filter != null) {
                filter.filter(map9);
            }
            if (filter2 != null) {
                filter2.filter(map9);
            }
        }
        LIZIZ(EventName.call_start);
    }

    public static void LIZ(String str, String str2, String str3, C076L c076l) {
        Map<String, String> map = LIZ;
        if (map != null) {
            map.put("from_source", String.valueOf(str));
        }
        Map<String, String> map2 = LIZ;
        if (map2 != null) {
            map2.put("report_source", String.valueOf(str2));
        }
        Map<String, String> map3 = LIZ;
        if (map3 != null) {
            map3.put("report_type_for_log", String.valueOf(str3));
        }
        if (c076l != null) {
            Map<String, String> map4 = LIZ;
            if (map4 != null) {
                map4.put("comment_msgId", String.valueOf(c076l.LIZ()));
            }
            Map<String, String> map5 = LIZ;
            if (map5 != null) {
                map5.put("comment_type", String.valueOf(c076l.LJI()));
            }
            Map<String, String> map6 = LIZ;
            if (map6 != null) {
                String strLIZIZ = c076l.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                map6.put("reported_comment", strLIZIZ);
            }
        }
    }
}
