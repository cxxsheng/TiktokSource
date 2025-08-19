package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.announce.SimpleAnnouncementInfo;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.rts.foundation.RTSStringKt;
import com.bytedance.salamander.endlive.LogClass;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0ae9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947180ae9 {
    public InterfaceC947210aeC LIZ;
    public InterfaceC947430aeY LIZIZ;
    public InterfaceC947270aeI LIZJ;
    public InterfaceC947260aeH LIZLLL;
    public LiveEndInfo LJ;

    public final InterfaceC947210aeC LIZJ() {
        InterfaceC947210aeC interfaceC947210aeC = this.LIZ;
        if (interfaceC947210aeC != null) {
            return interfaceC947210aeC;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveBaseInfo");
        return null;
    }

    public final InterfaceC947270aeI LIZLLL() {
        InterfaceC947270aeI interfaceC947270aeI = this.LIZJ;
        if (interfaceC947270aeI != null) {
            return interfaceC947270aeI;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveBaseService");
        return null;
    }

    public final String LIZIZ() {
        EndingPageAnchorInfo anchorInfo;
        Room room;
        User owner;
        String idStr;
        EndingPageAnchorInfo anchorInfo2;
        Room room2;
        OfficialChannelInfo officialChannelInfo;
        User user;
        String idString;
        if (LIZJ().getRoomInfo().LIZ()) {
            LiveEndInfo liveEndInfo = this.LJ;
            if (liveEndInfo == null || (anchorInfo2 = liveEndInfo.getAnchorInfo()) == null || (room2 = anchorInfo2.getRoom()) == null || (officialChannelInfo = room2.officialChannelInfo) == null || (user = officialChannelInfo.channelUser) == null || (idString = user.getIdString()) == null) {
                return "";
            }
            return idString;
        }
        LiveEndInfo liveEndInfo2 = this.LJ;
        if (liveEndInfo2 == null || (anchorInfo = liveEndInfo2.getAnchorInfo()) == null || (room = anchorInfo.getRoom()) == null || (owner = room.getOwner()) == null || (idStr = owner.getIdStr()) == null) {
            return "";
        }
        return idStr;
    }

    public final void LJ(double d) {
        String idStr;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LiveEndInfo liveEndInfo = this.LJ;
        if (liveEndInfo == null || (anchorInfo = liveEndInfo.getAnchorInfo()) == null || (room = anchorInfo.getRoom()) == null || (idStr = room.getIdStr()) == null) {
            idStr = "";
        }
        linkedHashMap.put("room_id", idStr);
        linkedHashMap.put("anchor_id", LIZIZ());
        linkedHashMap.put("duration", RTSStringKt.String(Double.valueOf(System.currentTimeMillis() - d)));
        LIZLLL().LJ("livesdk_finish_page_duration", linkedHashMap, C948920agx.LJIIJJI(LogClass.Room, LogClass.PageSource), null);
    }

    public final void LJII(String eventName) {
        String idStr;
        String idStr2;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InterfaceC947330aeO userInfo = LIZJ().getUserInfo();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LiveEndInfo liveEndInfo = this.LJ;
        String str = "";
        if (liveEndInfo == null || (anchorInfo = liveEndInfo.getAnchorInfo()) == null || (room = anchorInfo.getRoom()) == null || (idStr = room.getIdStr()) == null) {
            idStr = "";
        }
        linkedHashMap.put("room_id", idStr);
        linkedHashMap.put("anchor_id", LIZIZ());
        linkedHashMap.put("enter_from", "end_live");
        User user = userInfo.getUser();
        if (user != null && (idStr2 = user.getIdStr()) != null) {
            str = idStr2;
        }
        linkedHashMap.put("user_id", str);
        LIZLLL().LJ(eventName, linkedHashMap, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0aeG] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0aeF] */
    public final void LJFF(String eventName) {
        final String idStr;
        List<Integer> list;
        String str;
        long j;
        String ownerUserIdString;
        Object obj;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        SimpleAnnouncementInfo simpleAnnouncementInfo;
        EndingPageAnchorInfo anchorInfo2;
        Room room2;
        EndingPageAnchorInfo anchorInfo3;
        Room room3;
        SimpleAnnouncementInfo simpleAnnouncementInfo2;
        EndingPageAnchorInfo anchorInfo4;
        Room room4;
        SimpleAnnouncementInfo simpleAnnouncementInfo3;
        EndingPageAnchorInfo anchorInfo5;
        Room room5;
        User owner;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InterfaceC947210aeC interfaceC947210aeCLIZJ = LIZJ();
        InterfaceC947170ae8 appInfo = interfaceC947210aeCLIZJ.getAppInfo();
        InterfaceC947330aeO userInfo = interfaceC947210aeCLIZJ.getUserInfo();
        LiveEndInfo liveEndInfo = this.LJ;
        String idStr2 = null;
        if (liveEndInfo != null && (anchorInfo5 = liveEndInfo.getAnchorInfo()) != null && (room5 = anchorInfo5.getRoom()) != null && (owner = room5.getOwner()) != null) {
            idStr = owner.getIdStr();
        } else {
            idStr = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_method", "live_end");
        LiveEndInfo liveEndInfo2 = this.LJ;
        if (liveEndInfo2 != null && (anchorInfo4 = liveEndInfo2.getAnchorInfo()) != null && (room4 = anchorInfo4.getRoom()) != null && (simpleAnnouncementInfo3 = room4.announcementInfo) != null) {
            list = simpleAnnouncementInfo3.scheduleWeekdays;
        } else {
            list = null;
        }
        if (C948920agx.LJ(C947310aeM.LIZIZ(list)) > 0) {
            str = "multiple";
        } else {
            str = "single";
        }
        linkedHashMap.put("announce_type", str);
        LiveEndInfo liveEndInfo3 = this.LJ;
        if (liveEndInfo3 != null && (anchorInfo3 = liveEndInfo3.getAnchorInfo()) != null && (room3 = anchorInfo3.getRoom()) != null && (simpleAnnouncementInfo2 = room3.announcementInfo) != null) {
            j = simpleAnnouncementInfo2.appointmentId;
        } else {
            j = 0;
        }
        linkedHashMap.put("appointment_id", RTSStringKt.String(Long.valueOf(j)));
        linkedHashMap.put("push_open_type", appInfo.getLivePushOpenType());
        LiveEndInfo liveEndInfo4 = this.LJ;
        if (liveEndInfo4 != null && (anchorInfo2 = liveEndInfo4.getAnchorInfo()) != null && (room2 = anchorInfo2.getRoom()) != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        User user = userInfo.getUser();
        if (user != null) {
            idStr2 = user.getIdStr();
        }
        boolean zAreEqual = Intrinsics.areEqual(ownerUserIdString, idStr2);
        String str2 = ProfileManager.VERSION;
        if (!zAreEqual) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_anchor", obj);
        LiveEndInfo liveEndInfo5 = this.LJ;
        if (liveEndInfo5 == null || (anchorInfo = liveEndInfo5.getAnchorInfo()) == null || (room = anchorInfo.getRoom()) == null || (simpleAnnouncementInfo = room.announcementInfo) == null || !simpleAnnouncementInfo.subscribed) {
            str2 = "0";
        }
        linkedHashMap.put("is_able_click", str2);
        InterfaceC947270aeI interfaceC947270aeILIZLLL = LIZLLL();
        if (idStr == null) {
            idStr = "0";
        }
        final ?? r0 = new Object(idStr) { // from class: X.0aeG
            {
                Intrinsics.checkNotNullParameter(idStr, "event_author_id");
            }
        };
        linkedHashMap.put("__need_pass_other_fields__", interfaceC947270aeILIZLLL.LJIIIZ(new Object(r0) { // from class: X.0aeF
            {
                Intrinsics.checkNotNullParameter(r0, "int64_features");
            }
        }));
        LIZLLL().LJ(eventName, linkedHashMap, C948920agx.LJIIJJI(LogClass.Room, LogClass.PageSource), null);
    }

    public final void LIZ(Map<String, String> params, boolean z) {
        C947320aeN appointment;
        String str;
        long jLIZ;
        EndingPageAnchorInfo anchorInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC947230aeE pageSource = LIZJ().getPageSource();
        LiveEndInfo liveEndInfo = this.LJ;
        List<Integer> listLIZJ = null;
        if (liveEndInfo != null && (anchorInfo = liveEndInfo.getAnchorInfo()) != null) {
            appointment = anchorInfo.getAppointment();
        } else {
            appointment = null;
        }
        params.put("enter_from_merge", pageSource.getEnterFromMerge());
        params.put("enter_method", "live_end");
        params.put("anchor_id", LIZIZ());
        if (appointment != null) {
            listLIZJ = appointment.LIZJ();
        }
        if (C948920agx.LJ(C947310aeM.LIZIZ(listLIZJ)) > 0) {
            str = "multiple";
        } else {
            str = "single";
        }
        params.put("announce_type", str);
        if (appointment != null) {
            jLIZ = appointment.LIZ();
        } else {
            jLIZ = 0;
        }
        params.put("appointment_id", RTSStringKt.String(Long.valueOf(jLIZ)));
        String str2 = "0";
        params.put("is_anchor", "0");
        if (!z) {
            str2 = ProfileManager.VERSION;
        }
        params.put("is_able_click", str2);
    }

    public final void LJI(Room room, int i) {
        String idStr;
        String str;
        boolean zRoomInInsertList;
        String idStr2;
        EndingPageAnchorInfo anchorInfo;
        Room room2;
        User owner;
        String idStr3;
        EndingPageAnchorInfo anchorInfo2;
        Room room3;
        Intrinsics.checkNotNullParameter(room, "room");
        InterfaceC947230aeE pageSource = LIZJ().getPageSource();
        InterfaceC947430aeY interfaceC947430aeY = this.LIZIZ;
        if (interfaceC947430aeY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endLiveInfo");
            interfaceC947430aeY = null;
        }
        Boolean bool = (Boolean) interfaceC947430aeY.getSettings().get("live_end_recommend_log_live_show_new");
        if (bool != null) {
            bool.booleanValue();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_belong", "live_view");
        linkedHashMap.put("action_type", "click");
        linkedHashMap.put("event_page", "live_end");
        linkedHashMap.put("enter_from", "live_detail");
        User owner2 = room.getOwner();
        String str2 = "";
        if (owner2 == null || (idStr = owner2.getIdStr()) == null) {
            idStr = "";
        }
        linkedHashMap.put("anchor_id", idStr);
        String idStr4 = room.getIdStr();
        if (idStr4 == null) {
            idStr4 = "";
        }
        linkedHashMap.put("room_id", idStr4);
        linkedHashMap.put("request_id", room.getRequestId());
        linkedHashMap.put("log_pb", room.getLog_pb());
        if (room.liveTypeAudio) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        linkedHashMap.put("live_type", str);
        linkedHashMap.put("enter_from_merge", "live_end");
        linkedHashMap.put("enter_method", "live_cover");
        int i2 = i + 1;
        linkedHashMap.put("order", RTSStringKt.String(Integer.valueOf(i2)));
        linkedHashMap.put("is_with_cover", ProfileManager.VERSION);
        linkedHashMap.put("is_with_title", ProfileManager.VERSION);
        HashMap mapLIZIZ = C0C7G.LIZIZ(room);
        Intrinsics.checkNotNull(mapLIZIZ, "null cannot be cast to non-null type kotlin.Any");
        Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mapLIZIZ);
        Iterator it = C950360ajH.LIZLLL(mapAsMutableMap).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(next, mapAsMutableMap.get(next));
        }
        if (LIZJ().getPageSource().getDistributeSource() != null) {
            String distributeSource = LIZJ().getPageSource().getDistributeSource();
            Intrinsics.checkNotNull(distributeSource);
            linkedHashMap.put("distribute_source", distributeSource);
        }
        if (Intrinsics.areEqual(pageSource.getEnterFromMerge(), "live_merge")) {
            linkedHashMap.put("first_request_page", "live_merge");
        } else if (Intrinsics.areEqual(pageSource.getEnterFromMerge(), "homepage_hot") && Intrinsics.areEqual(pageSource.getEnterMethod(), "video_head")) {
            linkedHashMap.put("first_request_page", "feed_video_head");
        } else if (Intrinsics.areEqual(pageSource.getEnterFromMerge(), "homepage_hot") && Intrinsics.areEqual(pageSource.getEnterMethod(), "live_cell")) {
            linkedHashMap.put("first_request_page", "feed_live_cell");
        }
        LiveEndInfo liveEndInfo = this.LJ;
        long id = room.getId();
        if (liveEndInfo != null) {
            zRoomInInsertList = liveEndInfo.roomInInsertList(id);
        } else {
            zRoomInInsertList = false;
        }
        String str3 = "0";
        if (zRoomInInsertList) {
            linkedHashMap.put("is_inserted", ProfileManager.VERSION);
            LiveEndInfo liveEndInfo2 = this.LJ;
            if (liveEndInfo2 == null || (anchorInfo2 = liveEndInfo2.getAnchorInfo()) == null || (room3 = anchorInfo2.getRoom()) == null || (idStr2 = room3.getIdStr()) == null) {
                idStr2 = "";
            }
            linkedHashMap.put("lifve_end_anchor_id", idStr2);
            LiveEndInfo liveEndInfo3 = this.LJ;
            if (liveEndInfo3 != null && (anchorInfo = liveEndInfo3.getAnchorInfo()) != null && (room2 = anchorInfo.getRoom()) != null && (owner = room2.getOwner()) != null && (idStr3 = owner.getIdStr()) != null) {
                str3 = idStr3;
            }
            linkedHashMap.put("live_end_room_id", str3);
        } else {
            linkedHashMap.put("is_inserted", "0");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1128.b178569.c044935.d4540568_i");
        sb.append(i2);
        linkedHashMap.put("btm_id", StringBuilderCache.release(sb));
        if (room.getLinkMicInfo() != null) {
            RoomLinkInfo linkMicInfo = room.getLinkMicInfo();
            Intrinsics.checkNotNull(linkMicInfo);
            LinkMicBattleSetting linkMicBattleSetting = linkMicInfo.battleSetting;
            if (linkMicBattleSetting != null) {
                Intrinsics.checkNotNull(linkMicBattleSetting);
                if (linkMicBattleSetting.duration != 0) {
                    linkedHashMap.put("channel_id", RTSStringKt.String(Long.valueOf(linkMicBattleSetting.channelId)));
                    linkedHashMap.put("pk_id", RTSStringKt.String(Long.valueOf(linkMicBattleSetting.battleId)));
                    linkedHashMap.put("connection_type", "pk");
                    String str4 = linkMicBattleSetting.theme;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    linkedHashMap.put("theme", str2);
                    linkedHashMap.put("pk_time", RTSStringKt.String(Integer.valueOf(linkMicBattleSetting.duration)));
                } else {
                    linkedHashMap.put("channel_id", RTSStringKt.String(Long.valueOf(linkMicBattleSetting.channelId)));
                    linkedHashMap.put("connection_type", "anchor");
                }
            }
        }
        LIZLLL().LJIIJ("livesdk_live_show", linkedHashMap, C948920agx.LJIIJJI(LogClass.PageSource, LogClass.PadLoggerData, LogClass.LiveShare), null);
    }

    public C947180ae9(InterfaceC947210aeC liveBaseInfo, InterfaceC947430aeY endLiveInfo, InterfaceC947270aeI liveBaseService, InterfaceC947260aeH endLiveService) {
        Intrinsics.checkNotNullParameter(liveBaseInfo, "liveBaseInfo");
        Intrinsics.checkNotNullParameter(endLiveInfo, "endLiveInfo");
        Intrinsics.checkNotNullParameter(liveBaseService, "liveBaseService");
        Intrinsics.checkNotNullParameter(endLiveService, "endLiveService");
        this.LIZ = liveBaseInfo;
        this.LIZIZ = endLiveInfo;
        this.LIZJ = liveBaseService;
        this.LIZLLL = endLiveService;
    }
}
