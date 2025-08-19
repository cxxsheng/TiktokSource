package X;

import com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308500BwL {
    public static final C308500BwL LIZ = new C308500BwL();
    public static long LIZIZ;

    public static String LIZJ(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "" : "punish" : "processing" : "prepare";
    }

    public static String LIZLLL(int i) {
        return i == 1 ? "red" : i == 2 ? "blue" : "";
    }

    public static String LIZIZ() {
        TeamFightContext.j.getClass();
        if (!C306630BtK.LJIIIIZZ()) {
            return null;
        }
        if (C306630BtK.LJ()) {
            return "prepare";
        }
        if (C306630BtK.LJFF()) {
            return "punish";
        }
        return "processing";
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052 A[PHI: r2
      0x0052: PHI (r2v4 X.0BzE) = (r2v3 X.0BzE), (r2v5 X.0BzE) binds: [B:17:0x0050, B:13:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            r11 = this;
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r1 = "seat_fit_status"
            java.lang.String r0 = "off"
            r4.put(r1, r0)
            LJIIJ(r4)
            r0 = 2
            r5 = 0
            r2 = 1
            LJIIIZ(r11, r4, r5, r2, r0)
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L6d
            boolean r0 = r0.isLiveTypeAudio()
            if (r0 != r2) goto L6d
        L2d:
            r1 = 7
            if (r2 == 0) goto L61
            X.0CBt r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService r0 = X.C313820CBt.LIZ()
            if (r0 == 0) goto L41
            X.0BzE r2 = r0.getLogger()
            if (r2 != 0) goto L52
        L41:
            X.0CBu r0 = X.InterfaceC309820ByT.LJJJJL
            r0.getClass()
            X.0ByT r0 = X.C313830CBu.LIZ()
            if (r0 == 0) goto L5c
            X.0BzE r2 = r0.getLogger()
            if (r2 == 0) goto L5c
        L52:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            long r5 = X.C308500BwL.LIZIZ
            r7 = 3
            X.C310290BzE.LJIJJLI(r2, r3, r4, r5, r7)
        L5c:
            r0 = 0
            X.C308500BwL.LIZIZ = r0
            return
        L61:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            long r8 = X.C308500BwL.LIZIZ
            r10 = 3
            r7 = r4
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJJJ(r5, r6, r7, r8, r10)
            goto L5c
        L6d:
            r2 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C308500BwL.LJFF():void");
    }

    public static String LIZ(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        int teamBattleType = iLinkMicTeamFightInfo.getTeamBattleType();
        if (teamBattleType != 1) {
            if (teamBattleType != 2) {
                return "";
            }
            return "flexible";
        }
        return "fixed";
    }

    public static void LJIIJ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        String strLIZIZ = LIZIZ();
        if (strLIZIZ != null) {
            logMap.put("grouppk_stage", strLIZIZ);
        }
    }

    public static void LJII(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        HashMap map = new HashMap();
        map.put("action_type", actionType);
        LJIIJ(map);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_grouppk_user_apply_panel", map, IRoom.class);
    }

    public static void LJIIIIZZ(Map logMap) {
        ILinkMicTeamFightInfo iLinkMicTeamFightInfoLIZIZ;
        Long maxMember;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        TeamFightContext.j.getClass();
        if ((C306630BtK.LJIIIIZZ() || C306630BtK.LJII()) && (iLinkMicTeamFightInfoLIZIZ = C306630BtK.LIZIZ()) != null) {
            HashMap map = (HashMap) logMap;
            map.put("play_layout", LIZ(iLinkMicTeamFightInfoLIZIZ));
            TeamFightTeamInfo teamFightTeamInfoLJIIIIZZ = C308510BwM.LJIIIIZZ(iLinkMicTeamFightInfoLIZIZ);
            TeamFightTeamInfo teamFightTeamInfoLIZ = C308510BwM.LIZ(iLinkMicTeamFightInfoLIZIZ);
            Long maxMember2 = null;
            if (teamFightTeamInfoLJIIIIZZ != null) {
                maxMember = teamFightTeamInfoLJIIIIZZ.getMaxMember();
            } else {
                maxMember = null;
            }
            map.put("grouppk_redcnt", String.valueOf(maxMember));
            if (teamFightTeamInfoLIZ != null) {
                maxMember2 = teamFightTeamInfoLIZ.getMaxMember();
            }
            map.put("grouppk_bluecnt", String.valueOf(maxMember2));
        }
    }

    public static void LJ(ILinkMicTeamFightFinishContent iLinkMicTeamFightFinishContent) {
        int finishReason;
        Object finishUserIdString;
        String str;
        C310290BzE logger;
        IRoom value;
        boolean z = iLinkMicTeamFightFinishContent instanceof ILinkMicTeamFightFinishContent;
        boolean z2 = true;
        if (z) {
            finishReason = iLinkMicTeamFightFinishContent.getFinishReason();
        } else {
            finishReason = 1;
        }
        if (z) {
            finishUserIdString = iLinkMicTeamFightFinishContent.getFinishUserIdString();
        } else {
            finishUserIdString = 0L;
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        if (Intrinsics.areEqual(finishUserIdString, (Object) 0L)) {
            finishUserIdString = currentUserIdStr;
        }
        if (Intrinsics.areEqual(finishUserIdString, currentUserIdStr)) {
            str = "anchor";
        } else {
            str = "admin";
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || !value.isLiveTypeAudio()) {
            z2 = false;
        }
        if (z2) {
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ == null || (logger = iVoiceChatGuestServiceLIZ.getLogger()) == null) {
                InterfaceC309820ByT.LJJJJL.getClass();
                InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                if (interfaceC309820ByTLIZ == null || (logger = interfaceC309820ByTLIZ.getLogger()) == null) {
                    return;
                }
            }
            C310290BzE.LJIILJJIL(logger, null, 7, 0, 0, Integer.valueOf(finishReason), finishUserIdString.toString(), str, null, 259);
            return;
        }
        TalkRoomLogUtils.LJJIL(7, 0, 0, Integer.valueOf(finishReason), finishUserIdString.toString(), str, null, 259);
    }

    public static void LJI(String requestPage, String source) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        linkedHashMap.put("request_page", requestPage);
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIIIZ(linkedHashMap);
        linkedHashMap.put("source", source);
        MiddlewareLiveLogger.inst().sendLog("livesdk_grouppk_icon_click", linkedHashMap, IRoom.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(X.C308500BwL r5, java.util.Map r6, com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo r7, boolean r8, int r9) {
        /*
            r0 = r9 & 2
            r3 = 0
            if (r0 == 0) goto L6
            r7 = r3
        L6:
            r0 = r9 & 4
            r4 = 0
            if (r0 == 0) goto Lc
            r8 = 0
        Lc:
            r5.getClass()
            X.0BtK r0 = com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext.j
            r0.getClass()
            boolean r0 = X.C306630BtK.LJIIIIZZ()
            if (r0 != 0) goto L22
            boolean r0 = X.C306630BtK.LJII()
            if (r0 != 0) goto L22
            if (r8 == 0) goto Lc3
        L22:
            if (r7 != 0) goto L2a
            com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo r7 = X.C306630BtK.LIZIZ()
            if (r7 == 0) goto Lc3
        L2a:
            java.lang.String r1 = LIZ(r7)
            java.lang.String r0 = "play_layout"
            r6.put(r0, r1)
            com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo r0 = X.C308510BwM.LJIIIIZZ(r7)
            com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo r2 = X.C308510BwM.LIZ(r7)
            if (r0 == 0) goto Lb8
            java.lang.Long r0 = r0.getMaxMember()
        L41:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "grouppk_redcnt"
            r6.put(r0, r1)
            if (r2 == 0) goto Lb6
            java.lang.Long r0 = r2.getMaxMember()
        L50:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "grouppk_bluecnt"
            r6.put(r0, r1)
            long r0 = r7.getDuration()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "grouppk_playtime"
            r6.put(r0, r1)
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L7c
            java.lang.String r3 = r0.getOwnerUserIdString()
        L7c:
            java.util.List r0 = r7.getTeamInfos()
            if (r0 == 0) goto Lc4
            java.util.Iterator r2 = r0.iterator()
        L86:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lba
            java.lang.Object r0 = r2.next()
            com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo r0 = (com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo) r0
            if (r0 == 0) goto L86
            java.util.List r0 = r0.getPlayers()
            if (r0 == 0) goto L86
            java.util.Iterator r1 = r0.iterator()
        L9e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r0 = r1.next()
            com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer r0 = (com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer) r0
            java.lang.String r0 = r0.getUserIdString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L9e
            r4 = 1
            goto L9e
        Lb6:
            r0 = r3
            goto L50
        Lb8:
            r0 = r3
            goto L41
        Lba:
            if (r4 == 0) goto Lc4
            java.lang.String r1 = "1"
        Lbe:
            java.lang.String r0 = "grouppk_anchorpart"
            r6.put(r0, r1)
        Lc3:
            return
        Lc4:
            java.lang.String r1 = "0"
            goto Lbe
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C308500BwL.LJIIIZ(X.0BwL, java.util.Map, com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo, boolean, int):void");
    }
}
