package X;

import com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.IRoomBattleMode;
import com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfoKt;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308540BwP {
    public static long LIZ;
    public static IRoomLinkerContentBridge LIZIZ;
    public static Long LIZJ;
    public static long LIZLLL;

    public static void LJII(Map logMap) {
        InterfaceC1162204Zt<AbstractC308590BwU> interfaceC1162204ZtAl1;
        AbstractC308590BwU value;
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        LinkRoomFightContext.i.getClass();
        LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
        if (linkRoomFightContextLIZ != null && (interfaceC1162204ZtAl1 = linkRoomFightContextLIZ.al1()) != null && (value = interfaceC1162204ZtAl1.getValue()) != null) {
            if (value instanceof C308610BwW) {
                str = "processing";
            } else if (value instanceof C308650Bwa) {
                str = "punish";
            } else {
                str = "punish_finish";
            }
            logMap.put("play_stage", str);
        }
    }

    public static void LIZJ(ILinkMicTeamFightFinishContent iLinkMicTeamFightFinishContent) {
        int finishReason;
        String finishUserIdString;
        String str;
        C310290BzE logger;
        IRoom value;
        boolean z = true;
        if (iLinkMicTeamFightFinishContent != null) {
            finishReason = iLinkMicTeamFightFinishContent.getFinishReason();
        } else {
            finishReason = 1;
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        if (iLinkMicTeamFightFinishContent == null || (finishUserIdString = iLinkMicTeamFightFinishContent.getFinishUserIdString()) == null) {
            finishUserIdString = currentUserIdStr;
        }
        if (Intrinsics.areEqual(finishUserIdString, currentUserIdStr)) {
            str = "anchor";
        } else {
            str = "admin";
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || !value.isLiveTypeAudio()) {
            z = false;
        }
        if (z) {
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ == null || (logger = iVoiceChatGuestServiceLIZ.getLogger()) == null) {
                InterfaceC309820ByT.LJJJJL.getClass();
                InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                if (interfaceC309820ByTLIZ == null || (logger = interfaceC309820ByTLIZ.getLogger()) == null) {
                    return;
                }
            }
            Integer numValueOf = Integer.valueOf(finishReason);
            if (finishUserIdString == null) {
                finishUserIdString = "";
            }
            C310290BzE.LJIILJJIL(logger, null, 16, 0, 0, numValueOf, finishUserIdString, str, null, 259);
            return;
        }
        TalkRoomLogUtils.LJJIL(16, 0, 0, Integer.valueOf(finishReason), finishUserIdString, str, null, 259);
    }

    public static void LJFF(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        String strLJIIIZ;
        String string;
        TeamFightTeamInfo teamFightTeamInfoLIZ;
        String ownerId;
        ITeamfightRoomBattleContent roomBattleContent;
        IRoomBattleMode roomBattleMode;
        IRoomBattleThemeParam roomBattleThemeParam;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJII(linkedHashMap);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LJJZZI(linkedHashMap);
        linkedHashMap.put("seat_fit_status", "off");
        if (LIZLLL > 0) {
            linkedHashMap.put("duration", String.valueOf((System.currentTimeMillis() - LIZLLL) / 1000));
            LIZLLL = 0L;
            if (C309430Bxq.LJ() != 16 || ((interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null && value2.contains(16))) {
                strLJIIIZ = C297540Bef.LJIIIZ(16);
            } else {
                strLJIIIZ = "link_room";
            }
            linkedHashMap.put("play_mode", strLJIIIZ);
            String str = "0";
            if (iLinkMicTeamFightInfo == null || (roomBattleContent = iLinkMicTeamFightInfo.getRoomBattleContent()) == null || (roomBattleMode = roomBattleContent.getRoomBattleMode()) == null || (roomBattleThemeParam = roomBattleMode.getRoomBattleThemeParam()) == null || (string = Long.valueOf(roomBattleThemeParam.getThemeId()).toString()) == null) {
                string = "0";
            }
            linkedHashMap.put("theme", string);
            if (iLinkMicTeamFightInfo != null && (teamFightTeamInfoLIZ = C308510BwM.LIZ(iLinkMicTeamFightInfo)) != null && (ownerId = TeamFightTeamInfoKt.getOwnerId(teamFightTeamInfoLIZ)) != null) {
                str = ownerId;
            }
            linkedHashMap.put("to_anchor_id", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link_duration", linkedHashMap, IRoom.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008c A[PHI: r2
      0x008c: PHI (r2v4 X.0BzE) = (r2v3 X.0BzE), (r2v5 X.0BzE) binds: [B:35:0x008a, B:31:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo r7) {
        /*
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            LJII(r4)
            java.lang.String r1 = "seat_fit_status"
            java.lang.String r0 = "off"
            r4.put(r1, r0)
            java.lang.String r2 = "0"
            if (r7 == 0) goto L33
            com.bytedance.android.live.liveinteract.multiscene.ITeamfightRoomBattleContent r0 = r7.getRoomBattleContent()
            if (r0 == 0) goto L33
            com.bytedance.android.live.liveinteract.multiscene.IRoomBattleMode r0 = r0.getRoomBattleMode()
            if (r0 == 0) goto L33
            com.bytedance.android.livesdk.chatroom.model.interact.IRoomBattleThemeParam r0 = r0.getRoomBattleThemeParam()
            if (r0 == 0) goto L33
            long r0 = r0.getThemeId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L34
        L33:
            r1 = r2
        L34:
            java.lang.String r0 = "theme"
            r4.put(r0, r1)
            if (r7 == 0) goto L48
            com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo r0 = X.C308510BwM.LIZ(r7)
            if (r0 == 0) goto L48
            java.lang.String r0 = com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfoKt.getOwnerId(r0)
            if (r0 == 0) goto L48
            r2 = r0
        L48:
            java.lang.String r0 = "to_anchor_id"
            r4.put(r0, r2)
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto La7
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto La7
            boolean r1 = r0.isLiveTypeAudio()
            r0 = 1
            if (r1 != r0) goto La7
        L66:
            r1 = 16
            if (r0 == 0) goto L9b
            X.0CBt r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService r0 = X.C313820CBt.LIZ()
            if (r0 == 0) goto L7b
            X.0BzE r2 = r0.getLogger()
            if (r2 != 0) goto L8c
        L7b:
            X.0CBu r0 = X.InterfaceC309820ByT.LJJJJL
            r0.getClass()
            X.0ByT r0 = X.C313830CBu.LIZ()
            if (r0 == 0) goto L96
            X.0BzE r2 = r0.getLogger()
            if (r2 == 0) goto L96
        L8c:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            long r5 = X.C308540BwP.LIZ
            r7 = 3
            X.C310290BzE.LJIJJLI(r2, r3, r4, r5, r7)
        L96:
            r0 = 0
            X.C308540BwP.LIZ = r0
            return
        L9b:
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            long r5 = X.C308540BwP.LIZ
            r7 = 3
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJJJ(r2, r3, r4, r5, r7)
            goto L96
        La7:
            r0 = 0
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C308540BwP.LJI(com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo):void");
    }

    public static void LIZIZ(Map logMap, boolean z) {
        String str;
        String anchorIdString;
        String str2;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        Map<Long, ? extends IRoomLinkerContentBridge> map;
        IRoomLinkerContentBridge iRoomLinkerContentBridge;
        Map<Long, ? extends IRoomLinkerContentBridge> map2;
        Map.Entry entryLIZIZ;
        Map<Long, ? extends IRoomLinkerContentBridge> map3;
        Map.Entry entryLIZIZ2;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (!C311630C3i.LIZJ() && !z) {
            return;
        }
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        if (c0c58LJIIL != null && (map = c0c58LJIIL.LJIILJJIL) != null && (!map.isEmpty())) {
            C0C58 c0c58LJIIL2 = C0C58.LJIIL();
            Long l = null;
            if (c0c58LJIIL2 != null && (map3 = c0c58LJIIL2.LJIILJJIL) != null && (entryLIZIZ2 = KotlinUtilsKt.LIZIZ(map3)) != null) {
                iRoomLinkerContentBridge = (IRoomLinkerContentBridge) entryLIZIZ2.getValue();
            } else {
                iRoomLinkerContentBridge = null;
            }
            LIZIZ = iRoomLinkerContentBridge;
            C0C58 c0c58LJIIL3 = C0C58.LJIIL();
            if (c0c58LJIIL3 != null && (map2 = c0c58LJIIL3.LJIILJJIL) != null && (entryLIZIZ = KotlinUtilsKt.LIZIZ(map2)) != null) {
                l = (Long) entryLIZIZ.getKey();
            }
            LIZJ = l;
        }
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null && value2.contains(16)) {
            str = "pk";
        } else {
            str = "link";
        }
        logMap.put("link_room_type", str);
        logMap.put("is_link_room", TalkRoomLogUtils.LJIILLIIL);
        logMap.put("to_room_id", String.valueOf(LIZJ));
        IRoomLinkerContentBridge iRoomLinkerContentBridge2 = LIZIZ;
        if (iRoomLinkerContentBridge2 == null || (anchorIdString = iRoomLinkerContentBridge2.getAnchorIdString()) == null) {
            anchorIdString = "";
        }
        logMap.put("to_anchor_id", anchorIdString);
        IRoomLinkerContentBridge iRoomLinkerContentBridge3 = LIZIZ;
        if (iRoomLinkerContentBridge3 != null && iRoomLinkerContentBridge3.getLiveRoomMode() == 3) {
            str2 = "voice_live";
        } else {
            str2 = "video_live";
        }
        logMap.put("to_room_live_type", str2);
    }

    public static void LJ(ILinkMicTeamFightInfo iLinkMicTeamFightInfo, String str) {
        String strLJIIIZ;
        String string;
        TeamFightTeamInfo teamFightTeamInfoLIZ;
        String ownerId;
        ITeamfightRoomBattleContent roomBattleContent;
        IRoomBattleMode roomBattleMode;
        IRoomBattleThemeParam roomBattleThemeParam;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        LIZLLL = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && str.length() > 0) {
            linkedHashMap.put("play_stage", str);
        } else {
            LJII(linkedHashMap);
        }
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LJJZZI(linkedHashMap);
        linkedHashMap.put("seat_fit_status", "off");
        if (C309430Bxq.LJ() != 16 || ((interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null && value2.contains(16))) {
            strLJIIIZ = C297540Bef.LJIIIZ(16);
        } else {
            strLJIIIZ = "link_room";
        }
        linkedHashMap.put("play_mode", strLJIIIZ);
        String str2 = "0";
        if (iLinkMicTeamFightInfo == null || (roomBattleContent = iLinkMicTeamFightInfo.getRoomBattleContent()) == null || (roomBattleMode = roomBattleContent.getRoomBattleMode()) == null || (roomBattleThemeParam = roomBattleMode.getRoomBattleThemeParam()) == null || (string = Long.valueOf(roomBattleThemeParam.getThemeId()).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("theme", string);
        if (iLinkMicTeamFightInfo != null && (teamFightTeamInfoLIZ = C308510BwM.LIZ(iLinkMicTeamFightInfo)) != null && (ownerId = TeamFightTeamInfoKt.getOwnerId(teamFightTeamInfoLIZ)) != null) {
            str2 = ownerId;
        }
        linkedHashMap.put("to_anchor_id", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link", linkedHashMap, IRoom.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a A[PHI: r1 r10
      0x006a: PHI (r1v21 com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo) = 
      (r1v3 com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo)
      (r1v22 com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo)
     binds: [B:91:0x0162, B:28:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r10v2 int) = (r10v0 int), (r10v4 int) binds: [B:91:0x0162, B:28:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.Object r16, java.util.Map r17) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C308540BwP.LIZ(java.lang.Object, java.util.Map):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C308540BwP.LIZLLL(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge, java.lang.String):void");
    }
}
