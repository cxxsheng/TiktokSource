package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.SelectionType;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionRole;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307100Bu5 {
    public static final C307110Bu6 LIZ = new C307110Bu6();

    public static void LJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIFFJFJJ(linkedHashMap);
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", linkedHashMap, IRoom.class);
    }

    public static void LJFF() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        C307110Bu6 c307110Bu6 = LIZ;
        c307110Bu6.getClass();
        linkedHashMap.put("duration", String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c307110Bu6.LIZ)));
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", linkedHashMap, IRoom.class);
    }

    public static void LIZJ() {
        String theme;
        long maxScore;
        String str;
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk1;
        IThemedCompetitionInfo value;
        IThemedCompetitionSetting setting;
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk12;
        IThemedCompetitionInfo value2;
        IThemedCompetitionSetting setting2;
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk13;
        IThemedCompetitionInfo value3;
        IThemedCompetitionSetting setting3;
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk14;
        IThemedCompetitionInfo value4;
        IThemedCompetitionSetting setting4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long lValueOf = null;
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        linkedHashMap.put("source", LIZ.LIZJ);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        C307130Bu8.e.getClass();
        C307130Bu8 c307130Bu8LIZ = C307120Bu7.LIZ();
        if (c307130Bu8LIZ == null || (interfaceC1162704ZyZk14 = c307130Bu8LIZ.Zk1()) == null || (value4 = interfaceC1162704ZyZk14.getValue()) == null || (setting4 = value4.getSetting()) == null || (theme = setting4.getTheme()) == null) {
            theme = "";
        }
        linkedHashMap.put("theme", theme);
        C307130Bu8 c307130Bu8LIZ2 = C307120Bu7.LIZ();
        if (c307130Bu8LIZ2 != null && (interfaceC1162704ZyZk13 = c307130Bu8LIZ2.Zk1()) != null && (value3 = interfaceC1162704ZyZk13.getValue()) != null && (setting3 = value3.getSetting()) != null) {
            lValueOf = Long.valueOf(setting3.getWinCount());
        }
        linkedHashMap.put("win_num", String.valueOf(lValueOf));
        if (C307120Bu7.LIZJ() == SelectionType.SCORING.getValue()) {
            C307130Bu8 c307130Bu8LIZ3 = C307120Bu7.LIZ();
            if (c307130Bu8LIZ3 != null && (interfaceC1162704ZyZk12 = c307130Bu8LIZ3.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null && (setting2 = value2.getSetting()) != null) {
                maxScore = setting2.getMaxScore();
            } else {
                maxScore = 100;
            }
            linkedHashMap.put("full_mark", String.valueOf(maxScore));
            C307130Bu8 c307130Bu8LIZ4 = C307120Bu7.LIZ();
            if (c307130Bu8LIZ4 != null && (interfaceC1162704ZyZk1 = c307130Bu8LIZ4.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (setting = value.getSetting()) != null && setting.getCanEditScore()) {
                str = "on";
            } else {
                str = "off";
            }
            linkedHashMap.put("change_mark_status", str);
        }
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_open_success", linkedHashMap, IRoom.class);
    }

    public static void LIZLLL() {
        String theme;
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk1;
        IThemedCompetitionInfo value;
        IThemedCompetitionSetting setting;
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk12;
        IThemedCompetitionInfo value2;
        IThemedCompetitionSetting setting2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long lValueOf = null;
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        C307110Bu6 c307110Bu6 = LIZ;
        c307110Bu6.getClass();
        linkedHashMap.put("duration", String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - c307110Bu6.LIZ)));
        C307130Bu8.e.getClass();
        C307130Bu8 c307130Bu8LIZ = C307120Bu7.LIZ();
        if (c307130Bu8LIZ == null || (interfaceC1162704ZyZk12 = c307130Bu8LIZ.Zk1()) == null || (value2 = interfaceC1162704ZyZk12.getValue()) == null || (setting2 = value2.getSetting()) == null || (theme = setting2.getTheme()) == null) {
            theme = "";
        }
        linkedHashMap.put("theme", theme);
        C307130Bu8 c307130Bu8LIZ2 = C307120Bu7.LIZ();
        if (c307130Bu8LIZ2 != null && (interfaceC1162704ZyZk1 = c307130Bu8LIZ2.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (setting = value.getSetting()) != null) {
            lValueOf = Long.valueOf(setting.getWinCount());
        }
        linkedHashMap.put("win_num", String.valueOf(lValueOf));
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_over", linkedHashMap, IRoom.class);
    }

    public static void LIZIZ(int i, boolean z) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        if (z) {
            str = "anchor";
        } else {
            str = "admin";
        }
        linkedHashMap.put("user_type", str);
        if (i == ThemedCompetitionRole.PERFORMER.getValue()) {
            str2 = "cancel";
        } else if (i == ThemedCompetitionRole.CONTESTANT.getValue()) {
            str2 = "perform";
        } else {
            str2 = "";
        }
        linkedHashMap.put("btn_type", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_perform_setting_show", linkedHashMap, IRoom.class);
    }

    public static void LIZ(Long l, String toUserId, boolean z, boolean z2) {
        String str;
        String str2;
        int size;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        List<T> onlineUserList;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        if (z) {
            str = "anchor";
        } else {
            str = "admin";
        }
        linkedHashMap.put("user_type", str);
        if (z2) {
            str2 = "perform";
        } else {
            str2 = "cancel";
        }
        linkedHashMap.put("action_type", str2);
        toUserId.toString();
        linkedHashMap.put("perform_user_id", toUserId);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != 0) {
            size = onlineUserList.size();
            if (size > 0) {
                size--;
            }
        } else {
            size = 0;
        }
        linkedHashMap.put("seat_num", String.valueOf(size));
        if (l != null) {
            linkedHashMap.put("perform_duration", String.valueOf(l.longValue()));
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_perform_setting_click", linkedHashMap, IRoom.class);
    }
}
