package com.bytedance.android.live.liveinteract.plantform.utils;

import X.AbstractC308590BwU;
import X.C07NN;
import X.C07P4;
import X.C07P7;
import X.C0BS4;
import X.C0BZ6;
import X.C0C07;
import X.C0C2Q;
import X.C0C3E;
import X.C0C3O;
import X.C0C58;
import X.C0C5M;
import X.C0C7H;
import X.C0C8O;
import X.C0C8P;
import X.C0CCE;
import X.C0CHZ;
import X.C0PN5;
import X.C0Q26;
import X.C0Q6W;
import X.C0Q7B;
import X.C21234217wX;
import X.C271020Acz;
import X.C274780Aj3;
import X.C292570BSa;
import X.C294890BaO;
import X.C294920BaR;
import X.C297540Bef;
import X.C297730Bey;
import X.C300510BjS;
import X.C302880BnH;
import X.C302890BnI;
import X.C306570BtE;
import X.C306580BtF;
import X.C306630BtK;
import X.C306710BtS;
import X.C306940Btp;
import X.C306950Btq;
import X.C307240BuJ;
import X.C307660Buz;
import X.C308500BwL;
import X.C308510BwM;
import X.C308540BwP;
import X.C308610BwW;
import X.C308630BwY;
import X.C308650Bwa;
import X.C308710Bwg;
import X.C309300Bxd;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310200Bz5;
import X.C310320BzH;
import X.C310350BzK;
import X.C310360BzL;
import X.C310370BzM;
import X.C310430BzS;
import X.C310440BzT;
import X.C310450BzU;
import X.C310480BzX;
import X.C310510Bza;
import X.C310600Bzj;
import X.C310650Bzo;
import X.C310720Bzv;
import X.C311320C2d;
import X.C311510C2w;
import X.C312800C7v;
import X.C313420CAf;
import X.C313820CBt;
import X.C313830CBu;
import X.C315470CIc;
import X.C645310PCs;
import X.C802002xz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC294910BaQ;
import X.InterfaceC308310Bw2;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfoKt;
import com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfoKt;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.utils.PaidQueueUtilKt;
import com.bytedance.android.live.liveinteract.videotalk.dialog.CPositionBeInvitedDialog;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.IUserInfoDuringLinkmic;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfoKt;
import com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent;
import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class TalkRoomLogUtils implements C0BS4 {
    public static String LJ;
    public static String LJFF;
    public static C310320BzH LJIIL;
    public static Boolean LJIILIIL;
    public static String LJIILJJIL;
    public static long LJIILL;
    public static long LJIJI;
    public static String LJIJJLI;
    public static long LJIL;
    public static long LJJ;
    public static long LJJI;
    public static final TalkRoomLogUtils LIZ = new TalkRoomLogUtils();
    public static C310430BzS LIZIZ = new C310430BzS(null, null, null);
    public static final C310350BzK LIZJ = new C310350BzK();
    public static final C21234217wX LIZLLL = new C21234217wX(new HashMap(), TalkRoomLogUtils$special$$inlined$multiMapOf$1.INSTANCE);
    public static final Map<C802002xz, String> LJI = new LinkedHashMap();
    public static final Map<Integer, String> LJII = new LinkedHashMap();
    public static String LJIIIIZZ = "live";
    public static String LJIIIZ = "";
    public static String LJIIJ = "";
    public static String LJIIJJI = "";
    public static String LJIILLIIL = ProfileManager.VERSION;
    public static final Map<Integer, Long> LJIIZILJ = new LinkedHashMap();
    public static long LJIJ = System.currentTimeMillis();
    public static final Map<Integer, Long> LJIJJ = new LinkedHashMap();

    public static String LLILII(int i) {
        return i != 10 ? i != 4 ? i != 5 ? (i == 6 || i == 7) ? "chatroom_over" : "manual_close" : "close_member_cnt" : "func_switch" : "room_grouppk_interrupt";
    }

    public final void LJJLJLI(String applicantId, String passType, List list, String page, boolean z, boolean z2, Long l) {
        Intrinsics.checkNotNullParameter(applicantId, "applicantId");
        Intrinsics.checkNotNullParameter(passType, "passType");
        Intrinsics.checkNotNullParameter(page, "page");
        LJJLL(this, applicantId, passType, list, page, z, "", "", "null", "", z2, l, null, 2048);
    }

    public static C310350BzK LJIILLIIL() {
        return LIZJ;
    }

    @JvmStatic
    public static final int LJIILL() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
    }

    public static String LJFF() {
        Integer numValueOf = Integer.valueOf(LJIILL());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJLIIL(numValueOf, null, linkedHashMap);
        String str = (String) linkedHashMap.get("function_type");
        if (str == null) {
            return "live";
        }
        return str;
    }

    public static String LJIJ() {
        BehaviorSubject<List<ILinkPlayerInfoBridge>> behaviorSubject;
        List<ILinkPlayerInfoBridge> value;
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        int i = 0;
        if (c0chzLIZIZ != null && (behaviorSubject = c0chzLIZIZ.LJII) != null && (value = behaviorSubject.getValue()) != null) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (((ILinkPlayerInfoBridge) it.next()).isEnlarged()) {
                    i++;
                }
            }
            if (i == 2) {
                return "0";
            }
            return ProfileManager.VERSION;
        }
        return ProfileManager.VERSION;
    }

    public static String LJIJI() {
        AbstractC308590BwU value;
        InterfaceC1162204Zt<AbstractC308590BwU> interfaceC1162204ZtAl1;
        LinkRoomFightContext.i.getClass();
        LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
        if (linkRoomFightContextLIZ == null || (interfaceC1162204ZtAl1 = linkRoomFightContextLIZ.al1()) == null || (value = interfaceC1162204ZtAl1.getValue()) == null) {
            value = C308630BwY.LIZJ;
        }
        value.getClass();
        if (value instanceof C308610BwW) {
            return "processing";
        }
        if (value instanceof C308650Bwa) {
            return "punish";
        }
        return "punish_finish";
    }

    public static String LJIJJ() {
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            return "anchor";
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            return "user";
        }
        return "guest";
    }

    public static String LJIJJLI() {
        Integer numLIZ = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE.LIZ();
        if (numLIZ != null && numLIZ.intValue() != 40) {
            if (numLIZ.intValue() == 41) {
                return "money_first";
            }
            if (numLIZ.intValue() == 42) {
                return "complex_value";
            }
            return "time_first";
        }
        return "time_first";
    }

    public static String LJJ() {
        TeamFightContext.j.getClass();
        if (C306630BtK.LJ()) {
            return "prepare";
        }
        if (C306630BtK.LJI()) {
            return "processing";
        }
        if (C306630BtK.LJFF()) {
            return "punish";
        }
        return "punish_finish";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJJI() {
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            return "anchor";
        }
        boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            if (zIsAdmin) {
                return "administrator";
            }
            return "guest";
        }
        return "user";
    }

    @JvmStatic
    public static final void LLIIL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("live_type", "voice_live");
        linkedHashMap.put("function_type", "party");
        linkedHashMap.put("seat_fit_status", "off");
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_pre_link_show", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    public static int LJ() {
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            return interfaceC309940ByfLIZ.currentCPositionOpenSource();
        }
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null) {
            return interfaceC309910BycLIZ.currentCPositionOpenSource();
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            return iVoiceChatGuestServiceLIZ.currentCPositionOpenSource();
        }
        InterfaceC309820ByT.LJJJJL.getClass();
        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
        if (interfaceC309820ByTLIZ != null) {
            return interfaceC309820ByTLIZ.currentCPositionOpenSource();
        }
        return -1;
    }

    public static String LJIIZILJ() {
        IMiddlewarePageFilter iMiddlewarePageFilter;
        String lowerCase;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter = (IMiddlewarePageFilter) filter) != null && !TextUtils.isEmpty(iMiddlewarePageFilter.getAutoLinkMicFromUid())) {
            String autoLinkMic = iMiddlewarePageFilter.getAutoLinkMic();
            if (autoLinkMic != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = autoLinkMic.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.areEqual(lowerCase, "true")) {
                return "invite_mutual";
            }
        }
        return null;
    }

    public static boolean LJJIIZ() {
        List<Integer> list;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        C0CCE value3;
        C0C5M c0c5mLJJIII;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value3 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value3.LJJIII()) != null) {
            list = c0c5mLJJIII.LIZIZ;
        } else {
            list = null;
        }
        if (LinkMicPlayMode.haveCPositionPlayModeVideo(list) || ((interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null && value2.contains(13))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJJIJ() {
        long roomId;
        Object ownerUserIdString;
        IRoom value;
        IRoom value2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            roomId = value2.getRoomId();
        } else {
            roomId = 0;
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 == null || (value = room2.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = 0L;
        }
        LJLJLLL(LJIILL(), linkedHashMap);
        LJLIIL(Integer.valueOf(LJIILL()), null, linkedHashMap);
        linkedHashMap.put("room_id", String.valueOf(roomId));
        linkedHashMap.put("anchor_id", ownerUserIdString.toString());
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_connection_playmode_entry_show", linkedHashMap, IRoom.class);
    }

    public static void LJJJLZIJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJLJLLL(LJIILL(), linkedHashMap);
        LJLIIL(Integer.valueOf(LJIILL()), null, linkedHashMap);
        LLFF(linkedHashMap);
        linkedHashMap.put("play_mode", "link_room");
        linkedHashMap.put("duration", String.valueOf((System.currentTimeMillis() - LJIJ) / 1000));
        linkedHashMap.put("is_link_room", LJIILLIIL);
        LLIFFJFJJ(linkedHashMap);
        C308540BwP.LIZIZ(linkedHashMap, true);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", linkedHashMap, IRoom.class);
    }

    public final void LJJLIIIIJ() throws NumberFormatException {
        Map<String, String> map;
        C310320BzH c310320BzH = LJIIL;
        if (c310320BzH != null) {
            String str = c310320BzH.LIZ;
            Long l = c310320BzH.LJIIIZ;
            int i = c310320BzH.LIZIZ;
            boolean z = c310320BzH.LIZJ;
            IRoom iRoom = c310320BzH.LJII;
            String str2 = c310320BzH.LJIIIIZZ;
            String str3 = c310320BzH.LIZLLL;
            boolean z2 = c310320BzH.LJ;
            boolean z3 = c310320BzH.LJFF;
            String str4 = c310320BzH.LJI;
            C310360BzL c310360BzL = new C310360BzL();
            if (C309430Bxq.LJ() == 1) {
                map = c310320BzH.LJIILJJIL;
            } else {
                map = null;
            }
            LJJJLIIL(str, l, null, i, z, false, iRoom, str2, null, null, str3, z2, z3, str4, null, null, c310360BzL, map, null, null);
        }
    }

    @JvmStatic
    public static final boolean LJJZ(int i) {
        C310440BzT.d.getClass();
        return C310440BzT.g.contains(Integer.valueOf(i));
    }

    public static void LJL(Map logMap) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (LiveInfraPluginProperties.ENABLE_CHATROOM_DISTRIBUTE_TO_FRIEND.LIZ().booleanValue()) {
            str = "on";
        } else {
            str = "off";
        }
        logMap.put("link_distribute_switch_type", str);
    }

    public static void LLIIIZ(Map param) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            str = "admin";
        }
        param.put("user_type", str);
    }

    @JvmStatic
    public static final void LIZIZ(Map<String, String> params) {
        String shootWay;
        Intrinsics.checkNotNullParameter(params, "params");
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && (shootWay = ((IMiddlewarePageFilter) filter).getShootWay()) != null) {
            ((HashMap) params).put("shoot_way", shootWay);
        }
    }

    public static void LJJJJJL(Long l) {
        if (l != null) {
            l.longValue();
            HashMap map = new HashMap();
            LJLJLLL(LJIILL(), map);
            LJL(map);
            map.put("duration", l.toString());
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_chatroom_interact_loading_duration", map, IRoom.class, C274780Aj3.class);
            return;
        }
        ALogger.e("TalkRoomLogUtils", "logChatRoomInteractDurationV2 error, duration is null!");
    }

    public static void LJJLIIIJLLLLLLLZ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voice_room_show_v2", new HashMap(logMap), IRoom.class, C274780Aj3.class);
    }

    public static void LJJLIIJ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voice_room_show_v3", new HashMap(logMap), IRoom.class, C274780Aj3.class);
    }

    @JvmStatic
    public static final void LJJZZI(Map<String, String> logMap) {
        IRoom value;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            logMap.put("anchor_id", value.getOwnerUserIdString());
            logMap.put("room_id", String.valueOf(value.getId()));
        }
    }

    public static void LJLJI(Map logMap) {
        Integer numValueOf = Integer.valueOf(LJIILL());
        Integer numLJI = C309430Bxq.LJI();
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (numValueOf != null && numValueOf.intValue() != 0) {
            logMap.put("function_type", LJIILJJIL(numValueOf, numLJI, null));
        } else {
            logMap.put("function_type", LJIIIIZZ);
        }
        logMap.put("function_type2", LJIIIIZZ);
    }

    @JvmStatic
    public static final void LJLJJL(Map<String, String> logMap) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C315470CIc c315470CIc = LinkmicApplyFloatWindowManager.y;
        if (C271020Acz.LIZ().f) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        ((HashMap) logMap).put("is_apply_reserve", str);
        C271020Acz.LIZ().f = false;
    }

    @JvmStatic
    public static final void LJLJLJ(Map<String, String> logMap) {
        IRoom value;
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        C07P7 c07p7LIZJ = C07NN.LIZJ(value).LIZJ();
        if (c07p7LIZJ != null && c07p7LIZJ.LJIILLIIL(value, null)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        logMap.put("is_paidlive", str);
    }

    public static void LJLLI(Map logMap) {
        int iLJIILL = LJIILL();
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (iLJIILL != 4) {
            if (iLJIILL != 5) {
                if (iLJIILL != 12) {
                    switch (iLJIILL) {
                        case 8:
                            logMap.put("live_type", "video_live");
                            break;
                        case 9:
                            logMap.put("live_type", "voice_live");
                            break;
                        case 10:
                            logMap.put("live_type", "voice_live");
                            break;
                    }
                    return;
                }
                logMap.put("live_type", "video_live");
                return;
            }
            logMap.put("live_type", "voice_live");
            return;
        }
        logMap.put("live_type", "video_live");
    }

    @JvmStatic
    public static final void LJZ(Map<String, String> logMap) {
        C0C3E c0c3eLIZ;
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C0C3E c0c3eLIZ2 = C292570BSa.LIZ();
        if ((c0c3eLIZ2 != null && c0c3eLIZ2.oh()) || ((c0c3eLIZ = C292570BSa.LIZ()) != null && c0c3eLIZ.Qg())) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        ((HashMap) logMap).put("pre_status", str);
    }

    @JvmStatic
    public static final void LLFF(Map<String, String> logMap) {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            if (LinkMicPlayMode.haveDynamicLayoutPlayMode(c0c5mLJJIII.LIZIZ)) {
                logMap.put("seat_fit_status", "on");
            } else {
                logMap.put("seat_fit_status", "off");
            }
        }
    }

    public static void LLFFF(Map logMap) {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            if (LinkMicPlayMode.haveDynamicLayoutPlayMode(c0c5mLJJIII.LIZIZ)) {
                logMap.put("seat_fit_status", "on");
            } else {
                logMap.put("seat_fit_status", "off");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJIIJZLJL(java.util.List r5) {
        /*
            X.0C8P r0 = X.C0C8O.e
            r0.getClass()
            X.0CHZ r0 = X.C0C8P.LIZIZ()
            r4 = 0
            if (r0 == 0) goto L41
            io.reactivex.subjects.BehaviorSubject<java.util.List<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge>> r0 = r0.LJII
            if (r0 == 0) goto L41
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L41
            java.util.Iterator r3 = r0.iterator()
        L1c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L78
            java.lang.String r1 = r0.getIdString()
        L33:
            java.lang.String r0 = X.C309430Bxq.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1c
        L3d:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r2 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r2
            if (r2 != 0) goto L6e
        L41:
            if (r5 == 0) goto L7c
            java.util.Iterator r3 = r5.iterator()
        L47:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L76
            java.lang.String r1 = r0.getIdString()
        L5e:
            java.lang.String r0 = X.C309430Bxq.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L47
            r4 = r2
        L69:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r4 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r4
            r2 = r4
            if (r2 == 0) goto L7c
        L6e:
            boolean r1 = r2.isEnlarged()
            r0 = 1
            if (r1 != r0) goto L7c
            return r0
        L76:
            r1 = r4
            goto L5e
        L78:
            r1 = r4
            goto L33
        L7a:
            r2 = r4
            goto L3d
        L7c:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJJIIJZLJL(java.util.List):boolean");
    }

    @JvmStatic
    public static final void LJJLIIIJL(String source) {
        long roomId;
        Object ownerUserIdString;
        IRoom value;
        IRoom value2;
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            roomId = value2.getRoomId();
        } else {
            roomId = 0;
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 == null || (value = room2.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = 0L;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJLJLLL(LJIILL(), linkedHashMap);
        LJLIIL(Integer.valueOf(LJIILL()), null, linkedHashMap);
        LLFF(linkedHashMap);
        linkedHashMap.put("source", source);
        linkedHashMap.put("room_id", String.valueOf(roomId));
        linkedHashMap.put("anchor_id", ownerUserIdString.toString());
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_music_icon_click", linkedHashMap, IRoom.class);
    }

    @JvmStatic
    public static final void LJJZZIII(Map<String, String> logMap) {
        String strCurrentCPositionUserType;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            strCurrentCPositionUserType = interfaceC309940ByfLIZ.currentCPositionUserType();
        } else {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                strCurrentCPositionUserType = interfaceC309910BycLIZ.currentCPositionUserType();
            } else {
                IVoiceChatGuestService.Companion.getClass();
                IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                if (iVoiceChatGuestServiceLIZ != null) {
                    strCurrentCPositionUserType = iVoiceChatGuestServiceLIZ.currentCPositionUserType();
                } else {
                    InterfaceC309820ByT.LJJJJL.getClass();
                    InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                    if (interfaceC309820ByTLIZ != null) {
                        strCurrentCPositionUserType = interfaceC309820ByTLIZ.currentCPositionUserType();
                    } else {
                        IVoiceChatGuestService iVoiceChatGuestServiceLIZ2 = C313820CBt.LIZ();
                        if (iVoiceChatGuestServiceLIZ2 != null) {
                            strCurrentCPositionUserType = iVoiceChatGuestServiceLIZ2.currentCPositionUserType();
                        } else {
                            InterfaceC309820ByT interfaceC309820ByTLIZ2 = C313830CBu.LIZ();
                            if (interfaceC309820ByTLIZ2 != null) {
                                strCurrentCPositionUserType = interfaceC309820ByTLIZ2.currentCPositionUserType();
                            } else {
                                strCurrentCPositionUserType = LiveAudienceAvatarConfig.DEFAULT;
                            }
                        }
                    }
                }
            }
        }
        HashMap map = (HashMap) logMap;
        map.put("current_enlarge_user_type", strCurrentCPositionUserType);
        map.put("enlarge_open_from", String.valueOf(LJ()));
    }

    public static void LJLI(Map map) throws NumberFormatException {
        IRoom value;
        int iIntValue;
        String str;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            Map<String, String> anchorABMap = value.getAnchorABMap();
            if (anchorABMap != null && anchorABMap.containsKey("linkmic_video_equal_enlarge_full")) {
                String str2 = value.getAnchorABMap().get("linkmic_video_equal_enlarge_full");
                if (str2 != null) {
                    iIntValue = Integer.parseInt(str2);
                }
                str = LiveAudienceAvatarConfig.DEFAULT;
                map.put("enlarge_show_type", str);
            }
            iIntValue = ((Number) C0Q6W.Q1.getValue(null, C0Q6W.LIZ[378])).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1 && iIntValue != 2) {
                    if (iIntValue != 3) {
                        str = "unknown";
                    } else {
                        str = "video_normal";
                    }
                } else {
                    str = "video_fit";
                }
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            map.put("enlarge_show_type", str);
        }
    }

    @JvmStatic
    public static final void LJLLILLLL(Map<String, String> logMap) {
        String str;
        Map<String, String> map;
        String str2;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (!(filter instanceof IMiddlewarePageFilter)) {
            filter = null;
        }
        String str3 = "";
        if (filter == null || (map2 = filter.getMap()) == null || (str = map2.get("enter_from_merge")) == null) {
            str = "";
        }
        if (TextUtils.equals("homepage_fresh", str)) {
            ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if ((filter2 instanceof IMiddlewarePageFilter) && filter2 != null && (map = filter2.getMap()) != null && (str2 = map.get("enter_method")) != null) {
                str3 = str2;
            }
            if (Intrinsics.areEqual(str3, "shake")) {
                ((HashMap) logMap).put("match_enter_from", "live_outside");
                return;
            } else {
                if (!Intrinsics.areEqual(str3, "match")) {
                    return;
                }
                ((HashMap) logMap).put("match_enter_from", "live_outside");
                return;
            }
        }
        if (!TextUtils.equals("live_detail", str)) {
            return;
        }
        ((HashMap) logMap).put("match_enter_from", "live_detail");
    }

    @JvmStatic
    public static final void LLFII(Map<String, String> logMap) {
        LinkmicPositionItem next;
        String activeName;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter instanceof LinkUserInfoCenterV2) {
            LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserInfoCenter;
            HashMap map = (HashMap) logMap;
            map.put("seat_num", String.valueOf(linkUserInfoCenterV2.LJI()));
            Iterator<LinkmicPositionItem> it = linkUserInfoCenterV2.g.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((int) next.getPosition()) == linkUserInfoCenterV2.LIZLLL(C309430Bxq.LJJJJZI())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LinkmicPositionItem linkmicPositionItem = next;
            if (linkmicPositionItem == null || (activeName = linkmicPositionItem.getActiveName()) == null) {
                activeName = "";
            }
            map.put("seat_name", activeName);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LLIFFJFJJ(Map logMap) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            str = "admin";
        } else {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 0) {
                str = "user";
            } else {
                str = "guest";
            }
        }
        logMap.put("user_type", str);
    }

    public static void LLII(Map logMap) {
        C0Q7B themeManager;
        IVoiceLiveTheme iVoiceLiveThemeLJIIIZ;
        String string;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        boolean zAreEqual = Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (themeManager = iInteractService.getThemeManager(zAreEqual)) != null && (iVoiceLiveThemeLJIIIZ = themeManager.LJIIIZ(themeManager.LJ())) != null) {
            if (iVoiceLiveThemeLJIIIZ.isUgcImage()) {
                string = "0";
            } else {
                string = Long.valueOf(iVoiceLiveThemeLJIIIZ.getId()).toString();
                if (string == null) {
                    string = "";
                }
            }
            logMap.put("template_id", string);
        }
    }

    public static void LLIILZL(String str) {
        int iIntValue;
        int iLJ = C309430Bxq.LJ();
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        String str2 = LJ;
        if (str2 == null) {
            str2 = "";
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str2) && iIntValue != 0) {
            Map<C802002xz, String> map = LJI;
            CharSequence charSequence = (CharSequence) ((LinkedHashMap) map).get(new C802002xz(iLJ, iIntValue));
            if (charSequence == null || StringsKt__StringsKt.isBlank(charSequence)) {
                map.put(new C802002xz(iLJ, iIntValue), str2);
            }
        }
        LJ = str;
    }

    public static void LLILL(ILinkerDetail linkerDetail) {
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        Intrinsics.checkNotNullParameter(linkerDetail, "linkerDetail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update room, uiLayout ");
        sb.append(linkerDetail.getUiLayout());
        sb.append(" play modes ");
        sb.append(linkerDetail.getPlayModes());
        ALogger.d("TalkRoomLogUtils", StringBuilderCache.release(sb));
        List<Long> playModes = linkerDetail.getPlayModes();
        if (playModes != null) {
            Iterator<T> it = playModes.iterator();
            while (it.hasNext()) {
                int iLongValue = (int) ((Number) it.next()).longValue();
                if (!LinkMicPlayMode.isKtvComponentPlayMode(iLongValue) && (interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
                    value.Zk1(iLongValue);
                }
            }
        }
        LJIJJLI = C297540Bef.LJIIIIZZ(Integer.valueOf(linkerDetail.getUiLayout()));
    }

    @JvmStatic
    public static final void LIZJ(String userId) {
        String ownerUserIdString;
        String str;
        IRoom value;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        Map<String, String> map5;
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (Intrinsics.areEqual(userId, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            str = "oneself";
        } else {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            if (Intrinsics.areEqual(userId, ownerUserIdString)) {
                str = "anchor";
            } else {
                str = "audience";
            }
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (!(filter instanceof IMiddlewarePageFilter)) {
            filter = null;
        }
        if (filter != null && (map5 = filter.getMap()) != null && map5.get("enter_from_merge") != null) {
            String.valueOf(filter.getMap().get("enter_from_merge"));
        }
        if (filter != null && (map3 = filter.getMap()) != null && map3.get("enter_method") != null && filter != null && (map4 = filter.getMap()) != null) {
            map4.get("enter_method");
        }
        if (filter != null && (map = filter.getMap()) != null && map.get("action_type") != null && filter != null && (map2 = filter.getMap()) != null) {
            map2.get("action_type");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        userId.toString();
        linkedHashMap.put("user_id", userId);
        linkedHashMap.put("user_type", str);
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJJZZI(linkedHashMap);
        LJLJLLL(currentScene, linkedHashMap);
        linkedHashMap.put("function_type", LJFF());
        MiddlewareLiveLogger.inst().sendLog("livesdk_mic_counter_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static String LJIILIIL(Integer num) {
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value;
        IRoom value2;
        IRoom value3;
        Collection<ILinkPlayerInfoBridge> onlineUserList;
        String idString;
        if (num != null && num.intValue() == 26) {
            return "stable_double";
        }
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
            int enlargeGuestType = value.getEnlargeGuestType();
            String ownerUserIdString = null;
            if (enlargeGuestType == EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal()) {
                ArrayList arrayList = new ArrayList();
                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
                if (linkUserInfoCenter != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
                    for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : onlineUserList) {
                        if (iLinkPlayerInfoBridge.isEnlarged()) {
                            IBaseUser user = iLinkPlayerInfoBridge.getUser();
                            if (user == null || (idString = user.getIdString()) == null) {
                                idString = "";
                            }
                            arrayList.add(idString);
                        }
                    }
                }
                int size = arrayList.size();
                if (size != 1) {
                    if (size == 2) {
                        return "double";
                    }
                    return LiveAudienceAvatarConfig.DEFAULT;
                }
                Object obj = arrayList.get(0);
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value3 = room.getValue()) != null) {
                    ownerUserIdString = value3.getOwnerUserIdString();
                }
                if (Intrinsics.areEqual(obj, ownerUserIdString)) {
                    return "anchor";
                }
                return "guest";
            }
            if (enlargeGuestType == EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Single.ordinal()) {
                List<String> enlargedUserIdList = EnlargeGuestInfoKt.getEnlargedUserIdList(value);
                if (enlargedUserIdList != null) {
                    InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
                    if (room2 != null && (value2 = room2.getValue()) != null) {
                        ownerUserIdString = value2.getOwnerUserIdString();
                    }
                    if (CollectionsKt___CollectionsKt.contains(enlargedUserIdList, ownerUserIdString)) {
                        return "anchor";
                    }
                }
                return "guest";
            }
            if (enlargeGuestType == EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double.ordinal()) {
                List<String> enlargedUserIdList2 = EnlargeGuestInfoKt.getEnlargedUserIdList(value);
                if (enlargedUserIdList2 != null && enlargedUserIdList2.size() > 1) {
                    return "double";
                }
                return "double_one";
            }
        }
        return "";
    }

    public static void LJJIZ(int i) {
        IRoom value;
        String str;
        String idString;
        Long lValueOf;
        String string;
        IBaseUser owner;
        HashMap map = new HashMap();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (value != null && value.isLiveTypeAudio()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        map.put("live_type", str);
        if (value == null || (owner = value.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        map.put("anchor_id", idString);
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        } else {
            lValueOf = null;
        }
        map.put("room_id", String.valueOf(lValueOf));
        map.put("icon_type", "empty");
        map.put("user_type", "audience");
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null || (string = Integer.valueOf(C309430Bxq.LJIIIIZZ(linkUserInfoCenter)).toString()) == null) {
            string = "0";
        }
        map.put("link_cnt", string);
        LJLIIL(Integer.valueOf(LJIILL()), null, map);
        String strLJII = C297540Bef.LJII(Integer.valueOf(LinkPanelUtilKt.LIZLLL()), Integer.valueOf(LIZJ.LIZ), C309430Bxq.LIZJ());
        if (strLJII != null) {
            map.put("layout_type", strLJII);
        }
        if (i != -1) {
            LJLJJLL(i, map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_empty_seat_show", map, new Object[0]);
    }

    @JvmStatic
    public static final void LJLLLL(Map<String, String> logMap) {
        boolean zLIZJ;
        String str;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        long jLongValue;
        Long value3;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        IRoom value4 = null;
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value2 = room.getValue()) != null) {
            InterfaceC1162204Zt<Long> cameraId = interfaceC1591810rPsLJIIJ.getCameraId();
            if (cameraId != null && (value3 = cameraId.getValue()) != null) {
                jLongValue = value3.longValue();
            } else {
                jLongValue = 0;
            }
            zLIZJ = C07P4.LIZJ(value2, Long.valueOf(jLongValue));
        } else {
            zLIZJ = false;
        }
        LJLJLJ(logMap);
        if (zLIZJ) {
            str = "paid";
        } else {
            str = "unpaid";
        }
        logMap.put("pay_ticket_status", str);
        if (zLIZJ) {
            InterfaceC1162204Zt<IRoom> room2 = interfaceC1591810rPsLJIIJ.getRoom();
            if (room2 != null) {
                value = room2.getValue();
            } else {
                value = null;
            }
            logMap.put("is_other_channel", C07NN.LIZJ(value).LIZJ().LIZJ());
            InterfaceC1162204Zt<IRoom> room3 = interfaceC1591810rPsLJIIJ.getRoom();
            if (room3 != null) {
                value4 = room3.getValue();
            }
            logMap.put("ticket_id", String.valueOf(C07NN.LIZJ(value4).LIZJ().LJIJJLI(0L, interfaceC1591810rPsLJIIJ.getDataCenter())));
        }
    }

    @JvmStatic
    public static final void LJLZ(Map<String, String> logMap) {
        String strRelease;
        String str;
        C306580BtF c306580BtFLIZIZ;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        C0CCE value2;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        C0CCE value3;
        C0C5M c0c5mLJJIII2;
        List<Integer> list2;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value3 = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII2 = value3.LJJIII()) != null && (list2 = c0c5mLJJIII2.LIZIZ) != null && list2.contains(1)) {
            strRelease = "video_friend";
        } else {
            strRelease = "";
        }
        int iLJ = C309430Bxq.LJ();
        if (iLJ == 8 || iLJ == 12 || iLJ == 5) {
            C306580BtF.k.getClass();
            if (C306570BtE.LJ() || ((c306580BtFLIZIZ = C306570BtE.LIZIZ()) != null && (interfaceC1162204ZtAl1 = c306580BtFLIZIZ.al1()) != null && interfaceC1162204ZtAl1.getValue().intValue() == 0 && (((interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value2.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(5)) || ((room = C309360Bxj.LJIIJ().getRoom()) != null && (value = room.getValue()) != null && (linkerDetail = value.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(5L))))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                if (strRelease.length() > 0) {
                    str = ",bomb";
                } else {
                    str = "bomb";
                }
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            }
        }
        logMap.put("play_type", strRelease);
    }

    public static void LJJJJJ(boolean z) {
        String ownerUserIdString;
        Object obj;
        String str;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl1;
        C0Q26 value;
        Long lK3;
        IRoom value2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJLJLLL(LJIILL(), linkedHashMap);
        LJLIIL(Integer.valueOf(LJIILL()), null, linkedHashMap);
        LLFF(linkedHashMap);
        C310350BzK c310350BzK = LIZJ;
        linkedHashMap.put("current_enlarge_user_type", LJIILIIL(Integer.valueOf(c310350BzK.LIZ)));
        if (c310350BzK.LIZ == 26) {
            linkedHashMap.put("is_empty_enlarge_seat", LJIJ());
        }
        linkedHashMap.put("action_type", "default_accept");
        linkedHashMap.put("seat_num", String.valueOf(C309430Bxq.LJJJ()));
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            ownerUserIdString = value2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        String str2 = "anchor";
        if (Intrinsics.areEqual(strLJJJJZI, ownerUserIdString)) {
            obj = "anchor";
        } else {
            obj = "guest";
        }
        linkedHashMap.put("user_type", obj);
        strLJJJJZI.toString();
        linkedHashMap.put("enlarge_user_id", strLJJJJZI);
        if (!Intrinsics.areEqual(strLJJJJZI, ownerUserIdString)) {
            str2 = "guest";
        }
        linkedHashMap.put("enlarge_user_type", str2);
        linkedHashMap.put("enlarge_open_from", String.valueOf(LJ()));
        if (C309430Bxq.LJ() == 12) {
            LJLI(linkedHashMap);
        }
        if (z) {
            linkedHashMap.put("is_double", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("is_double", "0");
        }
        if (LJJIIJZLJL(null)) {
            linkedHashMap.put("is_anchor_enlarge", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("is_anchor_enlarge", "0");
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 28) {
            str = "avatar";
        } else {
            str = "classic";
        }
        linkedHashMap.put("play_layout", str);
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ != null && (interfaceC1702406epEl1 = c0pn5LIZ.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null && (lK3 = value.k3()) != null) {
            linkedHashMap.put("avatar_id", String.valueOf(lK3.longValue()));
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_guest_enlarge_open_success", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    @JvmStatic
    public static final void LJLIL(Integer num, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        LJLIIL(num, null, logMap);
    }

    @JvmStatic
    public static final void LL(String str, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (str != null) {
            ((HashMap) logMap).put("request_id", str);
        }
    }

    @JvmStatic
    public static final void LLD(Boolean bool, Map logMap) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = "on";
        } else {
            str = "off";
        }
        ((HashMap) logMap).put("seat_fit_status", str);
    }

    @JvmStatic
    public static final void LLF(List playModes, Map logMap) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(playModes, "playModes");
        if (LinkMicPlayMode.haveDynamicLayoutPlayMode(playModes)) {
            str = "on";
        } else {
            str = "off";
        }
        logMap.put("seat_fit_status", str);
    }

    public static void LLILIL(int i, boolean z) {
        if (z) {
            LIZJ.LIZIZ = 0;
        } else {
            C310350BzK c310350BzK = LIZJ;
            c310350BzK.LIZIZ = c310350BzK.LIZ;
        }
        LIZJ.LIZ = i;
    }

    @JvmStatic
    public static final void LJJIIZI(String toUserId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        HashMap map = new HashMap();
        LJLJLLL(LJIILL(), map);
        map.put("function_type", "ktv");
        map.put("to_user_id", toUserId);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("button_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_user_camera_open_click", map, IRoom.class);
    }

    @JvmStatic
    public static final void LJLJLLL(int i, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (i != 1) {
            if (i != 12) {
                if (i != 4) {
                    if (i != 5) {
                        switch (i) {
                            case 8:
                                logMap.put("live_type", "video_live");
                                break;
                            case 9:
                                logMap.put("live_type", "voice_live");
                                break;
                            case 10:
                                logMap.put("live_type", "voice_live");
                                break;
                        }
                        return;
                    }
                    logMap.put("live_type", "voice_live");
                    return;
                }
            } else {
                logMap.put("live_type", "video_live");
                return;
            }
        }
        logMap.put("live_type", "video_live");
    }

    @JvmStatic
    public static final void LJLLLLLL(Integer num, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (num != null && num.intValue() == 1) {
            logMap.put("pk_id", String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL()));
            logMap.put("is_in_pk", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LLIIII(IVoiceLiveTheme iVoiceLiveTheme, Map logMap) {
        String string;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (iVoiceLiveTheme != null) {
            boolean z = true;
            if (!iVoiceLiveTheme.isUgcImage()) {
                z = false;
            }
            String str = "";
            if (z) {
                string = "0";
            } else {
                string = Long.valueOf(iVoiceLiveTheme.getId()).toString();
                if (string == null) {
                    string = "";
                }
            }
            HashMap map = (HashMap) logMap;
            map.put("template_id", string);
            String imageUri = iVoiceLiveTheme.getImageUri();
            if (imageUri != null) {
                str = imageUri;
            }
            map.put("pic_uri", str);
        }
    }

    @JvmStatic
    public static final void LLIIIILZ(int i, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (i == UserType.ANCHOR.getValue()) {
            ((HashMap) logMap).put("to_user_type", "anchor");
        } else if (i == UserType.AUDIENCE.getValue()) {
            ((HashMap) logMap).put("to_user_type", "link_user");
        } else {
            if (i != UserType.GUEST.getValue()) {
                return;
            }
            ((HashMap) logMap).put("to_user_type", "guest");
        }
    }

    @JvmStatic
    public static final void LLIIIJ(String uid, Map logMap) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (LJJIIZ() && C309430Bxq.LJJLIIIJILLIZJL(uid)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        logMap.put("is_audience_enlarged_currently", str);
        logMap.put("enlarge_open_from", String.valueOf(LJ()));
    }

    @JvmStatic
    public static final void LLIIIL(String uid, Map logMap) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (LJJIIZ() && C309430Bxq.LJJLIIIJILLIZJL(uid)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        logMap.put("is_audience_enlarged_currently", str);
        logMap.put("enlarge_open_from", String.valueOf(LJ()));
    }

    public static void LLIIJI(String requestPage, String str) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            linkedHashMap.put("to_user_id", str);
        }
        linkedHashMap.put("request_page", requestPage);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_return_gift_icon_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static void LLIIJLIL(String requestPage, String str) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            linkedHashMap.put("to_user_id", str);
        }
        linkedHashMap.put("request_page", requestPage);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_return_gift_icon_show", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    @JvmStatic
    public static final void LIZ(Map<String, String> params, boolean z) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = "on";
        if (C0C07.LLJJJIL.LIZ().booleanValue()) {
            obj = "on";
        } else {
            obj = "off";
        }
        HashMap map = (HashMap) params;
        map.put("admin_switch_type", obj);
        if (z) {
            if (C0C07.LLJJ.LIZ().booleanValue()) {
                obj3 = "on";
            } else {
                obj3 = "off";
            }
            map.put("fans_apply_switch_type", obj3);
            if (!C0C07.LLJJIJIL.LIZ().booleanValue()) {
                str = "off";
            }
            map.put("apply_approve_switch_type", str);
            return;
        }
        if (C0C07.LLFII.LIZ().booleanValue()) {
            obj2 = "on";
        } else {
            obj2 = "off";
        }
        map.put("fans_apply_switch_type", obj2);
        if (!C0C07.LLFFF.LIZ().booleanValue()) {
            str = "off";
        }
        map.put("apply_approve_switch_type", str);
    }

    public static String LJIL(int i, LinkApplyType linkApplyType) {
        if (i == 101) {
            return "seat";
        }
        if (i == 102) {
            return "bottom";
        }
        if (i == 103) {
            return "popup";
        }
        if (i == 110) {
            return "task";
        }
        if (i == 111) {
            return "top";
        }
        if (i == 113) {
            return "card";
        }
        if (i == 112) {
            return "apply_panel";
        }
        if (i == 104) {
            return "seat_popup";
        }
        if (i == 109) {
            return "emoji_panel";
        }
        if (i == 108) {
            return "pre_link_seat";
        }
        if (i == 114) {
            if (linkApplyType == LinkApplyType.KTV_MULTI_CHORUS) {
                return "live_chorus";
            }
            return "live_song";
        }
        if (i == 115) {
            return "associated_apply";
        }
        if (i == 116) {
            return "associated_invite";
        }
        if (C0C58.LJIIL().LJJIJIL == 114) {
            if (linkApplyType == LinkApplyType.KTV_MULTI_CHORUS) {
                return "live_chorus";
            }
            return "live_song";
        }
        return null;
    }

    @JvmStatic
    public static final void LJJIII(String requestPage, List list) {
        boolean z;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", requestPage);
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJLJLLL(currentScene, linkedHashMap);
        LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        Integer numValueOf = Integer.valueOf(currentScene);
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        LJLJJI(linkedHashMap, numValueOf, !z);
        if (currentScene != 0 && list != null && !list.isEmpty()) {
            LLFZ(list, linkedHashMap);
        }
        LJLZ(linkedHashMap);
        LJL(linkedHashMap);
        LLFF(linkedHashMap);
        LJLLLL(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_break_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static void LJJJJLI(String cancelEnlargeUserType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(cancelEnlargeUserType, "cancelEnlargeUserType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJLJLLL(LJIILL(), linkedHashMap);
        LJLIIL(Integer.valueOf(LJIILL()), null, linkedHashMap);
        LLFF(linkedHashMap);
        linkedHashMap.put("current_enlarge_user_type", LJIILIIL(Integer.valueOf(LIZJ.LIZ)));
        if (z) {
            str = "anchor";
        } else {
            str = "admin";
        }
        linkedHashMap.put("user_type", str);
        linkedHashMap.put("cancel_enlarge_user_type", cancelEnlargeUserType);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_anchor_enlarge_guest_cancel", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    @JvmStatic
    public static final void LJJLIIIJ(int i, int i2) {
        Object obj;
        HashMap map = new HashMap();
        LJLJLLL(LJIILL(), map);
        String str = "party_room";
        if (i != 8 && i == 12) {
            obj = "party_room";
        } else {
            obj = "chat_room";
        }
        map.put("before_function", obj);
        if (i2 == 8 || i2 != 12) {
            str = "chat_room";
        }
        map.put("interact_function", str);
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(LJFF)) {
            String str2 = LJFF;
            Intrinsics.checkNotNull(str2);
            map.put("request_page", str2);
        } else {
            map.put("request_page", "link_setting_panel");
        }
        MiddlewareLiveLogger.inst().sendLog("anchor_switch_room_type", map, IRoom.class, C274780Aj3.class);
        LJFF = null;
    }

    public static void LJJLIL(Long l, Map logMap) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBb;
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (l != null) {
            l.longValue();
            HashMap map = new HashMap(logMap);
            map.put("duration", l.toString());
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa = C309360Bxj.LJIIJ().Ua();
            if ((interfaceC1162204ZtUa != null && interfaceC1162204ZtUa.getValue().booleanValue()) || ((interfaceC1162204ZtBb = C309360Bxj.LJIIJ().bb()) != null && interfaceC1162204ZtBb.getValue().booleanValue())) {
                str = "on";
            } else {
                str = "off";
            }
            map.put("earphone_status", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_voice_room_watch_duration_v2", map, IRoom.class, C274780Aj3.class);
            return;
        }
        ALogger.e("TalkRoomLogUtils", "logVoiceRoomWatchDurationV2WhenSwitch error, duration is null!");
    }

    public static void LJJLJ(Long l, Map logMap) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBb;
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (l != null) {
            l.longValue();
            HashMap map = new HashMap(logMap);
            map.put("duration", l.toString());
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa = C309360Bxj.LJIIJ().Ua();
            if ((interfaceC1162204ZtUa != null && interfaceC1162204ZtUa.getValue().booleanValue()) || ((interfaceC1162204ZtBb = C309360Bxj.LJIIJ().bb()) != null && interfaceC1162204ZtBb.getValue().booleanValue())) {
                str = "on";
            } else {
                str = "off";
            }
            map.put("earphone_status", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_voice_room_watch_duration_v3", map, IRoom.class, C274780Aj3.class);
            return;
        }
        ALogger.e("TalkRoomLogUtils", "logVoiceRoomWatchDurationV3WhenSwitch error, duration is null!");
    }

    @JvmStatic
    public static final void LJLJJLL(int i, Map<String, String> logMap) {
        Integer numValueOf;
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
            numValueOf = Integer.valueOf(value.getEnlargeGuestType());
        } else {
            numValueOf = null;
        }
        int iOrdinal = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
            return;
        }
        int iOrdinal2 = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Single.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal2) {
            if (i != 0) {
                return;
            }
        } else {
            int iOrdinal3 = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double.ordinal();
            if (numValueOf == null || numValueOf.intValue() != iOrdinal3) {
                return;
            }
            if (i != 0 && i != 1) {
                return;
            }
        }
        ((HashMap) logMap).put("is_enlarge_seat", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJZL(Map<String, String> logMap, boolean z) {
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyMb;
        Integer value;
        IMiddlewarePageFilter iMiddlewarePageFilter;
        String relevantLiveEnterRoomExtraParams;
        JSONObject jsonObject;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        try {
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if ((filter instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter = (IMiddlewarePageFilter) filter) != null && (relevantLiveEnterRoomExtraParams = iMiddlewarePageFilter.getRelevantLiveEnterRoomExtraParams()) != null && (jsonObject = JsonUtilsKt.toJsonObject(relevantLiveEnterRoomExtraParams)) != null) {
                String strOptString = jsonObject.optString("video_id");
                if (strOptString != null) {
                    logMap.put("video_id", strOptString);
                }
                String strOptString2 = jsonObject.optString("video_live_label");
                if (strOptString2 != null) {
                    logMap.put("video_live_label", strOptString2);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.ut.tal2", "purel4livitlma", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("TalkRoomLogUtils", "can't parse json for relevant log", e);
        }
        if (z && (interfaceC1162704ZyMb = C309360Bxj.LJIIJ().Mb()) != null && (value = interfaceC1162704ZyMb.getValue()) != null) {
            logMap.put("order", String.valueOf(value.intValue()));
        }
    }

    public static void LLFZ(List songList, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(songList, "songList");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int i = 0;
        for (Object obj : songList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            KtvMusic ktvMusic = (KtvMusic) obj;
            if (i > 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(ktvMusic.getId());
            sb2.append(ktvMusic.getTitle());
            i = i2;
        }
        logMap.put("song_id", sb.toString());
        logMap.put("song_name", sb2.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LLI(java.lang.Integer r3, java.util.Map r4) {
        /*
            java.lang.String r0 = "logMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r3 == 0) goto L4d
            int r1 = r3.intValue()
            r0 = 12
            if (r1 == r0) goto L1e
            int r1 = r3.intValue()
            r0 = 8
            if (r1 == r0) goto L1e
            int r1 = r3.intValue()
            r0 = 5
            if (r1 != r0) goto L4d
        L1e:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r2 = X.C0C07.LJLJJL
            java.lang.Object r0 = r2.LIZ()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r3 = 2
            if (r0 == 0) goto L7d
            int r0 = r0.intValue()
            if (r0 != r3) goto L7d
            java.lang.String r1 = "off"
        L31:
            java.util.HashMap r4 = (java.util.HashMap) r4
            java.lang.String r0 = "reminder_type"
            r4.put(r0, r1)
            java.lang.Object r2 = r2.LIZ()
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L7a
            int r0 = r2.intValue()
            if (r0 != r3) goto L4e
            java.lang.String r1 = "close"
        L48:
            java.lang.String r0 = "reminder_selection"
            r4.put(r0, r1)
        L4d:
            return
        L4e:
            int r1 = r2.intValue()
            r0 = 20
            if (r1 != r0) goto L59
            java.lang.String r1 = "follow"
            goto L48
        L59:
            int r1 = r2.intValue()
            r0 = 21
            if (r1 != r0) goto L64
            java.lang.String r1 = "fans_club"
            goto L48
        L64:
            int r1 = r2.intValue()
            r0 = 22
            if (r1 != r0) goto L6f
            java.lang.String r1 = "fans"
            goto L48
        L6f:
            int r1 = r2.intValue()
            r0 = 23
            if (r1 != r0) goto L7a
            java.lang.String r1 = "all"
            goto L48
        L7a:
            java.lang.String r1 = ""
            goto L48
        L7d:
            java.lang.String r1 = "on"
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LLI(java.lang.Integer, java.util.Map):void");
    }

    public static void LLIILII(String anchorId, boolean z) {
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
        LJZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_associated_apply_entry", map, IRoom.class, C274780Aj3.class);
    }

    @JvmStatic
    public static final void LLIL(String connectionType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        HashMap map = new HashMap();
        map.put("connection_type", connectionType);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("is_open", str);
        map.put("_param_live_platfom", "live");
        map.put("event_belong", "live");
        map.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
        LJLZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_admin_authorization_switch_use", map, C274780Aj3.class, IRoom.class);
    }

    public static void LJLIIIL(Map logMap, boolean z) {
        IMiddlewarePageFilter iMiddlewarePageFilter;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String lowerCase = null;
        if ((filter instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter = (IMiddlewarePageFilter) filter) != null) {
            String autoLinkMicFromUid = iMiddlewarePageFilter.getAutoLinkMicFromUid();
            boolean z2 = false;
            if (autoLinkMicFromUid != null && autoLinkMicFromUid.length() != 0) {
                logMap.put("from_user_id", autoLinkMicFromUid);
            } else {
                autoLinkMicFromUid = null;
            }
            String autoLinkMicFromType = iMiddlewarePageFilter.getAutoLinkMicFromType();
            if (autoLinkMicFromType != null && autoLinkMicFromType.length() != 0) {
                logMap.put("from_user_type", autoLinkMicFromType);
            }
            String distributeSource = iMiddlewarePageFilter.getDistributeSource();
            if (distributeSource != null && distributeSource.length() != 0) {
                logMap.put("distribute_source", distributeSource);
            }
            if (z) {
                String autoLinkMic = iMiddlewarePageFilter.getAutoLinkMic();
                if (autoLinkMic == null || autoLinkMic.length() == 0) {
                    z2 = true;
                }
                if (z2) {
                    logMap.put("invite_type", "in_room");
                } else {
                    logMap.put("invite_type", "out_room");
                }
            }
            if (autoLinkMicFromUid != null) {
                String autoLinkMic2 = iMiddlewarePageFilter.getAutoLinkMic();
                if (autoLinkMic2 != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    lowerCase = autoLinkMic2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                if (Intrinsics.areEqual(lowerCase, "true")) {
                    logMap.put("request_page", "link_user_invite");
                    logMap.put("connect_type", "invite_mutual");
                    logMap.put("guest_connection_type", "live_chat");
                }
            }
        }
    }

    @JvmStatic
    public static final void LJLJL(int i, Map<String, String> logMap) {
        Integer numValueOf;
        IRoom value;
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value2;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (value2 = interfaceC1162204ZtZk1.getValue()) != null) {
            numValueOf = Integer.valueOf(value2.getEnlargeGuestType());
        } else {
            numValueOf = null;
        }
        int iOrdinal = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
            return;
        }
        int iOrdinal2 = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Single.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal2) {
            if (i != 0) {
                return;
            }
        } else {
            int iOrdinal3 = EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double.ordinal();
            if (numValueOf == null || numValueOf.intValue() != iOrdinal3) {
                return;
            }
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
                if (LinkPanelUtilKt.LIZLLL() != 26) {
                    return;
                }
                if (i != 0 && i != 1) {
                    return;
                }
            } else if (i != 0 && i != 1) {
                return;
            }
        }
        ((HashMap) logMap).put("is_enlarge", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJJLIIIJILLIZJL(IVoiceLiveTheme iVoiceLiveTheme, int i) {
        boolean z;
        String string;
        String imageUri;
        Integer numValueOf;
        IRoom value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iVoiceLiveTheme != null && iVoiceLiveTheme.isUgcImage()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            string = "0";
        } else if (iVoiceLiveTheme == null || (string = Long.valueOf(iVoiceLiveTheme.getId()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("template_id", string);
        if (iVoiceLiveTheme == null || (imageUri = iVoiceLiveTheme.getImageUri()) == null) {
            imageUri = "";
        }
        linkedHashMap.put("pic_uri", imageUri);
        Long lValueOf = null;
        if (iVoiceLiveTheme != null) {
            numValueOf = Integer.valueOf(iVoiceLiveTheme.getFormatType());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                str = "static";
            } else if (numValueOf.intValue() == 2) {
                str = "dynamic";
            }
        }
        linkedHashMap.put("pic_type", str);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 100) {
                                linkedHashMap.put("live_type", "voice_live");
                                linkedHashMap.put("function_type", "chorus");
                                linkedHashMap.put("function_type2", "chorus");
                            }
                        } else {
                            linkedHashMap.put("live_type", "voice_live");
                            linkedHashMap.put("function_type", "live");
                            linkedHashMap.put("function_type2", "radio");
                        }
                    } else {
                        linkedHashMap.put("live_type", "video_live");
                        linkedHashMap.put("function_type", "ktv");
                        linkedHashMap.put("function_type2", LJIIIIZZ);
                    }
                } else {
                    linkedHashMap.put("live_type", "video_live");
                    linkedHashMap.put("function_type", "radio");
                    linkedHashMap.put("function_type2", LJIIIIZZ);
                }
            } else {
                linkedHashMap.put("live_type", "voice_live");
                linkedHashMap.put("function_type", "radio");
                linkedHashMap.put("function_type2", "radio");
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                if (LinkMicPlayMode.isEqualOnVoice(value)) {
                    linkedHashMap.put("function_type", "party");
                    linkedHashMap.put("function_type2", "party");
                }
            }
        } else {
            linkedHashMap.put("live_type", "voice_live");
            linkedHashMap.put("function_type", "ktv");
            linkedHashMap.put("function_type2", "radio");
        }
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        linkedHashMap.put("function_type2", LJIIIIZZ);
        if (iVoiceLiveTheme != null) {
            lValueOf = Long.valueOf(iVoiceLiveTheme.getId());
        }
        linkedHashMap.put("template_id", String.valueOf(lValueOf));
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_theme_show", linkedHashMap, IRoom.class, C274780Aj3.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logThemeShow:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(linkedHashMap.entrySet(), null, null, null, 0, null, null, 63, null));
        ALogger.d("TalkRoomLogUtils", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJLJJI(Map<String, String> logMap, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (num != null && num.intValue() == 9 && z) {
            logMap.put("guest_connection_type", "live_song");
        } else {
            logMap.put("guest_connection_type", "live_chat");
        }
    }

    @JvmStatic
    public static final void LJLIIL(Integer num, Integer num2, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (!C0Q6W.LJLJLLL() && num != null && num.intValue() != 0) {
            String strLJIILJJIL = LJIILJJIL(num, num2, null);
            if (strLJIILJJIL == null) {
                strLJIILJJIL = "";
            }
            logMap.put("function_type", strLJIILJJIL);
        } else {
            logMap.put("function_type", LJIIIIZZ);
        }
        logMap.put("function_type2", LJIIIIZZ);
    }

    public static void LJZI(int i, int i2, HashMap map) {
        int i3;
        String strValueOf;
        C306950Btq c306950Btq = C306940Btp.LIZIZ;
        int i4 = c306950Btq.LJII;
        int i5 = c306950Btq.LJIIIIZZ;
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                i3 = 0;
                strValueOf = String.valueOf(i3);
                map.put("pay_price", strValueOf);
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
        map.put("pay_price", strValueOf);
    }

    @JvmStatic
    public static final void LJIIJ(String requestPage, boolean z, boolean z2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "anchor";
        } else if (C310370BzM.LIZ()) {
            str = "pre_link";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        linkedHashMap.put("user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("request_page", requestPage);
        if (z2) {
            str2 = "self";
        } else {
            str2 = "others";
        }
        linkedHashMap.put("interact_type", str2);
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJLJLLL(currentScene, linkedHashMap);
        LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        LJLZ(linkedHashMap);
        LJLLLLLL(Integer.valueOf(currentScene), linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_chat_emoji_panel_show", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    @JvmStatic
    public static final void LJJJIL(String str, String str2, String str3) {
        if (LJIJI <= 0) {
            return;
        }
        HashMap map = new HashMap();
        LJJZZI(map);
        LJLJLLL(LJIILL(), map);
        if (str != null) {
            map.put("function_type", str);
            map.put("function_type2", str);
        } else {
            LJLIIL(Integer.valueOf(LJIILL()), null, map);
        }
        if (str2 != null) {
            map.put("layout_type", str2);
        }
        if (str3 != null) {
            map.put("enlarge_show_type", str3);
        }
        map.put("duration", String.valueOf((System.currentTimeMillis() - LJIJI) / 1000));
        LJIJI = 0L;
        MiddlewareLiveLogger.inst().sendLog("livesdk_voice_room_layout_watch_duration", map, IRoom.class, C274780Aj3.class);
    }

    @JvmStatic
    public static final void LJJJJI(String str, String str2, String str3) {
        HashMap map = new HashMap();
        LJJZZI(map);
        LJLJLLL(LJIILL(), map);
        if (str != null) {
            map.put("function_type", str);
        } else {
            LJLIIL(Integer.valueOf(LJIILL()), null, map);
        }
        if (str2 != null) {
            map.put("layout_type", str2);
        }
        if (str3 != null) {
            map.put("enlarge_show_type", str3);
        }
        LJIJI = System.currentTimeMillis();
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_room_layout_show", map, IRoom.class, C274780Aj3.class);
    }

    @JvmStatic
    public static final void LJJJJL(int i, long j, long j2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (i == 0) {
            i = currentScene;
        }
        LJLIIL(Integer.valueOf(i), null, linkedHashMap);
        LJLJLLL(currentScene, linkedHashMap);
        linkedHashMap.put("total_apply_cnt", String.valueOf(j));
        linkedHashMap.put("total_link_cnt", String.valueOf(j2));
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_link_data_collection", linkedHashMap, IRoom.class);
    }

    @JvmStatic
    public static final void LJJLIIIJJI(boolean z, boolean z2, boolean z3) {
        Object obj;
        Object obj2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJLJLLL(LJIILL(), linkedHashMap);
        LJLIIL(Integer.valueOf(LJIILL()), null, linkedHashMap);
        if (z) {
            LLFF(linkedHashMap);
        }
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_guest_apply_allowed", obj);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_fans_only", obj2);
        if (!z3) {
            str = "0";
        }
        linkedHashMap.put("is_invite_only", str);
        linkedHashMap.put("request_page", "audience_link_setting");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_link_setting_change_success", linkedHashMap, IRoom.class);
    }

    @JvmStatic
    public static final void LJJLIIIJJIZ(int i, String requestPage, String source) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJLJLLL(LJIILL(), linkedHashMap);
        LJLIIL(Integer.valueOf(LJIILL()), null, linkedHashMap);
        LLFF(linkedHashMap);
        linkedHashMap.put("playmode_type", String.valueOf(i));
        linkedHashMap.put("request_page", requestPage);
        linkedHashMap.put("source", source);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_function_interact_playmode_panel_item_click", linkedHashMap, IRoom.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZLLL(long j, String userId, String userType) {
        String str;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(userType, "userType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        userId.toString();
        linkedHashMap.put("user_id", userId);
        linkedHashMap.put("user_type", userType);
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJLJLLL(currentScene, linkedHashMap);
        LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        LJLZ(linkedHashMap);
        LLFF(linkedHashMap);
        LJL(linkedHashMap);
        linkedHashMap.put("user_cnt", String.valueOf(C309430Bxq.LJJJI()));
        C306580BtF.k.getClass();
        if (C306570BtE.LJ()) {
            linkedHashMap.put("game_name", "bomb");
        }
        LLIIIJ(userId, linkedHashMap);
        if (j > 0) {
            linkedHashMap.put("tag_type", String.valueOf(j));
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_user_guest", str);
        linkedHashMap.put("act_user_type", LJJI());
        MiddlewareLiveLogger.inst().sendLog("livesdk_seat_head_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static void LJI(String applicantId, String interruptType, List list) {
        boolean z;
        Intrinsics.checkNotNullParameter(applicantId, "applicantId");
        Intrinsics.checkNotNullParameter(interruptType, "interruptType");
        HashMap map = new HashMap();
        applicantId.toString();
        map.put("applicant_id", applicantId);
        map.put("interrupt_type", interruptType);
        map.put("user_type", LJIJJ());
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJLIIL(Integer.valueOf(currentScene), null, map);
        LJLJLLL(currentScene, map);
        Integer numValueOf = Integer.valueOf(currentScene);
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        LJLJJI(map, numValueOf, !z);
        if (currentScene != 0 && list != null && !list.isEmpty()) {
            LLFZ(list, map);
        }
        LJLZ(map);
        LJLLLLLL(Integer.valueOf(currentScene), map);
        LJLJLJ(map);
        C310350BzK c310350BzK = LIZJ;
        if (c310350BzK.LIZ == 26) {
            if (c310350BzK.LIZJ.contains(applicantId)) {
                map.put("is_enlarge_seat", ProfileManager.VERSION);
            } else {
                map.put("is_enlarge_seat", "0");
            }
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_interrupt", map, C274780Aj3.class, IRoom.class);
    }

    @JvmStatic
    public static final String LJIILJJIL(Integer num, Integer num2, Integer num3) {
        IRoom value;
        if (num != null) {
            num.intValue();
            if (num.intValue() == 5) {
                if (num2 != null && num2.intValue() != 0) {
                    if (num2.intValue() == 22 || (num3 != null && num3.intValue() == 22)) {
                        return "party";
                    }
                } else {
                    InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                    if (room != null && (value = room.getValue()) != null && LinkMicPlayMode.isEqualOnVoice(value)) {
                        return "party";
                    }
                }
                return "radio";
            }
            boolean z = true;
            if (num.intValue() == 8) {
                if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudienceGuestCache()) {
                    z = false;
                }
                if ((num2 == null || num2.intValue() == 7) && z) {
                    return "new_audience";
                }
            } else {
                if (num.intValue() == 9) {
                    if (num2 != null && num2.intValue() == 61) {
                        return "chorus";
                    }
                    return "ktv";
                }
                if (num.intValue() == 10) {
                    return "watch";
                }
                if (num.intValue() != 4) {
                    if (num.intValue() == 1) {
                        boolean zDynamicFromAudience = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience();
                        if ((num2 == null || num2.intValue() == 7) && zDynamicFromAudience) {
                            return "new_audience";
                        }
                    } else if (num.intValue() == 12 || num.intValue() == 16) {
                        return "party";
                    }
                }
                return "audience";
            }
            return "radio";
        }
        return null;
    }

    @JvmStatic
    public static final void LJJIFFI(String requestPage, List list, String targetUid) {
        boolean z;
        String str;
        IRoom value;
        String str2;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", requestPage);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJLJLLL(currentScene, linkedHashMap);
        String ownerUserIdString = null;
        LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        LJLZ(linkedHashMap);
        LLFF(linkedHashMap);
        Integer numValueOf = Integer.valueOf(currentScene);
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        LJLJJI(linkedHashMap, numValueOf, !z);
        if (currentScene != 0 && list != null && !list.isEmpty()) {
            LLFZ(list, linkedHashMap);
        }
        linkedHashMap.put("user_type", LJIJJ());
        int iLIZ = C310720Bzv.LIZ();
        if (iLIZ != 1) {
            if (iLIZ == 2) {
                if (LiveInfraPluginProperties.CHATROOM_DISTRIBUTE_RANGE.LIZ().getValue() != ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue()) {
                    str2 = "on";
                } else {
                    str2 = "off";
                }
                linkedHashMap.put("link_distribute_switch_type", str2);
            }
        } else {
            LJL(linkedHashMap);
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(targetUid)) {
            LLIIIJ(targetUid, linkedHashMap);
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            if (Intrinsics.areEqual(targetUid, ownerUserIdString)) {
                str = "anchor";
            } else {
                str = "guest";
            }
            linkedHashMap.put("mute_user_type", str);
        }
        linkedHashMap.put("user_id", C307660Buz.LIZJ());
        linkedHashMap.put("to_user_id", targetUid);
        LJLLLLLL(Integer.valueOf(currentScene), linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_mute_cancel", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static void LJJJJLL(String targetUserId, String enlargeType, boolean z) {
        String str;
        String str2;
        IRoom value;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(enlargeType, "enlargeType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJLJLLL(LJIILL(), linkedHashMap);
        String ownerUserIdString = null;
        LJLIIL(Integer.valueOf(LJIILL()), null, linkedHashMap);
        LLFF(linkedHashMap);
        linkedHashMap.put("current_enlarge_user_type", LJIILIIL(Integer.valueOf(LIZJ.LIZ)));
        String str3 = "anchor";
        if (z) {
            str = "anchor";
        } else {
            str = "admin";
        }
        linkedHashMap.put("user_type", str);
        targetUserId.toString();
        linkedHashMap.put("enlarge_user_id", targetUserId);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        }
        if (!Intrinsics.areEqual(ownerUserIdString, targetUserId)) {
            str3 = "guest";
        }
        linkedHashMap.put("enlarge_user_type", str3);
        linkedHashMap.put("enlarge_type", enlargeType);
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 28) {
            str2 = "avatar";
        } else {
            str2 = "classic";
        }
        linkedHashMap.put("play_layout", str2);
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_anchor_enlarge_guest_invite", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    public static void LJJLIIIJLJLI(IRoom iRoom, long j, long j2) {
        List<Long> playModes;
        String functionType2;
        if (iRoom == null) {
            ALogger.e("TalkRoomLogUtils", "logVoiceRoomShowV2 error, room is null!");
            return;
        }
        HashMap map = new HashMap();
        String liveTypeForLog = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLiveTypeForLog();
        if (liveTypeForLog != null && liveTypeForLog.length() != 0) {
            map.put("live_type", liveTypeForLog);
        }
        ILinkerDetail linkerDetail = iRoom.getLinkerDetail();
        if (linkerDetail != null && (functionType2 = linkerDetail.getFunctionType2()) != null) {
            map.put("function_type", functionType2);
            map.put("function_type2", functionType2);
        }
        map.put("play_mode", C297540Bef.LIZJ(iRoom));
        ILinkerDetail linkerDetail2 = iRoom.getLinkerDetail();
        if (linkerDetail2 != null) {
            String strLJIIIIZZ = C297540Bef.LJIIIIZZ(Integer.valueOf(linkerDetail2.getUiLayout()));
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            map.put("layout_type", strLJIIIIZZ);
        }
        ILinkerDetail linkerDetail3 = iRoom.getLinkerDetail();
        if (linkerDetail3 != null && (playModes = linkerDetail3.getPlayModes()) != null) {
            LLD(Boolean.valueOf(LinkMicPlayMode.haveDynamicLayoutPlayModeLong(playModes)), map);
        }
        LJL(map);
        map.put("chatroom_visible_duration", String.valueOf(Math.max(0L, j - j2)));
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voice_room_show_v2", map, IRoom.class, C274780Aj3.class);
    }

    @JvmStatic
    public static final void LJLLL(String str, Map logMap, boolean z) {
        String matchType;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter != null && (filter instanceof IMiddlewarePageFilter) && ((matchType = ((IMiddlewarePageFilter) filter).getMatchType()) == null || matchType.length() == 0)) || !TextUtils.equals(String.valueOf(105), str)) {
            return;
        }
        String str2 = "";
        if (z) {
            String str3 = C302880BnH.LIZ.get("age");
            if (str3 == null) {
                str3 = "";
            }
            HashMap map = (HashMap) logMap;
            map.put("age_tag", str3);
            String str4 = C302880BnH.LIZ.get("gender");
            if (str4 == null) {
                str4 = "";
            }
            map.put("gender_tag", str4);
            String str5 = C302880BnH.LIZ.get("location");
            if (str5 == null) {
                str5 = "";
            }
            map.put("location_tag", str5);
            String str6 = C302880BnH.LIZ.get("challenge");
            if (str6 != null) {
                str2 = str6;
            }
            map.put("challenge_tag", str2);
            map.put("link_cnt_tag", String.valueOf(C302880BnH.LIZJ));
            return;
        }
        String str7 = C302880BnH.LIZIZ.get("age");
        if (str7 == null) {
            str7 = "";
        }
        HashMap map2 = (HashMap) logMap;
        map2.put("age_tag", str7);
        String str8 = C302880BnH.LIZIZ.get("gender");
        if (str8 == null) {
            str8 = "";
        }
        map2.put("gender_tag", str8);
        String str9 = C302880BnH.LIZIZ.get("location");
        if (str9 == null) {
            str9 = "";
        }
        map2.put("location_tag", str9);
        String str10 = C302880BnH.LIZIZ.get("challenge");
        if (str10 != null) {
            str2 = str10;
        }
        map2.put("challenge_tag", str2);
        map2.put("link_cnt_tag", String.valueOf(C302880BnH.LIZLLL));
    }

    public static void LJJIJLIJ(Integer num, Map map, int i) {
        int iIntValue;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        Boolean boolValueOf = null;
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        HashMap map2 = new HashMap();
        LJJZZI(map2);
        LJLJLLL(LJIILL(), map2);
        LJLIIL(Integer.valueOf(LJIILL()), null, map2);
        String str = LJ;
        if (str != null) {
            map2.put("source", str);
        }
        Map<Integer, String> map3 = LJII;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        String str2 = LJ;
        if (str2 == null) {
            str2 = "";
        }
        map3.put(numValueOf, str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        map2.put("is_link_room", LJIILLIIL);
        InterfaceC308310Bw2 interfaceC308310Bw2LinkRoomFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).linkRoomFightService();
        if (interfaceC308310Bw2LinkRoomFightService != null) {
            boolValueOf = Boolean.valueOf(interfaceC308310Bw2LinkRoomFightService.LLLLIL());
        }
        InterfaceC308310Bw2 interfaceC308310Bw2LinkRoomFightService2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).linkRoomFightService();
        if (interfaceC308310Bw2LinkRoomFightService2 != null) {
            interfaceC308310Bw2LinkRoomFightService2.LLIIL();
        }
        ALogger.i("livesdk_anchor_playmode_open_success", "scene:" + C309430Bxq.LJ() + ",showing:" + boolValueOf + ",isLinkRoomOpen:" + LJIILLIIL);
        C308540BwP.LIZIZ(map2, false);
        if (num != null) {
            map2.put("play_mode", C297540Bef.LJIIIZ(num.intValue()));
            LJIIZILJ.put(num, Long.valueOf(System.currentTimeMillis()));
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
            if (LJJZ(iIntValue2)) {
                map2.put("play_mode", C297540Bef.LJIIIZ(iIntValue2));
                LJIIZILJ.put(Integer.valueOf(iIntValue2), Long.valueOf(System.currentTimeMillis()));
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_open_success", map2, IRoom.class, C274780Aj3.class);
            }
        }
    }

    @JvmStatic
    public static final void LJJIJIL(String str, String str2, String closeType, String str3) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        if (LJIILL <= 0) {
            return;
        }
        HashMap map = new HashMap();
        LJJZZI(map);
        LJLJLLL(LJIILL(), map);
        if (str != null) {
            map.put("function_type", str);
            map.put("function_type2", str);
        } else {
            LJLIIL(Integer.valueOf(LJIILL()), null, map);
        }
        if (str2 != null) {
            map.put("layout_type", str2);
        }
        map.put("close_type", closeType);
        if (str3 != null) {
            map.put("enlarge_show_type", str3);
        }
        String str4 = LJ;
        if (str4 != null) {
            map.put("source", str4);
        }
        map.put("duration", String.valueOf((System.currentTimeMillis() - LJIILL) / 1000));
        LJIILL = 0L;
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_layout_type_over", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJIIIIZZ(ITalkRoomDynamicEmojiFlex emoji, String requestPage, boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "anchor";
        } else if (C310370BzM.LIZ()) {
            str = "pre_link";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        linkedHashMap.put("user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("request_page", requestPage);
        if (emoji.isRandomEmoji()) {
            str2 = "random";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        linkedHashMap.put("emoji_type", str2);
        linkedHashMap.put("emoji_id", String.valueOf(emoji.getEmojiId()));
        linkedHashMap.put("emoji_name", emoji.getEmojiName());
        linkedHashMap.put("emoji_status", String.valueOf(emoji.getEmojiStatus()));
        if (z2) {
            str3 = "self";
        } else {
            str3 = "others";
        }
        linkedHashMap.put("interact_type", str3);
        if (emoji.isDigitAvatarEmoji()) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        linkedHashMap.put("is_avatar_emoji", str4);
        MiddlewareLiveLogger.inst().sendLog("livesdk_chat_emoji_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    @JvmStatic
    public static final void LJJII(Integer num, String requestPage, String targetUid, List list) {
        boolean z;
        String str;
        String str2;
        IRoom value;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", requestPage);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJLJLLL(currentScene, linkedHashMap);
        String ownerUserIdString = null;
        LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        LLFF(linkedHashMap);
        Integer numValueOf = Integer.valueOf(currentScene);
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        LJLJJI(linkedHashMap, numValueOf, !z);
        if (currentScene != 0 && list != null && !list.isEmpty()) {
            LLFZ(list, linkedHashMap);
        }
        linkedHashMap.put("user_type", LJIJJ());
        if (num != null) {
            linkedHashMap.put("link_cnt", String.valueOf(num.intValue()));
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(targetUid)) {
            LLIIIJ(targetUid, linkedHashMap);
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            if (Intrinsics.areEqual(targetUid, ownerUserIdString)) {
                str2 = "anchor";
            } else {
                str2 = "guest";
            }
            linkedHashMap.put("mute_user_type", str2);
        }
        linkedHashMap.put("user_id", C307660Buz.LIZJ());
        linkedHashMap.put("to_user_id", targetUid);
        LJLZ(linkedHashMap);
        int iLIZ = C310720Bzv.LIZ();
        if (iLIZ != 1) {
            if (iLIZ == 2) {
                if (LiveInfraPluginProperties.CHATROOM_DISTRIBUTE_RANGE.LIZ().getValue() != ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue()) {
                    str = "on";
                } else {
                    str = "off";
                }
                linkedHashMap.put("link_distribute_switch_type", str);
            }
        } else {
            LJL(linkedHashMap);
        }
        LJLLLLLL(Integer.valueOf(currentScene), linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_mute", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    @JvmStatic
    public static final void LJJIIJ(int i, String inviteType, String inviteeId, String requestPage) {
        Object obj;
        CopyOnWriteArrayList<LinkmicPositionItem> copyOnWriteArrayList;
        LinkmicPositionItem next;
        Intrinsics.checkNotNullParameter(inviteType, "inviteType");
        Intrinsics.checkNotNullParameter(inviteeId, "inviteeId");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        map.put("invite_type", inviteType);
        inviteeId.toString();
        map.put("invitee_id", inviteeId);
        map.put("request_page", requestPage);
        boolean zBooleanValue = C0C07.LLJJIJIIJIL.LIZ().booleanValue();
        String str = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_invite_only", obj);
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenterV2 != null && (copyOnWriteArrayList = linkUserInfoCenterV2.g) != null) {
            Iterator<LinkmicPositionItem> it = copyOnWriteArrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((int) next.getPosition()) == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LinkmicPositionItem linkmicPositionItem = next;
            if (linkmicPositionItem != null) {
                if (linkmicPositionItem.getStatus() != LinkmicPositionItem.LinkmicPositionStatus.LOCKED.ordinal()) {
                    str = "0";
                }
                map.put("is_lock", str);
            }
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJLIIL(Integer.valueOf(currentScene), null, map);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map.put("function_type2", "new_audience");
        }
        LJLJLLL(currentScene, map);
        LJLZ(map);
        LLFF(map);
        map.put("play_mode", C297540Bef.LIZIZ());
        LJLLLLLL(Integer.valueOf(currentScene), map);
        LJLJLJ(map);
        LJZ(map);
        C297540Bef.LJIIIIZZ(Integer.valueOf(LinkPanelUtilKt.LIZLLL()));
        LJLJJLL(i, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_invite", map, C274780Aj3.class, IRoom.class);
    }

    public static void LJIIIZ(ITalkRoomDynamicEmojiFlex emoji, String requestPage, boolean z, boolean z2) {
        Object ownerId;
        String str;
        String str2;
        String str3;
        InterfaceC1162204Zt<ILinkMicTeamFightInfo> interfaceC1162204ZtZk1;
        ILinkMicTeamFightInfo value;
        TeamFightTeamInfo teamFightTeamInfoLIZ;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkRoomFightContext.i.getClass();
        String str4 = "0";
        if (C308710Bwg.LIZLLL()) {
            LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
            if (linkRoomFightContextLIZ == null || (interfaceC1162204ZtZk1 = linkRoomFightContextLIZ.Zk1()) == null || (value = interfaceC1162204ZtZk1.getValue()) == null || (teamFightTeamInfoLIZ = C308510BwM.LIZ(value)) == null || (ownerId = TeamFightTeamInfoKt.getOwnerId(teamFightTeamInfoLIZ)) == null) {
                ownerId = "0";
            }
        } else {
            ownerId = 0L;
        }
        if (z) {
            str = "anchor";
        } else if (C310370BzM.LIZ()) {
            str = "pre_link";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        linkedHashMap.put("user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("request_page", requestPage);
        LJLZ(linkedHashMap);
        String str5 = "random";
        if (emoji.isRandomEmoji()) {
            str2 = "random";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        linkedHashMap.put("emoji_type", str2);
        linkedHashMap.put("emoji_id", String.valueOf(emoji.getEmojiId()));
        linkedHashMap.put("emoji_name", emoji.getEmojiName());
        linkedHashMap.put("emoji_status", String.valueOf(emoji.getEmojiStatus()));
        EmojiCustomizedRandomResource customizedRandomResource = emoji.getCustomizedRandomResource();
        if (customizedRandomResource != null && customizedRandomResource.isRandomEmoji()) {
            if (emoji.getDisable()) {
                str5 = "unavailable";
            } else if (customizedRandomResource.getStatus() == 1) {
                str5 = "public";
            }
            linkedHashMap.put("random_emoji_status", str5);
        }
        if (z2) {
            str3 = "self";
        } else {
            str3 = "others";
        }
        linkedHashMap.put("interact_type", str3);
        if (emoji.isDigitAvatarEmoji()) {
            str4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_avatar_emoji", str4);
        if (!Intrinsics.areEqual(ownerId, (Object) 0L)) {
            linkedHashMap.put("to_anchor_id", ownerId.toString());
        }
        if (C308710Bwg.LIZLLL()) {
            linkedHashMap.put("play_stage", LJIJI());
        } else {
            TeamFightContext.j.getClass();
            if (C306630BtK.LJIIIIZZ() || C306630BtK.LJII()) {
                linkedHashMap.put("play_stage", LJJ());
            }
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_chat_emoji_show", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    @JvmStatic
    public static final void LLIIZ(int i, int i2, Integer num, Integer num2) {
        Integer numValueOf;
        Object obj;
        int i3;
        LinkmicPositionItem next;
        int i4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("original_seat", String.valueOf(i));
        linkedHashMap.put("switch_seat", String.valueOf(i2));
        linkedHashMap.put("guest_connection_type", "live_chat");
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LinkmicPositionItem linkmicPositionItem = null;
        LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        LJLZ(linkedHashMap);
        LJLJLLL(currentScene, linkedHashMap);
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenterV2 != null) {
            numValueOf = Integer.valueOf(linkUserInfoCenterV2.LJI());
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("seat_num", String.valueOf(numValueOf));
        String str = "";
        if (linkUserInfoCenterV2 != null) {
            CopyOnWriteArrayList<LinkmicPositionItem> copyOnWriteArrayList = linkUserInfoCenterV2.g;
            if (copyOnWriteArrayList != null) {
                Iterator<LinkmicPositionItem> it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        int position = (int) next.getPosition();
                        if (C309430Bxq.LJIIZILJ()) {
                            i4 = i - 1;
                        } else {
                            i4 = i;
                        }
                        if (position == i4) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                LinkmicPositionItem linkmicPositionItem2 = next;
                if (linkmicPositionItem2 != null) {
                    String activeName = linkmicPositionItem2.getActiveName();
                    if (activeName == null) {
                        activeName = "";
                    }
                    linkedHashMap.put("seat_name_before", activeName);
                }
            }
            CopyOnWriteArrayList<LinkmicPositionItem> copyOnWriteArrayList2 = linkUserInfoCenterV2.g;
            if (copyOnWriteArrayList2 != null) {
                Iterator<LinkmicPositionItem> it2 = copyOnWriteArrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    LinkmicPositionItem next2 = it2.next();
                    int position2 = (int) next2.getPosition();
                    if (C309430Bxq.LJIIZILJ()) {
                        i3 = i2 - 1;
                    } else {
                        i3 = i2;
                    }
                    if (position2 == i3) {
                        linkmicPositionItem = next2;
                        break;
                    }
                }
                LinkmicPositionItem linkmicPositionItem3 = linkmicPositionItem;
                if (linkmicPositionItem3 != null) {
                    String activeName2 = linkmicPositionItem3.getActiveName();
                    if (activeName2 != null) {
                        str = activeName2;
                    }
                    linkedHashMap.put("seat_name_after", str);
                }
            }
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJIIIIZZ()) {
            String str2 = "red";
            if (num != null && num.intValue() == 1) {
                obj = "red";
            } else {
                obj = "blue";
            }
            linkedHashMap.put("grouppk_origin_group", obj);
            if (num2 == null || num2.intValue() != 1) {
                str2 = "blue";
            }
            linkedHashMap.put("grouppk_switch_group", str2);
            C308500BwL.LJIIJ(linkedHashMap);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_switch_connection_seat", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    @JvmStatic
    public static final void LJJIJIIJI(String str, String str2, String str3, String str4, boolean z) {
        HashMap map = new HashMap();
        LJJZZI(map);
        LJLJLLL(LJIILL(), map);
        if (str != null) {
            map.put("function_type", str);
        } else {
            LJLIIL(Integer.valueOf(LJIILL()), null, map);
        }
        if (str2 != null) {
            map.put("layout_type", str2);
        }
        if (str3 != null) {
            map.put("source", str3);
        } else {
            String str5 = LJ;
            if (str5 != null) {
                map.put("source", str5);
            }
        }
        if (z) {
            map.put("source", "null");
        }
        if (str4 != null) {
            map.put("enlarge_show_type", str4);
        }
        String str6 = LJIILJJIL;
        if (str6 != null) {
            map.put("enlarge_user_id", str6);
            LJIILJJIL = null;
        }
        LJIILL = System.currentTimeMillis();
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_layout_type_open_success", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJJJI(String str, Integer num, Map map, boolean z, int i) {
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        if ((i & 2) != 0) {
            str = null;
        }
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
        LJJZZI(map2);
        LJLJLLL(LJIILL(), map2);
        LJLIIL(Integer.valueOf(LJIILL()), null, map2);
        if (str != null) {
            map2.put("layout_type", str);
        }
        LLIFFJFJJ(map2);
        C308540BwP.LIZIZ(map2, false);
        if (num != null) {
            map2.put("play_mode", C297540Bef.LJIIIZ(num.intValue()));
            LJIJJ.put(num, Long.valueOf(System.currentTimeMillis()));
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
            if (LJJZ(iIntValue)) {
                map2.put("play_mode", C297540Bef.LJIIIZ(iIntValue));
                LJIJJ.put(Integer.valueOf(iIntValue), Long.valueOf(System.currentTimeMillis()));
                if (!z) {
                    MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", map2, IRoom.class, C274780Aj3.class);
                }
            }
        }
    }

    public static void LJLLJ(Map logMap, int i, String matchType, boolean z, int i2) {
        String matchType2;
        String str = "";
        if ((i2 & 4) != 0) {
            matchType = "";
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(matchType, "matchType");
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter != null && (filter instanceof IMiddlewarePageFilter) && (((matchType2 = ((IMiddlewarePageFilter) filter).getMatchType()) == null || matchType2.length() == 0) && matchType.length() == 0)) || i != 105) {
            return;
        }
        if (z) {
            String str2 = C302880BnH.LIZ.get("age");
            if (str2 == null) {
                str2 = "";
            }
            HashMap map = (HashMap) logMap;
            map.put("age_tag", str2);
            String str3 = C302880BnH.LIZ.get("gender");
            if (str3 == null) {
                str3 = "";
            }
            map.put("gender_tag", str3);
            String str4 = C302880BnH.LIZ.get("location");
            if (str4 == null) {
                str4 = "";
            }
            map.put("location_tag", str4);
            String str5 = C302880BnH.LIZ.get("challenge");
            if (str5 != null) {
                str = str5;
            }
            map.put("challenge_tag", str);
            map.put("link_cnt_tag", String.valueOf(C302880BnH.LIZJ));
            return;
        }
        String str6 = C302880BnH.LIZIZ.get("age");
        if (str6 == null) {
            str6 = "";
        }
        HashMap map2 = (HashMap) logMap;
        map2.put("age_tag", str6);
        String str7 = C302880BnH.LIZIZ.get("gender");
        if (str7 == null) {
            str7 = "";
        }
        map2.put("gender_tag", str7);
        String str8 = C302880BnH.LIZIZ.get("location");
        if (str8 == null) {
            str8 = "";
        }
        map2.put("location_tag", str8);
        String str9 = C302880BnH.LIZIZ.get("challenge");
        if (str9 != null) {
            str = str9;
        }
        map2.put("challenge_tag", str);
        map2.put("link_cnt_tag", String.valueOf(C302880BnH.LIZLLL));
    }

    public static void LJJJ(String str, Integer num, Map map, long j, int i) {
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        if ((i & 2) != 0) {
            str = null;
        }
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
        LJJZZI(map2);
        LJLJLLL(LJIILL(), map2);
        LJLIIL(Integer.valueOf(LJIILL()), null, map2);
        if (str != null) {
            map2.put("layout_type", str);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        C308540BwP.LIZIZ(map2, true);
        if (num != null) {
            map2.put("play_mode", C297540Bef.LJIIIZ(num.intValue()));
            if (j != 0) {
                map2.put("duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
            } else {
                Long l = (Long) ((LinkedHashMap) LJIJJ).get(num);
                if (l == null) {
                    return;
                } else {
                    map2.put("duration", String.valueOf((System.currentTimeMillis() - l.longValue()) / 1000));
                }
            }
            LJIJJ.put(num, null);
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
            if (LJJZ(iIntValue)) {
                map2.put("play_mode", C297540Bef.LJIIIZ(iIntValue));
                if (j != j2) {
                    map2.put("duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
                } else {
                    Long l2 = (Long) ((LinkedHashMap) LJIJJ).get(Integer.valueOf(iIntValue));
                    if (l2 == null) {
                        return;
                    } else {
                        map2.put("duration", String.valueOf((System.currentTimeMillis() - l2.longValue()) / 1000));
                    }
                }
                LJIJJ.put(Integer.valueOf(iIntValue), null);
                MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch_duration", map2, IRoom.class, C274780Aj3.class);
                j2 = 0;
            }
        }
    }

    public static void LJJJZ(boolean z, boolean z2, String fromUid, CPositionBeInvitedDialog.ShowType showType, boolean z3) {
        String str;
        String ownerUserIdString;
        Object obj;
        String str2;
        InterfaceC1702406ep<C0Q26> interfaceC1702406epEl1;
        C0Q26 value;
        Long lK3;
        IRoom value2;
        Intrinsics.checkNotNullParameter(fromUid, "fromUid");
        Intrinsics.checkNotNullParameter(showType, "showType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJLJLLL(LJIILL(), linkedHashMap);
        LJLIIL(Integer.valueOf(LJIILL()), null, linkedHashMap);
        LLFF(linkedHashMap);
        if (z) {
            str = "accept";
        } else if (z2) {
            str = "over_time";
        } else {
            str = "reject";
        }
        linkedHashMap.put("action_type", str);
        C310350BzK c310350BzK = LIZJ;
        linkedHashMap.put("current_enlarge_user_type", LJIILIIL(Integer.valueOf(c310350BzK.LIZ)));
        if (c310350BzK.LIZ == 26) {
            linkedHashMap.put("is_empty_enlarge_seat", LJIJ());
        }
        linkedHashMap.put("seat_num", String.valueOf(C309430Bxq.LJJJ()));
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            ownerUserIdString = value2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        if (Intrinsics.areEqual(strLJJJJZI, ownerUserIdString)) {
            obj = "anchor";
        } else {
            obj = "guest";
        }
        linkedHashMap.put("user_type", obj);
        if (!Intrinsics.areEqual(strLJJJJZI, ownerUserIdString)) {
            strLJJJJZI.toString();
            linkedHashMap.put("enlarge_user_id", strLJJJJZI);
            linkedHashMap.put("enlarge_user_type", "guest");
        } else {
            int i = C310450BzU.LIZ[showType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    fromUid.toString();
                    LJIILJJIL = fromUid;
                    linkedHashMap.put("enlarge_user_id", fromUid);
                    linkedHashMap.put("enlarge_user_type", "guest");
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                strLJJJJZI.toString();
                LJIILJJIL = strLJJJJZI;
                linkedHashMap.put("enlarge_user_id", strLJJJJZI);
                linkedHashMap.put("enlarge_user_type", "anchor");
            }
        }
        linkedHashMap.put("enlarge_open_from", String.valueOf(LJ()));
        if (C309430Bxq.LJ() == 12) {
            LJLI(linkedHashMap);
        }
        if (z3) {
            linkedHashMap.put("is_double", ProfileManager.VERSION);
        }
        if (LJJIIJZLJL(null)) {
            linkedHashMap.put("is_anchor_enlarge", ProfileManager.VERSION);
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 28) {
            str2 = "avatar";
        } else {
            str2 = "classic";
        }
        linkedHashMap.put("play_layout", str2);
        C0PN5.G.getClass();
        C0PN5 c0pn5LIZ = C645310PCs.LIZ();
        if (c0pn5LIZ != null && (interfaceC1702406epEl1 = c0pn5LIZ.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null && (lK3 = value.k3()) != null) {
            linkedHashMap.put("avatar_id", String.valueOf(lK3.longValue()));
        }
        C308540BwP.LIZIZ(linkedHashMap, false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_guest_enlarge_open_success", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        if (r3.intValue() != 0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(java.lang.Integer r3, java.lang.Integer r4, java.lang.Integer r5, java.lang.Integer r6, java.util.List r7, java.util.List r8) {
        /*
            r2 = 1
            if (r3 == 0) goto L23
            int r1 = r3.intValue()
            r0 = 8
            if (r1 != r0) goto L23
            if (r4 == 0) goto L23
            int r1 = r4.intValue()
            r0 = 7
            if (r1 != r0) goto L23
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            boolean r0 = r0.dynamicFromAudienceGuestCache()
            if (r0 == 0) goto L23
            return r2
        L23:
            r1 = 16
            if (r3 == 0) goto L44
            int r0 = r3.intValue()
            if (r0 != r1) goto L44
            if (r5 == 0) goto L46
            int r0 = r5.intValue()
            if (r0 != 0) goto L43
        L35:
            int r0 = r5.intValue()
            if (r0 != r1) goto L46
            if (r3 == 0) goto L46
            int r0 = r3.intValue()
            if (r0 == 0) goto L46
        L43:
            return r2
        L44:
            if (r5 != 0) goto L35
        L46:
            r1 = 4
            if (r4 == 0) goto L4f
            int r0 = r4.intValue()
            if (r0 == r1) goto L57
        L4f:
            if (r6 == 0) goto L58
            int r0 = r6.intValue()
            if (r0 != r1) goto L58
        L57:
            return r2
        L58:
            r1 = 0
            if (r4 == 0) goto L80
            int r0 = r4.intValue()
        L5f:
            boolean r0 = com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout.isNewDynamicEqualWindow(r0)
            if (r0 == 0) goto L82
            if (r6 == 0) goto L7e
            int r0 = r6.intValue()
        L6b:
            boolean r0 = com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout.isNewDynamicEqualWindow(r0)
            if (r0 == 0) goto L82
            boolean r0 = com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode.haveDynamicLayoutPlayMode(r7)
            if (r0 == 0) goto L82
            boolean r0 = com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode.haveDynamicLayoutPlayMode(r8)
            if (r0 == 0) goto L82
            return r2
        L7e:
            r0 = 0
            goto L6b
        L80:
            r0 = 0
            goto L5f
        L82:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJII(java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.util.List, java.util.List):boolean");
    }

    @JvmStatic
    public static final void LJIIJJI(boolean z, String requestPage, int i, ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex, String str, Boolean bool) {
        Object ownerId;
        String str2;
        String str3;
        String str4;
        Object obj;
        Object obj2;
        boolean z2;
        String strValueOf;
        Object obj3;
        ILinkMicTeamFightInfo iLinkMicTeamFightInfoLIZIZ;
        TeamFightTeamInfo teamFightTeamInfoLIZ;
        String userIdString;
        ILinkMicTeamFightInfo iLinkMicTeamFightInfoLIZIZ2;
        TeamFightTeamInfo teamFightTeamInfoLJIIIIZZ;
        Object obj4;
        InterfaceC1162204Zt<ILinkMicTeamFightInfo> interfaceC1162204ZtZk1;
        ILinkMicTeamFightInfo value;
        TeamFightTeamInfo teamFightTeamInfoLJIIIIZZ2;
        String userIdString2;
        InterfaceC1162204Zt<ILinkMicTeamFightInfo> interfaceC1162204ZtZk12;
        ILinkMicTeamFightInfo value2;
        TeamFightTeamInfo teamFightTeamInfoLIZ2;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        if (iTalkRoomDynamicEmojiFlex == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkRoomFightContext.i.getClass();
        String str5 = "0";
        if (C308710Bwg.LIZLLL()) {
            LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
            if (linkRoomFightContextLIZ == null || (interfaceC1162204ZtZk12 = linkRoomFightContextLIZ.Zk1()) == null || (value2 = interfaceC1162204ZtZk12.getValue()) == null || (teamFightTeamInfoLIZ2 = C308510BwM.LIZ(value2)) == null || (ownerId = TeamFightTeamInfoKt.getOwnerId(teamFightTeamInfoLIZ2)) == null) {
                ownerId = "0";
            }
        } else {
            ownerId = 0L;
        }
        String str6 = "guest";
        if (z) {
            str2 = "anchor";
        } else if (!C310370BzM.LIZ()) {
            str2 = "guest";
        } else {
            str2 = "pre_link";
        }
        linkedHashMap.put("user_type", str2);
        linkedHashMap.put("user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("request_page", requestPage);
        LJLJLLL(i, linkedHashMap);
        String userIdString3 = null;
        LJLIIL(Integer.valueOf(i), null, linkedHashMap);
        LJLZ(linkedHashMap);
        String str7 = "random";
        if (iTalkRoomDynamicEmojiFlex.isRandomEmoji()) {
            str3 = "random";
        } else {
            str3 = LiveAudienceAvatarConfig.DEFAULT;
        }
        linkedHashMap.put("emoji_type", str3);
        linkedHashMap.put("emoji_id", String.valueOf(iTalkRoomDynamicEmojiFlex.getEmojiId()));
        String emojiName = iTalkRoomDynamicEmojiFlex.getEmojiName();
        if (emojiName != null) {
            linkedHashMap.put("emoji_name", emojiName);
        }
        EmojiCustomizedRandomResource customizedRandomResource = iTalkRoomDynamicEmojiFlex.getCustomizedRandomResource();
        if (customizedRandomResource != null && customizedRandomResource.isRandomEmoji() && customizedRandomResource.isRandomEmoji()) {
            if (customizedRandomResource.getStatus() != 1) {
                str7 = "public";
            }
            linkedHashMap.put("random_emoji_status", str7);
        }
        if (iTalkRoomDynamicEmojiFlex.isInteractEmoji()) {
            str4 = "others";
        } else {
            str4 = "self";
        }
        linkedHashMap.put("interact_type", str4);
        if (!iTalkRoomDynamicEmojiFlex.isSoundEmoji()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_voice", obj);
        if (str != null) {
            linkedHashMap.put("to_user_id", str);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                str6 = "anchor";
            }
            linkedHashMap.put("to_user_type", str6);
        }
        if (!iTalkRoomDynamicEmojiFlex.isDigitAvatarEmoji()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_avatar_emoji", obj2);
        C0C3O multiDataHolderExternal = ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal();
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
            z2 = true;
            linkedHashMap.put("channel_id", String.valueOf(multiDataHolderExternal.getChannelId()));
            strValueOf = String.valueOf(multiDataHolderExternal.LJJJJLL());
        } else {
            z2 = false;
            strValueOf = "";
        }
        linkedHashMap.put("pk_id", strValueOf);
        if (!z2) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_in_pk", obj3);
        if (C308710Bwg.LIZLLL()) {
            linkedHashMap.put("play_stage", LJIJI());
            LinkRoomFightContext linkRoomFightContextLIZ2 = C308710Bwg.LIZ();
            if (linkRoomFightContextLIZ2 != null && (interfaceC1162204ZtZk1 = linkRoomFightContextLIZ2.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null && (teamFightTeamInfoLJIIIIZZ2 = C308510BwM.LJIIIIZZ(value)) != null) {
                List<ITeamFightPlayer> players = teamFightTeamInfoLJIIIIZZ2.getPlayers();
                if (players != null) {
                    Iterator<T> it = players.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        ITeamFightPlayer iTeamFightPlayer = (ITeamFightPlayer) next;
                        if (iTeamFightPlayer != null) {
                            userIdString2 = iTeamFightPlayer.getUserIdString();
                        } else {
                            userIdString2 = null;
                        }
                        if (Intrinsics.areEqual(userIdString2, str)) {
                            if (next != null) {
                                str5 = ProfileManager.VERSION;
                            }
                        }
                    }
                }
                linkedHashMap.put("is_my_team", str5);
            }
        } else {
            TeamFightContext.j.getClass();
            if (C306630BtK.LJIIIIZZ() || C306630BtK.LJII()) {
                linkedHashMap.put("play_stage", LJJ());
                if (!z && (iLinkMicTeamFightInfoLIZIZ = C306630BtK.LIZIZ()) != null) {
                    if (ILinkMicTeamFightInfoKt.getUserTeamId(iLinkMicTeamFightInfoLIZIZ, C309430Bxq.LJJJJZI()) == 1 && (iLinkMicTeamFightInfoLIZIZ2 = C306630BtK.LIZIZ()) != null && (teamFightTeamInfoLJIIIIZZ = C308510BwM.LJIIIIZZ(iLinkMicTeamFightInfoLIZIZ2)) != null) {
                        List<ITeamFightPlayer> players2 = teamFightTeamInfoLJIIIIZZ.getPlayers();
                        if (players2 == null) {
                            obj4 = "0";
                            linkedHashMap.put("is_my_team", obj4);
                        } else {
                            Iterator<T> it2 = players2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next2 = it2.next();
                                ITeamFightPlayer iTeamFightPlayer2 = (ITeamFightPlayer) next2;
                                if (iTeamFightPlayer2 != null) {
                                    userIdString3 = iTeamFightPlayer2.getUserIdString();
                                }
                                if (Intrinsics.areEqual(userIdString3, str)) {
                                    if (next2 != null) {
                                        obj4 = ProfileManager.VERSION;
                                    }
                                } else {
                                    userIdString3 = null;
                                }
                            }
                            obj4 = "0";
                            linkedHashMap.put("is_my_team", obj4);
                        }
                    }
                    if (ILinkMicTeamFightInfoKt.getUserTeamId(iLinkMicTeamFightInfoLIZIZ, C309430Bxq.LJJJJZI()) == 2) {
                        TeamFightContext.j.getClass();
                        ILinkMicTeamFightInfo iLinkMicTeamFightInfoLIZIZ3 = C306630BtK.LIZIZ();
                        if (iLinkMicTeamFightInfoLIZIZ3 != null && (teamFightTeamInfoLIZ = C308510BwM.LIZ(iLinkMicTeamFightInfoLIZIZ3)) != null) {
                            List<ITeamFightPlayer> players3 = teamFightTeamInfoLIZ.getPlayers();
                            if (players3 != null) {
                                Iterator<T> it3 = players3.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    ITeamFightPlayer iTeamFightPlayer3 = (ITeamFightPlayer) next3;
                                    if (iTeamFightPlayer3 != null) {
                                        userIdString = iTeamFightPlayer3.getUserIdString();
                                    } else {
                                        userIdString = null;
                                    }
                                    if (Intrinsics.areEqual(userIdString, str)) {
                                        if (next3 != null) {
                                            str5 = ProfileManager.VERSION;
                                        }
                                    }
                                }
                            }
                            linkedHashMap.put("is_my_team", str5);
                        }
                    }
                }
            }
        }
        if (!Intrinsics.areEqual(ownerId, (Object) 0L)) {
            linkedHashMap.put("to_anchor_id", ownerId.toString());
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_chat_emoji_send", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static void LJJIL(Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, Map map, int i) {
        int iIntValue;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        int iIntValue2;
        String strLLILII;
        String str3 = str2;
        if ((i & 4) != 0) {
            num = null;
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
            str = null;
        }
        if ((i & 128) != 0) {
            str3 = null;
        }
        if ((i & 256) != 0) {
            map = null;
        }
        HashMap map2 = new HashMap();
        LJJZZI(map2);
        LJLJLLL(LJIILL(), map2);
        LJLIIL(Integer.valueOf(LJIILL()), null, map2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        map2.put("guess_cnt", String.valueOf(num2));
        map2.put("income_cnt", String.valueOf(num3));
        map2.put("user_id", String.valueOf(str));
        if (str3 != null) {
            map2.put("user_type", str3);
        }
        if (num4 != null && (strLLILII = LLILII(num4.intValue())) != null) {
            map2.put("result", strLLILII);
        }
        Map<Integer, String> map3 = LJII;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map3;
        if (!TextUtils.isEmpty((CharSequence) linkedHashMap.get(Integer.valueOf(iIntValue)))) {
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = 0;
            }
            Object obj = linkedHashMap.get(Integer.valueOf(iIntValue2));
            if (obj == null) {
                obj = "";
            }
            map2.put("source", obj);
        }
        map2.put("is_link_room", LJIILLIIL);
        C308540BwP.LIZIZ(map2, true);
        if (num != null) {
            map2.put("play_mode", C297540Bef.LJIIIZ(num.intValue()));
            Map<Integer, Long> map4 = LJIIZILJ;
            Long l = (Long) ((LinkedHashMap) map4).get(num);
            if (l != null) {
                map2.put("duration", String.valueOf((System.currentTimeMillis() - l.longValue()) / 1000));
                map4.put(num, null);
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_over", map2, IRoom.class, C274780Aj3.class);
                return;
            }
            return;
        }
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ == null || (value = interfaceC1702406epLJIJ.getValue()) == null || (interfaceC1162204ZtBl1 = value.bl1()) == null || (value2 = interfaceC1162204ZtBl1.getValue()) == null) {
            return;
        }
        for (Integer num5 : value2) {
            Intrinsics.checkNotNullExpressionValue(num5, "next(...)");
            int iIntValue3 = num5.intValue();
            if (LJJZ(iIntValue3)) {
                map2.put("play_mode", C297540Bef.LJIIIZ(iIntValue3));
                Map<Integer, Long> map5 = LJIIZILJ;
                Long l2 = (Long) ((LinkedHashMap) map5).get(Integer.valueOf(iIntValue3));
                if (l2 == null) {
                    return;
                }
                map2.put("duration", String.valueOf((System.currentTimeMillis() - l2.longValue()) / 1000));
                map5.put(Integer.valueOf(iIntValue3), null);
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_over", map2, IRoom.class, C274780Aj3.class);
            }
        }
    }

    @JvmStatic
    public static final void LJJL(ILeaveChannelResponse iLeaveChannelResponse, IRoom room, String str, int i, boolean z, int i2, boolean z2, List<KtvMusic> list, LinkApplyType linkApplyType, Map<String, String> map) {
        String str2;
        boolean z3;
        String fanTicket;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(room, "room");
        HashMap map2 = new HashMap();
        LJLJLLL(LJIILL(), map2);
        LJJZZI(map2);
        String requestId = room.getRequestId();
        if (requestId != null) {
            map2.put("request_id", requestId);
        }
        map2.put("function_type", LJFF());
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        map2.put("connect_type", str2);
        String str3 = "0";
        if (Intrinsics.areEqual(str, "apply")) {
            String strLJIL = LJIL(i, linkApplyType);
            if (strLJIL != null) {
                map2.put("request_page", strLJIL);
            }
            if (C0C58.LJIIL().LJJIJL == LinkApplyType.MATCH.getValue()) {
                map2.put("request_page", C0C58.LJIIL().LJJIJLIJ.getValue());
            }
            if (z) {
                map2.put("is_approve_needed", "0");
            } else {
                map2.put("is_approve_needed", ProfileManager.VERSION);
            }
        }
        LJLIIIL(map2, false);
        if (i2 != 201) {
            if (i2 == 202) {
                map2.put("break_page", "bottom");
            }
        } else {
            map2.put("break_page", "seat");
        }
        if (iLeaveChannelResponse != null) {
            map2.put("link_duration", String.valueOf(iLeaveChannelResponse.getLink_duration()));
            IUserInfoDuringLinkmic userInfoDuringLinkmic = iLeaveChannelResponse.getUserInfoDuringLinkmic();
            Long lValueOf2 = null;
            if (userInfoDuringLinkmic != null) {
                fanTicket = userInfoDuringLinkmic.getFanTicket();
            } else {
                fanTicket = null;
            }
            map2.put("money", String.valueOf(fanTicket));
            IUserInfoDuringLinkmic userInfoDuringLinkmic2 = iLeaveChannelResponse.getUserInfoDuringLinkmic();
            if (userInfoDuringLinkmic2 != null) {
                lValueOf = Long.valueOf(userInfoDuringLinkmic2.getAddFollowerCount());
            } else {
                lValueOf = null;
            }
            map2.put("new_fans_cnt", String.valueOf(lValueOf));
            IUserInfoDuringLinkmic userInfoDuringLinkmic3 = iLeaveChannelResponse.getUserInfoDuringLinkmic();
            if (userInfoDuringLinkmic3 != null) {
                lValueOf2 = Long.valueOf(userInfoDuringLinkmic3.getScoreBeyond());
            }
            map2.put("win_part", String.valueOf(lValueOf2));
        } else if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        if (z2) {
            str3 = ProfileManager.VERSION;
        }
        map2.put("if_activity_icon", str3);
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        Integer numValueOf = Integer.valueOf(currentScene);
        if (list != null && !list.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        LJLJJI(map2, numValueOf, !z3);
        if (currentScene != 0 && list != null && !list.isEmpty()) {
            LLFZ(list, map2);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_endpage_show", map2, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJJLL(TalkRoomLogUtils talkRoomLogUtils, String applicantId, String passType, List list, String page, boolean z, String fanTicket, String relationship, String topPos, String str, boolean z2, Long l, Map map, int i) {
        boolean z3;
        Object obj;
        String str2;
        boolean z4;
        Map other = map;
        if ((i & 4) != 0) {
            list = null;
        }
        String userLevel = "";
        if ((i & 8) != 0) {
            page = "";
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            fanTicket = "";
        }
        if ((i & 64) != 0) {
            relationship = "";
        }
        if ((i & 128) != 0) {
            topPos = "null";
        }
        if ((i & 256) == 0) {
            userLevel = str;
        }
        if ((i & 1024) != 0) {
            l = null;
        }
        if ((i & 2048) != 0) {
            other = MapsKt__MapsKt.emptyMap();
        }
        talkRoomLogUtils.getClass();
        Intrinsics.checkNotNullParameter(applicantId, "applicantId");
        Intrinsics.checkNotNullParameter(passType, "passType");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(fanTicket, "fanTicket");
        Intrinsics.checkNotNullParameter(relationship, "relationship");
        Intrinsics.checkNotNullParameter(topPos, "topPos");
        Intrinsics.checkNotNullParameter(userLevel, "userLevel");
        Intrinsics.checkNotNullParameter(other, "other");
        HashMap map2 = new HashMap();
        applicantId.toString();
        map2.put("applicant_id", applicantId);
        map2.put("pass_type", passType);
        if (page.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            map2.put("request_page", page);
        }
        String str3 = ProfileManager.VERSION;
        String str4 = "0";
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map2.put("is_application", obj);
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJLIIL(Integer.valueOf(currentScene), null, map2);
        if (!Intrinsics.areEqual(map2.get("request_page"), "user_chorus_accept_button") && !Intrinsics.areEqual(map2.get("request_page"), "live_song_accept_button")) {
            Integer numValueOf = Integer.valueOf(currentScene);
            if (list != null && !list.isEmpty()) {
                z4 = false;
            } else {
                z4 = true;
            }
            LJLJJI(map2, numValueOf, !z4);
        } else {
            map2.put("guest_connection_type", "live_song");
        }
        if (currentScene != 0 && list != null && !list.isEmpty()) {
            LLFZ(list, map2);
        }
        if (C0Q6W.LJIJ() == 1) {
            map2.put("ordering_mode", LJIJJLI());
            fanTicket.toString();
            map2.put("money", fanTicket);
            map2.put("relationship", relationship);
            map2.put("top_r", topPos);
            map2.put("contribution_level", userLevel);
        }
        if (l != null) {
            map2.put("tag_type", String.valueOf(l.longValue()));
        }
        LJLZ(map2);
        LJLJLLL(currentScene, map2);
        C308500BwL.LJIIJ(map2);
        if (!z2) {
            str3 = "0";
        }
        map2.put("if_invitee_subscribe", str3);
        LJLJLJ(map2);
        if (PaidQueueUtilKt.LIZ()) {
            C297730Bey.h.getClass();
            InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
            if (interfaceC294910BaQLIZIZ != null && !interfaceC294910BaQLIZIZ.Cf()) {
                if (!Intrinsics.areEqual(other.get("paid_amount"), "0")) {
                    str2 = "priority";
                } else {
                    str2 = LiveAudienceAvatarConfig.DEFAULT;
                }
                map2.put("queue_from", str2);
            }
        }
        if (!other.isEmpty()) {
            Object obj2 = other.get("position");
            if (obj2 != 0) {
                str4 = obj2;
            }
            map2.put("order", str4);
        }
        LJLLLLLL(Integer.valueOf(currentScene), map2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_pass", map2, C274780Aj3.class, IRoom.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v103, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v108, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9 */
    @JvmStatic
    public static final void LJJJLIIL(String str, Long l, Long l2, int i, boolean z, boolean z2, IRoom iRoom, String str2, String str3, String str4, String linkCnt, boolean z3, boolean z4, String is_quick_invite, String str5, C0Q7B c0q7b, C310360BzL logParams, Map map, String str6, LinkApplyType linkApplyType) throws NumberFormatException {
        String str7;
        ?? r1;
        ?? r12;
        boolean z5;
        ?? r13;
        IMiddlewarePageFilter iMiddlewarePageFilter;
        ?? r7;
        String strValueOf;
        ?? r72;
        ?? r73;
        ?? r8;
        boolean zAreEqual;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        long paidAmount;
        String strValueOf2;
        ?? r14;
        ?? r0;
        ?? r02;
        String circleName;
        String str8 = str6;
        Intrinsics.checkNotNullParameter(linkCnt, "linkCnt");
        Intrinsics.checkNotNullParameter(is_quick_invite, "is_quick_invite");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap map2 = new HashMap();
        if (iRoom != null) {
            ICircleInfo circleInfo = iRoom.getCircleInfo();
            if (circleInfo != null && (circleName = circleInfo.getCircleName()) != null) {
                map2.put("circle_name", circleName);
            }
            String requestId = iRoom.getRequestId();
            if (requestId != null) {
                map2.put("request_id", requestId);
            }
        }
        LJLJLLL(LJIILL(), map2);
        LJJZZI(map2);
        String str9 = "";
        if (str == null) {
            str7 = "";
        } else {
            str7 = str;
        }
        map2.put("connect_type", str7);
        if (Intrinsics.areEqual(str, "apply")) {
            if (i == 101) {
                map2.put("request_page", "seat");
            } else if (i == 102) {
                map2.put("request_page", "bottom");
            } else if (i == 103) {
                map2.put("request_page", "popup");
            } else if (i == 110) {
                map2.put("request_page", "task");
            } else if (i == 111) {
                map2.put("request_page", "top");
            } else if (i == 113) {
                map2.put("request_page", "card");
            } else if (i == 112) {
                map2.put("request_page", "apply_panel");
            } else if (i == 114) {
                if (linkApplyType == LinkApplyType.KTV_MULTI_CHORUS) {
                    r02 = "live_chorus";
                } else {
                    r02 = "live_song";
                }
                map2.put("request_page", r02);
            } else if (i == 115) {
                map2.put("request_page", "associated_apply");
            } else if (i == 116) {
                map2.put("request_page", "associated_invite");
            } else if (C0C58.LJIIL().LJJIJIL == 114) {
                if (linkApplyType == LinkApplyType.KTV_MULTI_CHORUS) {
                    r0 = "live_chorus";
                } else {
                    r0 = "live_song";
                }
                map2.put("request_page", r0);
            }
        } else if (Intrinsics.areEqual(str, "invite") && i == 116) {
            map2.put("request_page", "associated_invite");
        } else if (!TextUtils.isEmpty(str8)) {
            if (str8 == null) {
                str8 = "";
            }
            map2.put("request_page", str8);
        }
        if (Intrinsics.areEqual(str, "apply")) {
            if (z) {
                r14 = "0";
            } else {
                r14 = ProfileManager.VERSION;
            }
            map2.put("is_approve_needed", r14);
        }
        if (C0C58.LJIIL().LJJIJL == LinkApplyType.MATCH.getValue()) {
            map2.put("request_page", C0C58.LJIIL().LJJIJLIJ.getValue());
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (str2 != null) {
            map2.put("function_type", str2);
        } else {
            LJLIIL(Integer.valueOf(currentScene), null, map2);
        }
        LLFF(map2);
        LJLZ(map2);
        if (!z4) {
            r1 = "0";
        } else {
            r1 = ProfileManager.VERSION;
        }
        map2.put("is_camera_open", r1);
        if (str5 != null) {
            map2.put("tag_type", str5);
        }
        if (c0q7b != null) {
            LLIIII(c0q7b.LJIIIZ(c0q7b.LJ()), map2);
        }
        C306950Btq c306950Btq = C306940Btp.LIZIZ;
        if (!c306950Btq.LIZIZ || !C294890BaO.LJIIJJI()) {
            r12 = "0";
        } else {
            r12 = ProfileManager.VERSION;
        }
        map2.put("is_rechargeble", r12);
        long paidAmount2 = 0;
        if (C294890BaO.LJIIJJI()) {
            map2.put("recharge_mode", LiveAudienceAvatarConfig.DEFAULT);
            map2.put("recharge_price", String.valueOf(C294920BaR.LJI()));
            if (C294890BaO.LJI(iRoom)) {
                IWaitingListUser iWaitingListUser = C0C58.LJIIL().LJJJI;
                if (iWaitingListUser != null) {
                    paidAmount = iWaitingListUser.getPaidAmount();
                } else {
                    paidAmount = 0;
                }
                long jLJI = paidAmount - C294920BaR.LJI();
                if (jLJI >= 0) {
                    strValueOf2 = String.valueOf(jLJI);
                } else {
                    strValueOf2 = String.valueOf(c306950Btq.LJFF);
                }
                map2.put("add_price", strValueOf2);
            }
            map2.put("time", String.valueOf(C306950Btq.LIZIZ()));
            INormalPaidLinkmicDescContent iNormalPaidLinkmicDescContentLIZ = C0C07.LLILZLL.LIZ();
            map2.put("rechargeable_label", C306940Btp.LJIIIIZZ(iNormalPaidLinkmicDescContentLIZ.getSavedTagInfos()));
            map2.put("rechargeable_intro", iNormalPaidLinkmicDescContentLIZ.getSavedDesc());
            Integer numLIZ = C0C07.LJJII.LIZ();
            C297730Bey.h.getClass();
            C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
            if (c297730BeyLIZ != null && (interfaceC1162204ZtZk1 = c297730BeyLIZ.Zk1()) != null) {
                iIntValue = interfaceC1162204ZtZk1.getValue().intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue == 3) {
                            str9 = "strategy";
                        }
                    } else {
                        str9 = "activity";
                    }
                } else {
                    str9 = "vip";
                }
            } else {
                iIntValue = 0;
            }
            map2.put("discount_type", str9);
            Intrinsics.checkNotNull(numLIZ);
            LJZI(numLIZ.intValue(), iIntValue, map2);
            if (c306950Btq.LJI) {
                map2.put("is_vip_recharge_privilege", ProfileManager.VERSION);
            }
            z5 = true;
        } else {
            z5 = true;
        }
        LJLIIIL(map2, z5);
        map2.put("previous_page", C302890BnI.LIZJ());
        LJLLILLLL(map2);
        LJJZZIII(map2);
        LLFF(map2);
        if (!z2) {
            r13 = "0";
        } else {
            r13 = ProfileManager.VERSION;
        }
        map2.put("is_full", r13);
        LJL(map2);
        map2.put("is_quick_invite", is_quick_invite);
        map2.put("match_enter_from", C302890BnI.LIZ());
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter instanceof IMiddlewarePageFilter) {
            iMiddlewarePageFilter = (IMiddlewarePageFilter) filter;
        } else {
            iMiddlewarePageFilter = null;
        }
        if (iMiddlewarePageFilter != null) {
            String autoLinkMicFromUid = iMiddlewarePageFilter.getAutoLinkMicFromUid();
            if (autoLinkMicFromUid != null && autoLinkMicFromUid.length() != 0) {
                map2.put("from_user_id", autoLinkMicFromUid);
            }
            String autoLinkMicFromType = iMiddlewarePageFilter.getAutoLinkMicFromType();
            if (autoLinkMicFromType != null && autoLinkMicFromType.length() != 0) {
                map2.put("from_user_type", autoLinkMicFromType);
            }
        }
        LLFII(map2);
        if (!PaidQueueUtilKt.LIZIZ()) {
            r7 = "0";
        } else {
            r7 = ProfileManager.VERSION;
        }
        map2.put("is_priority_queue", r7);
        if (!PaidQueueUtilKt.LIZIZ()) {
            strValueOf = "0";
        } else {
            IWaitingListUser iWaitingListUser2 = C0C58.LJIIL().LJJJI;
            if (iWaitingListUser2 != null) {
                paidAmount2 = iWaitingListUser2.getPaidAmount();
            }
            strValueOf = String.valueOf(paidAmount2);
        }
        map2.put("pay_amt", strValueOf);
        map2.put("is_guest_apply_allowed", LiveInfraPluginProperties.VIDEO_TALK_ANCHOR_ENABLE_INTEGRATION_LINK.LIZ().toString());
        map2.put("is_fans_only", C0C07.LLJJ.LIZ().toString());
        if (str3 != null) {
            map2.put("layout_type", str3);
        }
        if (!Intrinsics.areEqual(map2.get("request_page"), "live_song") && !Intrinsics.areEqual(map2.get("request_page"), "live_chorus")) {
            map2.put("guest_connection_type", "live_chat");
        } else {
            map2.put("guest_connection_type", "live_song");
        }
        if (!z2) {
            r72 = "0";
        } else {
            r72 = ProfileManager.VERSION;
        }
        map2.put("is_candidate", r72);
        map2.put("link_cnt", linkCnt);
        if (!z3) {
            r73 = "0";
        } else {
            r73 = ProfileManager.VERSION;
        }
        map2.put("is_fans_guide", r73);
        if (Intrinsics.areEqual(logParams.LIZ, "invite") || Intrinsics.areEqual(logParams.LIZ, "game_invite") || Intrinsics.areEqual(logParams.LIZ, "gift_message_invite")) {
            String str10 = logParams.LIZIZ;
            str10.toString();
            map2.put("from_user_id", str10);
            if (Intrinsics.areEqual(logParams.LIZIZ, logParams.LIZJ)) {
                map2.put("from_user_type", "anchor");
            } else {
                map2.put("from_user_type", "admin");
            }
        }
        if (l != null) {
            long jLongValue = l.longValue();
            if (!map2.containsValue("invite_mutual")) {
                map2.put("wait_time", String.valueOf(jLongValue));
            }
        }
        if (l2 != null) {
            map2.put("watch_duration", String.valueOf(l2.longValue()));
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        if (!C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            r8 = "0";
        } else {
            r8 = ProfileManager.VERSION;
        }
        map2.put("is_invite_only", r8);
        LJLJJL(map2);
        C306710BtS.LIZJ(map2, true);
        LJLLLL(map2);
        C0C2Q.LJFF(map2, null);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map2.put("function_type2", "new_audience");
        }
        VideoRoomPreApplyLinkUtils videoRoomPreApplyLinkUtils = VideoRoomPreApplyLinkUtils.INSTANCE;
        if (videoRoomPreApplyLinkUtils.getAudienceRoomOpenFromPreApply()) {
            map2.put("is_from_audience", "0");
        }
        if (videoRoomPreApplyLinkUtils.getAudienceRoomOpenFromPreApply()) {
            map2.put("source", "pre_apply");
        }
        DataCenter value = null;
        LJIIL = new C310320BzH(str, i, z, linkCnt, z3, z4, is_quick_invite, iRoom, str2, l, 0 == true ? 1 : 0, 31744);
        C311510C2w.LIZIZ(map2);
        InterfaceC1702406ep<DataCenter> interfaceC1702406epKb = C309360Bxj.LJIIJ().Kb();
        if (interfaceC1702406epKb != null && (value = interfaceC1702406epKb.getValue()) != null) {
            zAreEqual = Intrinsics.areEqual(value.get("data_audience_pre_linkmic_waiting", (String) Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            map2.put("pre_status", ProfileManager.VERSION);
        } else {
            map2.put("pre_status", "0");
        }
        if (value != null && Intrinsics.areEqual(value.get("data_linkmic_prepare_reply", (String) Boolean.FALSE), Boolean.TRUE)) {
            map2.put("pre_status", ProfileManager.VERSION);
            if (i != 113) {
                if (i == 116) {
                    map2.put("request_page", "associated_invite");
                }
            } else {
                map2.put("request_page", "card");
            }
            String str11 = logParams.LIZIZ;
            str11.toString();
            map2.put("from_user_id", str11);
            if (Intrinsics.areEqual(logParams.LIZIZ, logParams.LIZJ)) {
                map2.put("from_user_type", "anchor");
            } else {
                map2.put("from_user_type", "admin");
            }
        }
        if (C309430Bxq.LJ() == 12) {
            C300510BjS.d.getClass();
            C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
            if (c300510BjSLIZLLL != null && (interfaceC1162204ZtAl1 = c300510BjSLIZLLL.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue()) {
                LJLI(map2);
            }
        }
        C308500BwL.LJIIIIZZ(map2);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
            LJLJL(linkUserInfoCenter.LIZLLL(C309430Bxq.LJJJJZI()), map2);
        }
        if (!TextUtils.isEmpty(str4)) {
            Intrinsics.checkNotNull(str4);
            map2.put("current_enlarge_user_type", str4);
        }
        map2.put("ordering_mode", LJIJJLI());
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_success", map2, IRoom.class, C274780Aj3.class);
    }

    @JvmStatic
    public static final void LJJJJZ(String str, Long l, Long l2, Long l3, int i, LinkApplyType applyType, boolean z, String str2, IRoom iRoom, String overType, String str3, String str4, String str5, String str6, String str7, boolean z2, String str8, String str9, String str10, C0Q7B c0q7b, C310200Bz5 c310200Bz5, C310480BzX c310480BzX, C310360BzL logParams, Map map, String str11, String str12) throws NumberFormatException {
        Object obj;
        Object obj2;
        Object obj3;
        String strValueOf;
        boolean zAreEqual;
        int iLIZLLL;
        Object obj4;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        String str13;
        String relationship;
        Integer numValueOf;
        Object obj5;
        long jElapsedRealtime;
        IMiddlewarePageFilter iMiddlewarePageFilter;
        long paidAmount;
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        long paidAmount2;
        String strValueOf2;
        Object obj6;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        IMessageBoardInfo iMessageBoardInfo;
        String circleName;
        String str14 = str11;
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        Intrinsics.checkNotNullParameter(overType, "overType");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap map2 = new HashMap();
        if (iRoom != null) {
            ICircleInfo circleInfo = iRoom.getCircleInfo();
            if (circleInfo != null && (circleName = circleInfo.getCircleName()) != null) {
                map2.put("circle_name", circleName);
            }
            String requestId = iRoom.getRequestId();
            if (requestId != null) {
                map2.put("request_id", requestId);
            }
        }
        LJLJLLL(LJIILL(), map2);
        LJJZZI(map2);
        String strLJIIZILJ = LJIIZILJ();
        String str15 = "";
        if (strLJIIZILJ == null) {
            if (str == null) {
                strLJIIZILJ = "";
            } else {
                strLJIIZILJ = str;
            }
        }
        map2.put("connect_type", strLJIIZILJ);
        String str16 = "0";
        if (Intrinsics.areEqual(str, "apply")) {
            String strLJIL = LJIL(i, applyType);
            if (strLJIL != null) {
                map2.put("request_page", strLJIL);
            }
            if (C0C58.LJIIL().LJJIJL == LinkApplyType.MATCH.getValue()) {
                map2.put("request_page", C0C58.LJIIL().LJJIJLIJ.getValue());
            }
            if (z) {
                map2.put("is_approve_needed", "0");
            } else {
                map2.put("is_approve_needed", ProfileManager.VERSION);
            }
        } else if (Intrinsics.areEqual(str, "invite") && i == 116) {
            map2.put("request_page", "associated_invite");
        } else if (!TextUtils.isEmpty(str14)) {
            if (str14 == null) {
                str14 = "";
            }
            map2.put("request_page", str14);
        }
        map2.put("over_type", overType);
        if ("gift_message_invite".equals(logParams.LIZ) && (iMessageBoardInfo = logParams.LIZLLL) != null) {
            map2.put("message_text", iMessageBoardInfo.getMsgBoardContent());
        }
        if (str3 != null) {
            map2.put("break_page", str3);
        }
        String str17 = C0C58.LJIIL().LJJIL;
        if (!TextUtils.isEmpty(str17)) {
            map2.put("is_task", ProfileManager.VERSION);
            map2.put("activity_name", str17);
        }
        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() && !"new_audience".equals(str4)) {
            if (str4 != null) {
                map2.put("function_type", str4);
                map2.put("function_type2", str4);
            } else {
                LJLIIL(Integer.valueOf(LJIILL()), null, map2);
            }
        } else {
            map2.put("function_type", "new_audience");
            map2.put("function_type2", "new_audience");
        }
        if (VideoRoomPreApplyLinkUtils.INSTANCE.getAudienceRoomOpenFromPreApply()) {
            map2.put("source", "pre_apply");
            map2.put("request_page", "bottom");
        }
        LJL(map2);
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map2.put("is_camera_open", obj);
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ == null || (interfaceC1162204ZtIl1 = c311320C2dLIZ.il1()) == null || !interfaceC1162204ZtIl1.getValue().booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map2.put("is_avatar_used", obj2);
        if (str2 != null) {
            map2.put("link_cnt", str2);
        }
        if (str8 != null) {
            map2.put("camera_duration", str8);
        }
        if (str9 != null) {
            map2.put("talk_duration", str9);
            if (!C306940Btp.LIZIZ.LIZIZ || !C294890BaO.LJIIJJI()) {
                obj6 = "0";
            } else {
                obj6 = ProfileManager.VERSION;
            }
            map2.put("is_rechargeble", obj6);
        }
        if (C294890BaO.LJIIJJI()) {
            map2.put("recharge_mode", LiveAudienceAvatarConfig.DEFAULT);
            int iLJI = C294920BaR.LJI();
            map2.put("recharge_price", String.valueOf(iLJI));
            if (C294890BaO.LJI(iRoom)) {
                IWaitingListUser iWaitingListUser = C0C58.LJIIL().LJJJI;
                if (iWaitingListUser != null) {
                    paidAmount2 = iWaitingListUser.getPaidAmount();
                } else {
                    paidAmount2 = 0;
                }
                long j = paidAmount2 - iLJI;
                if (j >= 0) {
                    strValueOf2 = String.valueOf(j);
                } else {
                    strValueOf2 = String.valueOf(C306940Btp.LIZIZ.LJFF);
                }
                map2.put("add_price", strValueOf2);
            }
            C306950Btq c306950Btq = C306940Btp.LIZIZ;
            c306950Btq.getClass();
            map2.put("time", String.valueOf(C306950Btq.LIZIZ()));
            INormalPaidLinkmicDescContent iNormalPaidLinkmicDescContentLIZ = C0C07.LLILZLL.LIZ();
            map2.put("rechargeable_label", C306940Btp.LJIIIIZZ(iNormalPaidLinkmicDescContentLIZ.getSavedTagInfos()));
            map2.put("rechargeable_intro", iNormalPaidLinkmicDescContentLIZ.getSavedDesc());
            C297730Bey.h.getClass();
            C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
            if (c297730BeyLIZ != null && (interfaceC1162204ZtZk1 = c297730BeyLIZ.Zk1()) != null) {
                iIntValue = interfaceC1162204ZtZk1.getValue().intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue == 3) {
                            str15 = "strategy";
                        }
                    } else {
                        str15 = "activity";
                    }
                } else {
                    str15 = "vip";
                }
            } else {
                iIntValue = 0;
            }
            map2.put("discount_type", str15);
            LJZI(iLJI, iIntValue, map2);
            if (c306950Btq.LJI) {
                map2.put("is_vip_recharge_privilege", ProfileManager.VERSION);
            }
        }
        if (!PaidQueueUtilKt.LIZIZ()) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map2.put("is_priority_queue", obj3);
        if (!PaidQueueUtilKt.LIZIZ()) {
            strValueOf = "0";
        } else {
            IWaitingListUser iWaitingListUser2 = C0C58.LJIIL().LJJJI;
            if (iWaitingListUser2 != null) {
                paidAmount = iWaitingListUser2.getPaidAmount();
            } else {
                paidAmount = 0;
            }
            strValueOf = String.valueOf(paidAmount);
        }
        map2.put("pay_amt", strValueOf);
        map2.put("is_guest_apply_allowed", LiveInfraPluginProperties.VIDEO_TALK_ANCHOR_ENABLE_INTEGRATION_LINK.LIZ().toString());
        map2.put("is_fans_only", C0C07.LLJJ.LIZ().toString());
        LLFII(map2);
        LJLLJ(map2, i, null, true, 4);
        LJZL(map2, false);
        LJLZ(map2);
        LJLIIIL(map2, true);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter = (IMiddlewarePageFilter) filter) != null) {
            iMiddlewarePageFilter.setAutoLinkMic(null);
        }
        LinkDistributeSettingDialog.Companion.getClass();
        map2.put("distribute_status", C310510Bza.LIZ());
        map2.put("previous_page", C302890BnI.LIZJ());
        LJLLILLLL(map2);
        if (c0q7b != null) {
            LLIIII(c0q7b.LJIIIZ(c0q7b.LJ()), map2);
        }
        if (C307240BuJ.LIZ(false, true)) {
            map2.put("is_pre_link", ProfileManager.VERSION);
        } else {
            map2.put("is_pre_link", "0");
        }
        if (str5 != null) {
            map2.put("layout_type", str5);
        }
        if (!Intrinsics.areEqual(map2.get("request_page"), "live_song") && !Intrinsics.areEqual(map2.get("request_page"), "live_chorus")) {
            map2.put("guest_connection_type", "live_chat");
        } else {
            map2.put("guest_connection_type", "live_song");
        }
        if (l != null) {
            map2.put("duration", String.valueOf(l.longValue()));
        }
        LJJZZIII(map2);
        LLFF(map2);
        if (c310200Bz5 != null) {
            if (!c310200Bz5.LJFF) {
                obj5 = "0";
            } else {
                obj5 = ProfileManager.VERSION;
            }
            map2.put("is_guest_enlarged_before", obj5);
            if (c310200Bz5.LJIIIIZZ && c310200Bz5.LIZLLL > 0) {
                jElapsedRealtime = c310200Bz5.LJ + (SystemClock.elapsedRealtime() - c310200Bz5.LIZLLL);
            } else {
                jElapsedRealtime = c310200Bz5.LJ;
            }
            map2.put("enlarge_duration", String.valueOf((jElapsedRealtime + LivePhotoEditExperiments.DEFAULT) / 1000));
        }
        if (c310480BzX != null) {
            map2.put("double_enlarge_duration", String.valueOf((c310480BzX.LIZIZ() + LivePhotoEditExperiments.DEFAULT) / 1000));
        }
        IWaitingListUser iWaitingListUser3 = C0C58.LJIIL().LJJJI;
        if (iWaitingListUser3 != null) {
            map2.put("ordering_mode", LJIJJLI());
            String fanTicket = iWaitingListUser3.getFanTicket();
            if (fanTicket == null) {
                fanTicket = "0";
            }
            map2.put("money", fanTicket);
            long rank = iWaitingListUser3.getRank();
            if (rank == 1) {
                str13 = "top1";
            } else if (rank == 2) {
                str13 = "top2";
            } else if (rank == 3) {
                str13 = "top3";
            } else {
                str13 = "null";
            }
            map2.put("top_r", str13);
            IBaseUser userFlex = iWaitingListUser3.getUserFlex();
            if (userFlex != null) {
                relationship = userFlex.getRelationship();
            } else {
                relationship = null;
            }
            map2.put("relationship", String.valueOf(relationship));
            IBaseUser userFlex2 = iWaitingListUser3.getUserFlex();
            if (userFlex2 != null) {
                numValueOf = Integer.valueOf(userFlex2.getLevel());
            } else {
                numValueOf = null;
            }
            map2.put("contribution_level", String.valueOf(numValueOf));
        }
        if (l2 != null) {
            long jLongValue = l2.longValue();
            if (!map2.containsValue("invite_mutual")) {
                map2.put("wait_time", String.valueOf(jLongValue));
            }
        }
        if (l3 != null) {
            map2.put("watch_duration", String.valueOf(l3.longValue()));
        }
        if (str7 != null) {
            map2.put("tag_type", str7);
        }
        map2.put("mic_type", "normal_mic");
        if (str10 != null) {
            map2.put("seat_position", str10);
        }
        map2.put("is_invite_only", C0C07.LLJJIJIIJIL.LIZ().toString());
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        C306710BtS.LIZJ(map2, true);
        LJLLLL(map2);
        C0C2Q.LIZ();
        DataCenter value = null;
        C0C2Q.LJFF(map2, null);
        InterfaceC1702406ep<DataCenter> interfaceC1702406epKb = C309360Bxj.LJIIJ().Kb();
        if (interfaceC1702406epKb != null && (value = interfaceC1702406epKb.getValue()) != null) {
            zAreEqual = Intrinsics.areEqual(value.get("data_audience_pre_linkmic_waiting", (String) Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            map2.put("pre_status", ProfileManager.VERSION);
        } else {
            map2.put("pre_status", "0");
        }
        if (value != null && Intrinsics.areEqual(value.get("data_linkmic_prepare_reply", (String) Boolean.FALSE), Boolean.TRUE)) {
            map2.put("pre_status", ProfileManager.VERSION);
            if (i != 113) {
                if (i == 116) {
                    map2.put("request_page", "associated_invite");
                }
            } else {
                map2.put("request_page", "card");
            }
            String str18 = logParams.LIZIZ;
            str18.toString();
            map2.put("from_user_id", str18);
            if (Intrinsics.areEqual(logParams.LIZIZ, logParams.LIZJ)) {
                map2.put("from_user_type", "anchor");
            } else {
                map2.put("from_user_type", "admin");
            }
            if (value != null) {
                value.lambda$put$1("data_linkmic_prepare_reply", Boolean.FALSE);
            }
        }
        if (C309430Bxq.LJ() == 12) {
            C300510BjS.d.getClass();
            C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
            if (c300510BjSLIZLLL != null && (interfaceC1162204ZtAl1 = c300510BjSLIZLLL.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue()) {
                LJLI(map2);
            }
        }
        C308500BwL.LJIIIIZZ(map2);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
            iLIZLLL = linkUserInfoCenter.LIZLLL(C309430Bxq.LJJJJZI());
        } else {
            iLIZLLL = -1;
        }
        LJLJL(iLIZLLL, map2);
        if (!TextUtils.isEmpty(str6)) {
            Intrinsics.checkNotNull(str6);
            map2.put("current_enlarge_user_type", str6);
        }
        if (!C310600Bzj.LIZ) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        map2.put("is_lead_singer", obj4);
        if (C310600Bzj.LIZIZ) {
            str16 = ProfileManager.VERSION;
        }
        map2.put("is_setting_lead", str16);
        if (str12 != null && str12.length() > 0) {
            map2.put("connection_over_type_detail", str12);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_over", map2, IRoom.class, C274780Aj3.class);
    }
}
