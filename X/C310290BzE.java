package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.utils.PaidQueueUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0BzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310290BzE {
    public static final /* synthetic */ int LJI = 0;
    public final DataCenter LIZ;
    public final InterfaceC1591810rPs LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final Map<Integer, Long> LJ;
    public final Map<Integer, Long> LJFF;

    public static void LJIJI() {
        MiddlewareLiveLogger.inst().sendLog("sing_room_play", null, IRoom.class, C274780Aj3.class);
    }

    public static boolean LIZIZ() {
        ILinkPlayerInfoBridge guestInfo;
        String strLIZJ = C307660Buz.LIZJ();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (guestInfo = iInteractService.getGuestInfo(strLIZJ, null)) != null && guestInfo.getChorusGuestStatus() > 0) {
            return true;
        }
        return false;
    }

    public static void LJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", "seat");
        linkedHashMap.put("user_type", "anchor");
        MiddlewareLiveLogger.inst().sendLog("anchor_invite_guide_show", linkedHashMap, IRoom.class);
    }

    public static void LIZLLL(String userType) {
        Intrinsics.checkNotNullParameter(userType, "userType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", "seat");
        linkedHashMap.put("user_type", userType);
        MiddlewareLiveLogger.inst().sendLog("anchor_invite_guide_icon_click", linkedHashMap, IRoom.class);
    }

    public static void LJIJJ(long j) {
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(j));
        MiddlewareLiveLogger.inst().sendLog("livesdk_sing_room_watch_duration", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJJIII(int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("connect_acu", String.valueOf(i));
        linkedHashMap.put("room_type", "radio");
        MiddlewareLiveLogger.inst().sendLog("anchor_audience_connection_onemin", linkedHashMap, IRoom.class);
    }

    public C310290BzE(InterfaceC1591810rPs interfaceC1591810rPs, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = interfaceC1591810rPs;
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
    }

    public final void LJFF(String clickType, boolean z) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        LJJIJ(clickType, "0", "", null, z, false);
    }

    public static void LJJIJIIJIL(String anchorId, boolean z) {
        String str;
        String currentFunctionType;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        HashMap map = new HashMap();
        if (z) {
            str = "click";
        } else {
            str = "show";
        }
        map.put("action_type", str);
        map.put("anchor_id", anchorId);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (currentFunctionType = iInteractService.getCurrentFunctionType()) != null) {
            map.put("function_type", currentFunctionType);
        }
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        if (functionType2 != null) {
            map.put("function_type2", functionType2);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_associated_apply_entry", map, IRoom.class, C274780Aj3.class);
    }

    public final Map<String, String> LIZ(Map<String, String> map, boolean z) {
        HashMap map2 = new HashMap();
        Intrinsics.checkNotNull(map);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            map2.put(entry.getKey(), entry.getValue());
        }
        map2.put("live_type", "voice_live");
        boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
        if (!z) {
            String str = "anchor";
            if (!DataCenterMiddlewareExKt.isMiddlewareAnchor(this.LIZ, false) && zIsAdmin) {
                str = "administrator";
            }
            map2.put("user_type", str);
        }
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        if (functionType2 != null) {
            map2.put("function_type2", functionType2);
        }
        return map2;
    }

    public final void LJI(long j, boolean z) {
        String str;
        HashMap map = new HashMap();
        if (j > 0) {
            map.put("duration", String.valueOf((SystemClock.elapsedRealtime() - j) / 1000));
        }
        if (((Boolean) this.LIZ.get("data_audio_chat_support_send_gift_to_linker", (String) Boolean.TRUE)).booleanValue()) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("gift_guest_switch_type", str);
        if (z) {
            TalkRoomLogUtils.LIZIZ(map);
        }
        TalkRoomLogUtils.LIZ(map, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ktv_over", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJIILL(int i, String requestPage) {
        int i2;
        String str;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            i2 = c312290C5wLJJIII.LIZIZ;
        } else {
            i2 = 0;
        }
        if (i != 9) {
            if (i != 10) {
                str = "chat_room";
            } else {
                str = "watch_room";
            }
        } else if (i2 == 61) {
            str = "chorus";
        } else {
            str = "sing_room";
        }
        map.put("before_function", str);
        if (i == 5 && i2 == 61) {
            map.put("interact_function", "chorus");
        } else {
            map.put("interact_function", "live_room");
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(TalkRoomLogUtils.LJFF)) {
            String str2 = TalkRoomLogUtils.LJFF;
            Intrinsics.checkNotNull(str2);
            map.put("request_page", str2);
        } else {
            if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(requestPage)) {
                requestPage = "link_icon";
            }
            map.put("request_page", requestPage);
        }
        MiddlewareLiveLogger.inst().sendLog("anchor_switch_room_type", map, IRoom.class, C274780Aj3.class);
        TalkRoomLogUtils.LJFF = null;
    }

    public static void LIZJ(int i, int i2, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        String str = TalkRoomLogUtils.LJ;
        if (str != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str) && i2 != 0) {
            Map<C802002xz, String> map = TalkRoomLogUtils.LJI;
            C802002xz c802002xz = new C802002xz(i, i2);
            String str2 = TalkRoomLogUtils.LJ;
            if (str2 == null) {
                str2 = "";
            }
            map.put(c802002xz, str2);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_open_success", logMap, IRoom.class, C274780Aj3.class);
    }

    public static void LJJIJIIJI(Map map, int i, int i2) {
        int i3;
        String strValueOf;
        C306950Btq c306950Btq = C306940Btp.LIZIZ;
        int i4 = c306950Btq.LJII;
        int i5 = c306950Btq.LJIIIIZZ;
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                i3 = 0;
                strValueOf = String.valueOf(i3);
                ((HashMap) map).put("pay_price", strValueOf);
            }
            i3 = i - i5;
        } else {
            i3 = i - i4;
        }
        if (i3 >= 0) {
            strValueOf = String.valueOf(i3);
        } else {
            strValueOf = "0";
        }
        ((HashMap) map).put("pay_price", strValueOf);
    }

    public final void LJJ(String str, String str2, String str3, String str4) {
        if (this.LIZLLL <= 0) {
            return;
        }
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJJZZI(map);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map);
        if (str != null) {
            map.put("function_type", str);
            map.put("function_type2", str);
        } else {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        }
        if (str2 != null) {
            map.put("layout_type", str2);
        }
        if (str3 != null) {
            map.put("enlarge_show_type", str3);
        }
        if (str4 != null) {
            map.put("play_layout", str4);
        }
        map.put("duration", String.valueOf((System.currentTimeMillis() - this.LIZLLL) / 1000));
        this.LIZLLL = 0L;
        MiddlewareLiveLogger.inst().sendLog("livesdk_voice_room_layout_watch_duration", map, IRoom.class, C274780Aj3.class);
    }

    public final void LJJIFFI(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJJZZI(map);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map);
        if (str != null) {
            map.put("function_type", str);
        } else {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        }
        if (str2 != null) {
            map.put("layout_type", str2);
        }
        if (str3 != null) {
            map.put("enlarge_show_type", str3);
        }
        if (str4 != null) {
            map.put("play_layout", str4);
        }
        this.LIZLLL = System.currentTimeMillis();
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_room_layout_show", map, IRoom.class, C274780Aj3.class);
    }

    public final void LJII(String str, String str2, String str3, String str4) {
        String str5;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl1;
        C0Q26 value;
        Long lK3;
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJJZZI(map);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map);
        if (str != null) {
            map.put("function_type", str);
        } else {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        }
        map.put("function_type2", TalkRoomLogUtils.LJIIIIZZ);
        if (str2 != null) {
            map.put("layout_type", str2);
        }
        if (str4 == null) {
            str4 = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("enlarge_show_type", str4);
        String str6 = TalkRoomLogUtils.LJIILJJIL;
        if (str6 != null) {
            map.put("enlarge_user_id", str6);
            TalkRoomLogUtils.LJIILJJIL = null;
        }
        if (str3 != null) {
            map.put("source", str3);
        } else {
            String str7 = TalkRoomLogUtils.LJ;
            if (str7 != null) {
                map.put("source", str7);
            }
        }
        this.LIZJ = System.currentTimeMillis();
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 28) {
            str5 = "avatar";
        } else {
            str5 = "classic";
        }
        map.put("play_layout", str5);
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ != null && (interfaceC1702406epEl1 = c0pn5LIZ.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null && (lK3 = value.k3()) != null) {
            map.put("avatar_id", String.valueOf(lK3.longValue()));
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_layout_type_open_success", map, IRoom.class, C274780Aj3.class);
    }

    public final void LJIILLIIL(HashMap<String, String> logMap, int i, int i2, ICircleInfo iCircleInfo) {
        String str;
        boolean z;
        String str2;
        ILinkerDetail linkerDetail;
        List<Long> featureList;
        ILinkerDetail linkerDetail2;
        List<Long> playModes;
        IMiddlewarePageFilter iMiddlewarePageFilter;
        String roomTag;
        String circleName;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(i), Integer.valueOf(i2), logMap);
        TalkRoomLogUtils.LJLIIIL(logMap, false);
        TalkRoomLogUtils.LJLZ(logMap);
        if (((Boolean) this.LIZ.get("data_enter_room_is_quick_invite", (String) Boolean.FALSE)).booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        logMap.put("is_quick_invite", str);
        if (iCircleInfo != null && (circleName = iCircleInfo.getCircleName()) != null) {
            logMap.put("circle_name", circleName);
        }
        TalkRoomLogUtils.LJZL(logMap, true);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && (roomTag = (iMiddlewarePageFilter = (IMiddlewarePageFilter) filter).getRoomTag()) != null && roomTag.length() > 0) {
            String roomTag2 = iMiddlewarePageFilter.getRoomTag();
            if (roomTag2 == null) {
                roomTag2 = "";
            }
            logMap.put("room_tag", roomTag2);
        }
        IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
        if (iRoomLIZLLL != null && (linkerDetail2 = iRoomLIZLLL.getLinkerDetail()) != null && (playModes = linkerDetail2.getPlayModes()) != null && playModes.contains(19L)) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "avatar";
        if (z) {
            IRoom iRoomLIZLLL2 = C309430Bxq.LIZLLL();
            if (iRoomLIZLLL2 != null && (linkerDetail = iRoomLIZLLL2.getLinkerDetail()) != null && (featureList = linkerDetail.getFeatureList()) != null && featureList.contains(1L)) {
                str2 = "avatar";
            } else {
                str2 = "classic";
            }
            logMap.put("play_layout", str2);
        }
        logMap.put("enlarge_open_from", String.valueOf(TalkRoomLogUtils.LJ()));
        logMap.put("play_mode", C297540Bef.LIZIZ());
        if (i2 != 28) {
            str3 = "classic";
        }
        logMap.put("play_layout", str3);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voice_room_show", logMap, IRoom.class, C274780Aj3.class, C1465640o8N.class);
    }

    public final void LJIIZILJ(HashMap<String, String> logMap, int i, int i2, ICircleInfo iCircleInfo) {
        String str;
        IMiddlewarePageFilter iMiddlewarePageFilter;
        String roomTag;
        String circleName;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(i), Integer.valueOf(i2), logMap);
        TalkRoomLogUtils.LJLIIIL(logMap, false);
        TalkRoomLogUtils.LJLZ(logMap);
        if (((Boolean) this.LIZ.get("data_enter_room_is_quick_invite", (String) Boolean.FALSE)).booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        logMap.put("is_quick_invite", str);
        if (iCircleInfo != null && (circleName = iCircleInfo.getCircleName()) != null) {
            logMap.put("circle_name", circleName);
        }
        TalkRoomLogUtils.LJZL(logMap, true);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && (roomTag = (iMiddlewarePageFilter = (IMiddlewarePageFilter) filter).getRoomTag()) != null && roomTag.length() > 0) {
            String roomTag2 = iMiddlewarePageFilter.getRoomTag();
            if (roomTag2 == null) {
                roomTag2 = "";
            }
            logMap.put("room_tag", roomTag2);
        }
        logMap.put("enlarge_open_from", String.valueOf(TalkRoomLogUtils.LJ()));
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voice_room_show_v4", logMap, IRoom.class, C274780Aj3.class, C1465640o8N.class);
    }

    public static void LJIILIIL(C310290BzE c310290BzE, Integer num, Map map, int i) {
        int iIntValue;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        HashMap map2 = new HashMap();
        TalkRoomLogUtils.LJJZZI(map2);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map2);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map2);
        String str = TalkRoomLogUtils.LJ;
        if (str != null) {
            map2.put("source", str);
        }
        Map<Integer, String> map3 = TalkRoomLogUtils.LJII;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        String str2 = TalkRoomLogUtils.LJ;
        if (str2 == null) {
            str2 = "";
        }
        map3.put(numValueOf, str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        map2.put("is_link_room", TalkRoomLogUtils.LJIILLIIL);
        C308540BwP.LIZIZ(map2, false);
        if (num != null) {
            map2.put("play_mode", C297540Bef.LJIIIZ(num.intValue()));
            c310290BzE.LJFF.put(num, Long.valueOf(System.currentTimeMillis()));
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_open_success", map2, IRoom.class, C274780Aj3.class);
            return;
        }
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ == null || (value = interfaceC1702406epLJIJ.getValue()) == null || (interfaceC1162204ZtBl1 = value.bl1()) == null || (value2 = interfaceC1162204ZtBl1.getValue()) == null) {
            return;
        }
        for (Integer num2 : value2) {
            Intrinsics.checkNotNullExpressionValue(num2, "next(...)");
            int iIntValue2 = num2.intValue();
            if (TalkRoomLogUtils.LJJZ(iIntValue2)) {
                map2.put("play_mode", C297540Bef.LJIIIZ(iIntValue2));
                c310290BzE.LJFF.put(Integer.valueOf(iIntValue2), Long.valueOf(System.currentTimeMillis()));
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_open_success", map2, IRoom.class, C274780Aj3.class);
            }
        }
    }

    public static void LJIL(C310290BzE c310290BzE, Integer num, Map map, boolean z, int i) {
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        TalkRoomLogUtils.LJJZZI(map2);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map2);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map2);
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIFFJFJJ(map2);
        C308540BwP.LIZIZ(map2, false);
        if (num != null) {
            map2.put("play_mode", C297540Bef.LJIIIZ(num.intValue()));
            c310290BzE.LJ.put(num, Long.valueOf(System.currentTimeMillis()));
            if (!z) {
                MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", map2, IRoom.class, C274780Aj3.class);
                return;
            }
            return;
        }
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ == null || (value = interfaceC1702406epLJIJ.getValue()) == null || (interfaceC1162204ZtBl1 = value.bl1()) == null || (value2 = interfaceC1162204ZtBl1.getValue()) == null) {
            return;
        }
        for (Integer num2 : value2) {
            Intrinsics.checkNotNullExpressionValue(num2, "next(...)");
            int iIntValue = num2.intValue();
            if (TalkRoomLogUtils.LJJZ(iIntValue)) {
                map2.put("play_mode", C297540Bef.LJIIIZ(iIntValue));
                c310290BzE.LJ.put(Integer.valueOf(iIntValue), Long.valueOf(System.currentTimeMillis()));
                if (!z) {
                    MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", map2, IRoom.class, C274780Aj3.class);
                }
            }
        }
    }

    public static void LJIJJLI(C310290BzE c310290BzE, Integer num, Map map, long j, int i) {
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        long j2 = 0;
        if ((i & 16) != 0) {
            j = 0;
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        TalkRoomLogUtils.LJJZZI(map2);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map2);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map2);
        C308540BwP.LIZIZ(map2, true);
        if (num != null) {
            map2.put("play_mode", C297540Bef.LJIIIZ(num.intValue()));
            if (j != 0) {
                map2.put("duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
            } else {
                Long l = (Long) ((LinkedHashMap) c310290BzE.LJ).get(num);
                if (l == null) {
                    return;
                } else {
                    map2.put("duration", String.valueOf((System.currentTimeMillis() - l.longValue()) / 1000));
                }
            }
            c310290BzE.LJ.put(num, null);
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", map2, IRoom.class, C274780Aj3.class);
            return;
        }
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ == null || (value = interfaceC1702406epLJIJ.getValue()) == null || (interfaceC1162204ZtBl1 = value.bl1()) == null || (value2 = interfaceC1162204ZtBl1.getValue()) == null) {
            return;
        }
        for (Integer num2 : value2) {
            Intrinsics.checkNotNullExpressionValue(num2, "next(...)");
            int iIntValue = num2.intValue();
            if (TalkRoomLogUtils.LJJZ(iIntValue)) {
                map2.put("play_mode", C297540Bef.LJIIIZ(iIntValue));
                if (j != j2) {
                    map2.put("duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
                } else {
                    Long l2 = (Long) ((LinkedHashMap) c310290BzE.LJ).get(Integer.valueOf(iIntValue));
                    if (l2 == null) {
                        return;
                    } else {
                        map2.put("duration", String.valueOf((System.currentTimeMillis() - l2.longValue()) / 1000));
                    }
                }
                c310290BzE.LJ.put(Integer.valueOf(iIntValue), null);
                MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", map2, IRoom.class, C274780Aj3.class);
                j2 = 0;
            }
        }
    }

    public final void LJIIIZ(Integer num, Integer num2, String str, String str2, String closeType, String str3) {
        int iIntValue;
        int iIntValue2;
        boolean z;
        String str4;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl1;
        C0Q26 value;
        Long lK3;
        int iIntValue3;
        int iIntValue4;
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        if (this.LIZJ <= 0) {
            return;
        }
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJJZZI(map);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map);
        if (str != null) {
            map.put("function_type", str);
            map.put("function_type2", str);
        } else {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        }
        if (str2 != null) {
            map.put("layout_type", str2);
        }
        if (str3 == null) {
            str3 = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("enlarge_show_type", str3);
        map.put("close_type", closeType);
        map.put("duration", String.valueOf((System.currentTimeMillis() - this.LIZJ) / 1000));
        this.LIZJ = 0L;
        Map<C802002xz, String> map2 = TalkRoomLogUtils.LJI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        String str5 = (String) linkedHashMap.get(new C802002xz(iIntValue, iIntValue2));
        if (str5 != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str5)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (num != null) {
                iIntValue3 = num.intValue();
            } else {
                iIntValue3 = 0;
            }
            if (num2 != null) {
                iIntValue4 = num2.intValue();
            } else {
                iIntValue4 = 0;
            }
            Object obj = linkedHashMap.get(new C802002xz(iIntValue3, iIntValue4));
            if (obj == null) {
                obj = "";
            }
            map.put("source", obj);
        } else {
            String str6 = TalkRoomLogUtils.LJ;
            if (str6 != null) {
                map.put("source", str6);
            }
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 28) {
            str4 = "avatar";
        } else {
            str4 = "classic";
        }
        map.put("play_layout", str4);
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ != null && (interfaceC1702406epEl1 = c0pn5LIZ.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null && (lK3 = value.k3()) != null) {
            map.put("avatar_id", String.valueOf(lK3.longValue()));
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_layout_type_over", map, IRoom.class, C274780Aj3.class);
    }

    public final void LJJIJ(String clickType, String str, String str2, List list, boolean z, boolean z2) {
        String str3;
        String str4;
        boolean z3;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        HashMap map = new HashMap();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene), null, map);
        map.put("function_type", "ktv");
        if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.LIZ, false)) {
            str3 = "anchor";
        } else {
            str3 = "guest";
        }
        map.put("user_type", str3);
        if (z) {
            str4 = "on";
        } else {
            str4 = "off";
        }
        map.put("button_type", str4);
        map.put("click_type", clickType);
        if (!DataCenterMiddlewareExKt.isMiddlewareAnchor(this.LIZ, false)) {
            Integer numValueOf = Integer.valueOf(currentScene);
            if (list != null && !list.isEmpty()) {
                z3 = false;
            } else {
                z3 = true;
            }
            TalkRoomLogUtils.LJLJJI(map, numValueOf, !z3);
            if (str2 == null) {
                str5 = "";
            } else {
                str5 = str2;
            }
            map.put("connect_type", str5);
            if (Intrinsics.areEqual(str, String.valueOf(101))) {
                str = "seat";
            } else if (Intrinsics.areEqual(str, String.valueOf(102))) {
                str = "bottom";
            } else if (Intrinsics.areEqual(str, String.valueOf(103))) {
                str = "popup";
            } else if (Intrinsics.areEqual(str, String.valueOf(104))) {
                str = "seat_popup";
            } else if (Intrinsics.areEqual(str, "113")) {
                str = "card";
            } else if (!Intrinsics.areEqual(str, "114") && C0C58.LJIIL().LJJIJIL != 114) {
                if (str == null) {
                    str = "";
                }
            } else {
                str = "live_song";
            }
            map.put("request_page", str);
            if (Intrinsics.areEqual(str2, "apply")) {
                if (z2) {
                    str6 = "0";
                } else {
                    str6 = ProfileManager.VERSION;
                }
                map.put("is_approve_needed", str6);
            }
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_connection_user_camera_open_click", map, C274780Aj3.class, IRoom.class);
    }

    public static void LJJIIJZLJL(String str, String str2, LinkApplyType linkApplyType, String str3, String str4, long j, String str5) {
        String str6;
        String str7;
        String ownerUserIdString;
        IRoom value;
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map);
        TalkRoomLogUtils.LJJZZI(map);
        map.put("function_type2", TalkRoomLogUtils.LJIIIIZZ);
        if (str3 == null) {
            str6 = "";
        } else {
            str6 = str3;
        }
        map.put("from_user_id", str6);
        if (str == null) {
            str7 = "";
        } else {
            str7 = str;
        }
        map.put("connect_type", str7);
        if (Intrinsics.areEqual(str, "invite")) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            if (Intrinsics.areEqual(str3, ownerUserIdString)) {
                map.put("from_user_type", "anchor");
            } else {
                map.put("from_user_type", "admin");
            }
        } else {
            map.put("from_user_type", "");
        }
        String str8 = "live_song";
        if (!TextUtils.isEmpty(str2)) {
            if (Intrinsics.areEqual(str2, String.valueOf(101))) {
                map.put("request_page", "seat");
            } else if (Intrinsics.areEqual(str2, String.valueOf(102))) {
                map.put("request_page", "bottom");
            } else if (Intrinsics.areEqual(str2, String.valueOf(103))) {
                map.put("request_page", "popup");
            } else if (Intrinsics.areEqual(str2, String.valueOf(104))) {
                map.put("request_page", "seat_popup");
            } else if (Intrinsics.areEqual(str2, "109")) {
                map.put("request_page", "emoji_panel");
            } else if (Intrinsics.areEqual(str2, "108")) {
                map.put("request_page", "pre_link_seat");
            } else if (Intrinsics.areEqual(str2, "110")) {
                map.put("request_page", "task");
            } else if (Intrinsics.areEqual(str2, "112")) {
                map.put("request_page", "apply_panel");
            } else if (Intrinsics.areEqual(str2, "113")) {
                map.put("request_page", "card");
            } else if (Intrinsics.areEqual(str2, "114")) {
                if (linkApplyType == LinkApplyType.KTV_MULTI_CHORUS) {
                    str8 = "live_chorus";
                }
                map.put("request_page", str8);
            } else if (Intrinsics.areEqual(str2, "115")) {
                map.put("request_page", "associated_apply");
            } else if (C0C58.LJIIL().LJJIJIL == 114) {
                if (linkApplyType == LinkApplyType.KTV_MULTI_CHORUS) {
                    str8 = "live_chorus";
                }
                map.put("request_page", str8);
            } else {
                Intrinsics.checkNotNull(str2);
                map.put("request_page", str2);
            }
        } else if (!TextUtils.isEmpty(str4)) {
            if (str4 == null) {
                str4 = "";
            }
            map.put("request_page", str4);
        } else if (C0C58.LJIIL().LJJIJIL == 114) {
            map.put("request_page", "live_song");
        } else {
            map.put("request_page", "");
        }
        if (C0C58.LJIIL().LJJIJL == LinkApplyType.MATCH.getValue()) {
            map.put("request_page", C0C58.LJIIL().LJJIJLIJ.getValue());
        }
        map.put("error_code", String.valueOf(j));
        map.put("error_msg", String.valueOf(str5));
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_failed", map, IRoom.class, C274780Aj3.class);
    }

    public final void LJIJ(HashMap<String, String> params, long j, int i, Integer num, String str, ICircleInfo iCircleInfo, boolean z, C306680BtP c306680BtP) {
        String str2;
        String str3;
        Integer numValueOf;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBb;
        String circleName;
        Intrinsics.checkNotNullParameter(params, "params");
        params.put("duration", String.valueOf(j));
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(i), num, params);
        if (C0Q6W.LJLJLLL() && !TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            params.put("function_type", str);
            params.put("function_type2", str);
        }
        if (!((Boolean) this.LIZ.get("data_enter_room_is_quick_invite", (String) Boolean.FALSE)).booleanValue()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        params.put("is_quick_invite", str2);
        TalkRoomLogUtils.LJLZ(params);
        if (z) {
            C306710BtS.LIZ(params);
        }
        if (iCircleInfo != null && (circleName = iCircleInfo.getCircleName()) != null) {
            params.put("circle_name", circleName);
        }
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenterV2 == null || linkUserInfoCenterV2.LJI() <= 0) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        params.put("is_set_seat_name", str3);
        if (linkUserInfoCenterV2 != null) {
            numValueOf = Integer.valueOf(linkUserInfoCenterV2.LJI());
        } else {
            numValueOf = null;
        }
        params.put("seat_num", String.valueOf(numValueOf));
        if (C307240BuJ.LIZ(false, false)) {
            params.put("is_pre_link", ProfileManager.VERSION);
        } else {
            params.put("is_pre_link", "0");
        }
        String str4 = "off";
        params.put("seat_fit_status", "off");
        if (c306680BtP != null && i == 5) {
            params.put("grouppk_duration", String.valueOf(c306680BtP.LIZ));
            params.put("grouppk_stage", c306680BtP.LIZIZ);
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa = C309360Bxj.LJIIJ().Ua();
        if ((interfaceC1162204ZtUa != null && interfaceC1162204ZtUa.getValue().booleanValue()) || ((interfaceC1162204ZtBb = C309360Bxj.LJIIJ().bb()) != null && interfaceC1162204ZtBb.getValue().booleanValue())) {
            str4 = "on";
        }
        params.put("earphone_status", str4);
        params.put("play_mode", C297540Bef.LIZIZ());
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        params.put("enlarge_open_from", String.valueOf(TalkRoomLogUtils.LJ()));
        TalkRoomLogUtils.LJZL(params, true);
        MiddlewareLiveLogger.inst().sendLog("livesdk_voice_room_watch_duration", params, IRoom.class, C274780Aj3.class, C1465640o8N.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI(long j, int i, Integer num, boolean z, long j2, boolean z2, ICircleInfo iCircleInfo, String str, String str2) {
        int i2;
        Object obj;
        int iIntValue;
        boolean z3;
        String str3;
        Map<String, String> map;
        int iIntValue2;
        String circleName;
        Object obj2;
        String strValueOf;
        Object obj3;
        HashMap map2 = new HashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(i), num, map2);
        if (i == 5 && num != null && num.intValue() == 22) {
            map2.put("function_type", "party");
        }
        String str4 = ProfileManager.VERSION;
        String str5 = "on";
        String str6 = "";
        if (i == 9) {
            if (C0C07.LLIIIILZ.LIZ().booleanValue()) {
                obj2 = "on";
            } else {
                obj2 = "off";
            }
            map2.put("is_camera_allow", obj2);
            if (j2 <= 0) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(j2);
            }
            map2.put("camera_duration", strValueOf);
            if (!z2) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map2.put("is_avatar_used", obj3);
        }
        if (j > 0) {
            map2.put("duration", String.valueOf((SystemClock.elapsedRealtime() - j) / 1000));
        }
        if (C0C58.LJIIL().LIZLLL > 0) {
            i2 = C0C58.LJIIL().LIZLLL - 1;
        } else {
            i2 = 0;
        }
        map2.put("connect_pcu", String.valueOf(i2));
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJJI(i2, jElapsedRealtime);
        C0C58.LJIIL().LIZLLL = 0;
        map2.put("over_type", "anchor");
        map2.put("send_gift_scene", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).changeMode2String(8));
        if (((Boolean) this.LIZ.get("data_audio_chat_support_send_gift_to_linker", (String) Boolean.TRUE)).booleanValue()) {
            obj = "on";
        } else {
            obj = "off";
        }
        map2.put("gift_guest_switch_type", obj);
        map2.put("play_shoot_switch_type", "off");
        if (z) {
            TalkRoomLogUtils.LIZIZ(map2);
        }
        TalkRoomLogUtils.LIZ(map2, false);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        boolean z4 = filter instanceof IMiddlewarePageFilter;
        if (z4 && ((IMiddlewarePageFilter) filter).getFromContinueLinkMic()) {
            map2.put("is_continue", "continue");
        }
        map2.put("shoot_way", this.LIZ.get("data_voice_chat_room_shoot_way", "null"));
        String str7 = (String) this.LIZ.get("data_voice_chat_room_close_page", "");
        if (!TextUtils.isEmpty(str7)) {
            map2.put("close_page", str7);
            this.LIZ.lambda$put$1("data_voice_chat_room_close_page", "");
        }
        String str8 = (String) this.LIZ.get("data_room_video_talk_log_over_for_over_path", "");
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str8)) {
            map2.put("over_path", str8);
            this.LIZ.lambda$put$1("data_room_video_talk_log_over_for_over_path", "");
        }
        if (iCircleInfo != null && (circleName = iCircleInfo.getCircleName()) != null) {
            map2.put("circle_name", circleName);
        }
        TalkRoomLogUtils.LLI(Integer.valueOf(C309430Bxq.LJ()), map2);
        map2.put("play_mode", C297540Bef.LIZIZ());
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.TALK_ROOOM_OPENED_PAID_LINKMIC;
        if (!pluginProperty.LIZ().booleanValue()) {
            str5 = "off";
        } else {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
        }
        map2.put("rechargeable_mode_status", str5);
        Map<C802002xz, String> map3 = TalkRoomLogUtils.LJI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map3;
        String str9 = (String) linkedHashMap.get(new C802002xz(i, iIntValue));
        if (str9 != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str9)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = 0;
            }
            Object obj4 = linkedHashMap.get(new C802002xz(i, iIntValue2));
            if (obj4 != 0) {
                str6 = obj4;
            }
            map2.put("source", str6);
        } else {
            String str10 = TalkRoomLogUtils.LJ;
            if (str10 != null) {
                map2.put("source", str10);
            }
        }
        if (z4 && filter.getMap().containsKey("enter_from") && TextUtils.equals(filter.getMap().get("enter_from"), "chat_match")) {
            map2.put("source", "chat_match");
        }
        if (!C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            str4 = "0";
        }
        map2.put("is_invite_only", str4);
        if (C0Q6W.LJLJLLL() && !TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            map2.put("function_type", str);
            map2.put("function_type2", str);
        }
        if (str2 != null) {
            map2.put("layout_type", str2);
        }
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter2 != null && (map = filter2.getMap()) != null) {
            str3 = map.get("enter_from");
        } else {
            str3 = null;
        }
        if (Intrinsics.areEqual(str3, "group_live")) {
            map2.put("source", "group_live");
        }
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        middlewareLiveLoggerInst.sendLog("anchor_audience_connection_over", map2, c274780Aj3, IRoom.class, C274780Aj3.class);
    }

    public static void LJIILJJIL(C310290BzE c310290BzE, String str, Integer num, Integer num2, Integer num3, Integer num4, String str2, String str3, Map map, int i) {
        int iIntValue;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        int iIntValue2;
        String str4 = str3;
        Integer num5 = num;
        String str5 = str;
        if ((i & 2) != 0) {
            str5 = null;
        }
        if ((i & 4) != 0) {
            num5 = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        if ((i & 16) != 0) {
            num3 = null;
        }
        if ((i & 32) != 0) {
            num4 = null;
        }
        if ((i & 64) != 0) {
            str2 = null;
        }
        if ((i & 128) != 0) {
            str4 = null;
        }
        if ((i & 256) != 0) {
            map = null;
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        TalkRoomLogUtils.LJJZZI(map2);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map2);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map2);
        if (str5 != null) {
            map2.put("layout_type", str5);
        }
        map2.put("guess_cnt", String.valueOf(num2));
        map2.put("income_cnt", String.valueOf(num3));
        map2.put("user_id", String.valueOf(str2));
        if (str4 != null) {
            map2.put("user_type", str4);
        }
        if (num4 != null) {
            int iIntValue3 = num4.intValue();
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            String strLLILII = TalkRoomLogUtils.LLILII(iIntValue3);
            if (strLLILII != null) {
                map2.put("result", strLLILII);
            }
        }
        Map<Integer, String> map3 = TalkRoomLogUtils.LJII;
        if (num5 != null) {
            iIntValue = num5.intValue();
        } else {
            iIntValue = 0;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map3;
        if (!TextUtils.isEmpty((CharSequence) linkedHashMap.get(Integer.valueOf(iIntValue)))) {
            if (num5 != null) {
                iIntValue2 = num5.intValue();
            } else {
                iIntValue2 = 0;
            }
            Object obj = linkedHashMap.get(Integer.valueOf(iIntValue2));
            if (obj == null) {
                obj = "";
            }
            map2.put("source", obj);
        }
        map2.put("is_link_room", TalkRoomLogUtils.LJIILLIIL);
        C308540BwP.LIZIZ(map2, true);
        if (num5 != null) {
            map2.put("play_mode", C297540Bef.LJIIIZ(num5.intValue()));
            Long l = (Long) ((LinkedHashMap) c310290BzE.LJFF).get(num5);
            if (l != null) {
                map2.put("duration", String.valueOf((System.currentTimeMillis() - l.longValue()) / 1000));
                c310290BzE.LJFF.put(num5, null);
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_over", map2, IRoom.class, C274780Aj3.class);
                return;
            }
            return;
        }
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ == null || (value = interfaceC1702406epLJIJ.getValue()) == null || (interfaceC1162204ZtBl1 = value.bl1()) == null || (value2 = interfaceC1162204ZtBl1.getValue()) == null) {
            return;
        }
        for (Integer num6 : value2) {
            Intrinsics.checkNotNullExpressionValue(num6, "next(...)");
            int iIntValue4 = num6.intValue();
            if (TalkRoomLogUtils.LJJZ(iIntValue4)) {
                map2.put("play_mode", C297540Bef.LJIIIZ(iIntValue4));
                Long l2 = (Long) ((LinkedHashMap) c310290BzE.LJFF).get(Integer.valueOf(iIntValue4));
                if (l2 == null) {
                    return;
                }
                map2.put("duration", String.valueOf((System.currentTimeMillis() - l2.longValue()) / 1000));
                c310290BzE.LJFF.put(Integer.valueOf(iIntValue4), null);
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_over", map2, IRoom.class, C274780Aj3.class);
            }
        }
    }

    public final void LJJIIJ(String str, boolean z, String str2, int i, List list, String str3, boolean z2, boolean z3, ICircleInfo iCircleInfo, Long l, Long l2, Long l3, String str4, String str5, LinkApplyType linkApplyType, IMessageBoardInfo iMessageBoardInfo, String str6, String str7) {
        Object obj;
        String str8;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        String ownerUserIdString;
        IRoom value;
        Object obj7;
        Object obj8;
        String strValueOf;
        Object obj9;
        Object obj10;
        Object obj11;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Map<String, String> value2;
        InterfaceC1162204Zt<Map<String, String>> enterRoomParams;
        Map<String, String> value3;
        String str9;
        long paidAmount;
        IRoom value4;
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        long paidAmount2;
        InterfaceC1162204Zt<IRoom> room;
        String str10;
        String relationship;
        Integer numValueOf;
        String circleName;
        IMiddlewarePageFilter iMiddlewarePageFilter;
        String previousPage;
        boolean z4;
        Object obj12;
        Object obj13;
        String str11 = str3;
        HashMap map = new HashMap();
        String str12 = "";
        if (!TextUtils.isEmpty(str)) {
            if (Intrinsics.areEqual(str, String.valueOf(101))) {
                map.put("request_page", "seat");
            } else if (Intrinsics.areEqual(str, String.valueOf(102))) {
                map.put("request_page", "bottom");
            } else if (Intrinsics.areEqual(str, String.valueOf(103))) {
                map.put("request_page", "popup");
            } else if (Intrinsics.areEqual(str, String.valueOf(104))) {
                map.put("request_page", "seat_popup");
            } else if (Intrinsics.areEqual(str, "109")) {
                map.put("request_page", "emoji_panel");
            } else if (Intrinsics.areEqual(str, "108")) {
                map.put("request_page", "pre_link_seat");
            } else if (Intrinsics.areEqual(str, "110")) {
                map.put("request_page", "task");
            } else if (Intrinsics.areEqual(str, "112")) {
                map.put("request_page", "apply_panel");
            } else if (Intrinsics.areEqual(str, "113")) {
                map.put("request_page", "card");
            } else if (Intrinsics.areEqual(str, "115")) {
                map.put("request_page", "associated_apply");
            } else if (Intrinsics.areEqual(str, "114")) {
                if (linkApplyType == LinkApplyType.KTV_MULTI_CHORUS) {
                    obj13 = "live_chorus";
                } else {
                    obj13 = "live_song";
                }
                map.put("request_page", obj13);
            } else if (C0C58.LJIIL().LJJIJIL == 114) {
                if (linkApplyType == LinkApplyType.KTV_MULTI_CHORUS) {
                    obj12 = "live_chorus";
                } else {
                    obj12 = "live_song";
                }
                map.put("request_page", obj12);
            } else {
                Intrinsics.checkNotNull(str);
                map.put("request_page", str);
            }
        } else if (str7 != null && !TextUtils.isEmpty(str7)) {
            map.put("request_page", str7);
        } else if (C0C58.LJIIL().LJJIJIL == 114) {
            if (linkApplyType == LinkApplyType.KTV_MULTI_CHORUS) {
                obj = "live_chorus";
            } else {
                obj = "live_song";
            }
            map.put("request_page", obj);
        } else {
            map.put("request_page", "");
        }
        if (C0C58.LJIIL().LJJIJIIJIL.booleanValue()) {
            map.put("source", "pre_apply");
        }
        if (C0C58.LJIIL().LJJIJL == LinkApplyType.MATCH.getValue()) {
            map.put("request_page", C0C58.LJIIL().LJJIJLIJ.getValue());
        }
        String str13 = C0C58.LJIIL().LJJIL;
        boolean zIsEmpty = TextUtils.isEmpty(str13);
        String str14 = ProfileManager.VERSION;
        if (!zIsEmpty) {
            map.put("is_task", ProfileManager.VERSION);
            map.put("activity_name", str13);
        }
        map.put("is_priority_sing", "0");
        if (str2 == null) {
            str8 = "";
        } else {
            str8 = str2;
        }
        map.put("connect_type", str8);
        if (Intrinsics.areEqual(str2, "apply")) {
            if (z) {
                map.put("is_approve_needed", "0");
            } else {
                map.put("is_approve_needed", ProfileManager.VERSION);
            }
        }
        if (Intrinsics.areEqual(str2, "gift_message_invite") && iMessageBoardInfo != null) {
            map.put("message_text", iMessageBoardInfo.getMsgBoardContent());
        }
        if (((Boolean) this.LIZ.get("data_audio_chat_support_send_gift_to_linker", (String) Boolean.TRUE)).booleanValue()) {
            obj2 = "on";
        } else {
            obj2 = "off";
        }
        map.put("gift_guest_switch_type", obj2);
        if (list != null && !list.isEmpty()) {
            if (str11 == null) {
                str11 = "";
            }
            map.put("from_request_type", str11);
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            TalkRoomLogUtils.LLFZ(list, map);
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (str4 != null) {
            map.put("function_type", str4);
        } else {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        }
        if (str5 != null) {
            map.put("layout_type", str5);
        }
        if (!Intrinsics.areEqual(map.get("request_page"), "live_song") && !Intrinsics.areEqual(map.get("request_page"), "live_chorus")) {
            Integer numValueOf2 = Integer.valueOf(currentScene);
            if (list != null && !list.isEmpty()) {
                z4 = false;
            } else {
                z4 = true;
            }
            TalkRoomLogUtils.LJLJJI(map, numValueOf2, !z4);
        } else {
            map.put("guest_connection_type", "live_song");
        }
        if (!z2) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map.put("is_candidate", obj3);
        if (!z3) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        map.put("is_fans_guide", obj4);
        if (!z3) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        map.put("is_full", obj5);
        map.put("link_cnt", String.valueOf(i));
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null && (filter instanceof IMiddlewarePageFilter) && (previousPage = (iMiddlewarePageFilter = (IMiddlewarePageFilter) filter).getPreviousPage()) != null && previousPage.length() != 0) {
            String previousPage2 = iMiddlewarePageFilter.getPreviousPage();
            if (previousPage2 == null) {
                previousPage2 = "";
            }
            map.put("previous_page", previousPage2);
        }
        TalkRoomLogUtils talkRoomLogUtils2 = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJLIIIL(map, true);
        if (!((Boolean) this.LIZ.get("data_link_mic_is_quick_invite", (String) Boolean.FALSE)).booleanValue()) {
            obj6 = "0";
        } else {
            obj6 = ProfileManager.VERSION;
        }
        map.put("is_quick_invite", obj6);
        map.put("previous_page", C302890BnI.LIZJ());
        TalkRoomLogUtils.LJJZZIII(map);
        TalkRoomLogUtils.LJLLILLLL(map);
        if (iCircleInfo != null && (circleName = iCircleInfo.getCircleName()) != null) {
            map.put("circle_name", circleName);
        }
        TalkRoomLogUtils.LLFII(map);
        TalkRoomLogUtils.LJLLL(str, map, false);
        if (C307240BuJ.LIZ(false, false)) {
            map.put("is_pre_link", ProfileManager.VERSION);
        }
        C308500BwL.LJIIJ(map);
        TalkRoomLogUtils.LJZL(map, false);
        map.put("ordering_mode", TalkRoomLogUtils.LJIJJLI());
        IWaitingListUser iWaitingListUser = C0C58.LJIIL().LJJJI;
        if (iWaitingListUser != null) {
            String fanTicket = iWaitingListUser.getFanTicket();
            if (fanTicket == null) {
                fanTicket = "0";
            }
            map.put("money", fanTicket);
            long rank = iWaitingListUser.getRank();
            if (rank == 1) {
                str10 = "top1";
            } else if (rank == 2) {
                str10 = "top2";
            } else if (rank == 3) {
                str10 = "top3";
            } else {
                str10 = "null";
            }
            map.put("top_r", str10);
            IBaseUser userFlex = iWaitingListUser.getUserFlex();
            if (userFlex != null) {
                relationship = userFlex.getRelationship();
            } else {
                relationship = null;
            }
            map.put("relationship", String.valueOf(relationship));
            IBaseUser userFlex2 = iWaitingListUser.getUserFlex();
            if (userFlex2 != null) {
                numValueOf = Integer.valueOf(userFlex2.getLevel());
            } else {
                numValueOf = null;
            }
            map.put("contribution_level", String.valueOf(numValueOf));
            map.put("connect_order", String.valueOf(iWaitingListUser.getOffset()));
        }
        if ((Intrinsics.areEqual(str2, "invite") || Intrinsics.areEqual(str2, "game_invite") || Intrinsics.areEqual(str2, "gift_message_invite")) && IsNotNullOrEmptyKt.isNotNullOrEmpty(str6) && map.get("from_user_id") == null) {
            map.put("from_user_id", String.valueOf(str6));
            InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
            if (room2 != null && (value = room2.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            if (Intrinsics.areEqual(str6, ownerUserIdString)) {
                map.put("from_user_type", "anchor");
            } else {
                map.put("from_user_type", "admin");
            }
        }
        if (l != null) {
            long jLongValue = l.longValue();
            if (!map.containsValue("invite_mutual")) {
                map.put("wait_time", String.valueOf(jLongValue));
            }
        }
        if (l2 != null) {
            map.put("watch_duration", String.valueOf(l2.longValue()));
        }
        String str15 = C0C58.LJIIL().LJJIIZI;
        if (str15 == null) {
            str15 = "";
        }
        map.put("apply_reason", str15);
        if (!C294920BaR.LIZ().LIZJ || !C306940Btp.LIZIZ.LIZIZ) {
            obj7 = "0";
        } else {
            obj7 = ProfileManager.VERSION;
        }
        map.put("is_rechargeble", obj7);
        map.put("play_mode", C297540Bef.LIZIZ());
        INormalPaidLinkmicDescContent iNormalPaidLinkmicDescContentLIZ = C0C07.LLILZLL.LIZ();
        map.put("rechargeable_label", C306940Btp.LJIIIIZZ(iNormalPaidLinkmicDescContentLIZ.getSavedTagInfos()));
        map.put("rechargeable_intro", iNormalPaidLinkmicDescContentLIZ.getSavedDesc());
        if (C294920BaR.LIZ().LIZJ) {
            C306950Btq c306950Btq = C306940Btp.LIZIZ;
            if (c306950Btq.LIZIZ) {
                map.put("recharge_mode", LiveAudienceAvatarConfig.DEFAULT);
            }
            int i2 = C294920BaR.LIZ().LIZ;
            map.put("recharge_price", String.valueOf(i2));
            map.put("time", String.valueOf(C294920BaR.LJFF()));
            InterfaceC1591810rPs interfaceC1591810rPs = this.LIZIZ;
            if (interfaceC1591810rPs != null && (room = interfaceC1591810rPs.getRoom()) != null) {
                value4 = room.getValue();
            } else {
                value4 = null;
            }
            if (C294890BaO.LJI(value4)) {
                IWaitingListUser iWaitingListUser2 = C0C58.LJIIL().LJJJI;
                if (iWaitingListUser2 != null) {
                    paidAmount2 = iWaitingListUser2.getPaidAmount();
                } else {
                    paidAmount2 = 0;
                }
                long j = paidAmount2 - i2;
                if (j < 0) {
                    j = c306950Btq.LJFF;
                }
                map.put("add_price", String.valueOf(j));
            }
            if (C294890BaO.LIZLLL()) {
                map.put("anonymous_switch", "on");
            } else {
                map.put("anonymous_switch", "off");
            }
            C297730Bey.h.getClass();
            C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
            if (c297730BeyLIZ != null && (interfaceC1162204ZtZk1 = c297730BeyLIZ.Zk1()) != null) {
                iIntValue = interfaceC1162204ZtZk1.getValue().intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue == 3) {
                            str12 = "strategy";
                        }
                    } else {
                        str12 = "activity";
                    }
                } else {
                    str12 = "vip";
                }
            } else {
                iIntValue = 0;
            }
            map.put("discount_type", str12);
            LJJIJIIJI(map, i2, iIntValue);
            if (c306950Btq.LJI) {
                map.put("is_vip_recharge_privilege", ProfileManager.VERSION);
            }
        }
        if (!PaidQueueUtilKt.LIZIZ()) {
            obj8 = "0";
        } else {
            obj8 = ProfileManager.VERSION;
        }
        map.put("is_priority_queue", obj8);
        if (!PaidQueueUtilKt.LIZIZ()) {
            strValueOf = "0";
        } else {
            IWaitingListUser iWaitingListUser3 = C0C58.LJIIL().LJJJI;
            if (iWaitingListUser3 != null) {
                paidAmount = iWaitingListUser3.getPaidAmount();
            } else {
                paidAmount = 0;
            }
            strValueOf = String.valueOf(paidAmount);
        }
        map.put("pay_amt", strValueOf);
        if (l3 != null) {
            long jLongValue2 = l3.longValue();
            if (jLongValue2 > 0) {
                map.put("tag_type", String.valueOf(jLongValue2));
            }
        }
        String str16 = C0C58.LJIIL().LJJIJIIJI;
        if (str16 != null && !StringsKt__StringsKt.isBlank(str16)) {
            map.put("connect_type", C0C58.LJIIL().LJJIJIIJI);
        }
        C309290Bxc.LIZIZ(map);
        if (!C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            obj9 = "0";
        } else {
            obj9 = ProfileManager.VERSION;
        }
        map.put("is_invite_only", obj9);
        TalkRoomLogUtils.LJLJJL(map);
        C306710BtS.LIZJ(map, true);
        InterfaceC1162204Zt<Map<String, String>> enterRoomParams2 = C309360Bxj.LJIIJ().getEnterRoomParams();
        if (enterRoomParams2 != null && (value2 = enterRoomParams2.getValue()) != null && value2.containsKey("enter_source") && (enterRoomParams = C309360Bxj.LJIIJ().getEnterRoomParams()) != null && (value3 = enterRoomParams.getValue()) != null && (str9 = value3.get("enter_source")) != null && StringsKt__StringsKt.contains$default((CharSequence) str9, (CharSequence) "chat_match", false, 2, (Object) null)) {
            map.put("connect_type", "chat_match");
        }
        C308500BwL.LJIIIIZZ(map);
        if (!C310600Bzj.LIZ) {
            obj10 = "0";
        } else {
            obj10 = ProfileManager.VERSION;
        }
        map.put("is_lead_singer", obj10);
        if (!C310600Bzj.LIZIZ) {
            obj11 = "0";
        } else {
            obj11 = ProfileManager.VERSION;
        }
        map.put("is_setting_lead", obj11);
        if (!LIZIZ()) {
            str14 = "0";
        }
        map.put("is_fixed_guest", str14);
        map.put("current_enlarge_user_type", TalkRoomLogUtils.LJIILIIL(Integer.valueOf(TalkRoomLogUtils.LIZJ.LIZ)));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
            TalkRoomLogUtils.LJLJL(linkUserInfoCenter.LIZLLL(C309430Bxq.LJJJJZI()), map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_success", map, IRoom.class, C274780Aj3.class, C1465640o8N.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x03b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(int r20, java.lang.String r21, int r22, boolean r23, java.lang.String r24, java.lang.String r25, long r26, java.lang.Long r28, java.lang.Long r29, long r30, java.util.List r32, boolean r33, long r34, com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo r36, java.lang.Long r37, java.lang.String r38, java.lang.String r39, com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType r40, com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo r41, X.C310200Bz5 r42, X.C310480BzX r43, java.lang.String r44, java.lang.String r45) {
        /*
            Method dump skipped, instructions count: 1716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C310290BzE.LJJIIZ(int, java.lang.String, int, boolean, java.lang.String, java.lang.String, long, java.lang.Long, java.lang.Long, long, java.util.List, boolean, long, com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo, java.lang.Long, java.lang.String, java.lang.String, com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType, com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo, X.0Bz5, X.0BzX, java.lang.String, java.lang.String):void");
    }
}
