package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHG, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CHG implements InterfaceC1462520o3L {
    public static long LIZIZ;
    public static final C0CHG LIZ = new C0CHG();
    public static String LIZJ = "";
    public static String LIZLLL = "";

    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ() {
        /*
            boolean r0 = X.C309430Bxq.LJIIL()
            if (r0 == 0) goto L19
            com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService r0 = X.C309360Bxj.LIZ()
            if (r0 == 0) goto L16
            X.0o0U r0 = r0.getOpenPlatformAppInfo()
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.LIZ
        L14:
            if (r0 != 0) goto L18
        L16:
            java.lang.String r0 = X.C0CHG.LIZJ
        L18:
            return r0
        L19:
            com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService r0 = X.C309360Bxj.LIZ()
            if (r0 == 0) goto L16
            X.0CHH r0 = r0.getGameOpenInfo()
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.LIZ
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CHG.LJ():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF() {
        /*
            boolean r0 = X.C309430Bxq.LJIIL()
            if (r0 == 0) goto L19
            com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService r0 = X.C309360Bxj.LIZ()
            if (r0 == 0) goto L16
            X.0o0U r0 = r0.getOpenPlatformAppInfo()
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.LIZIZ
        L14:
            if (r0 != 0) goto L18
        L16:
            java.lang.String r0 = X.C0CHG.LIZLLL
        L18:
            return r0
        L19:
            com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService r0 = X.C309360Bxj.LIZ()
            if (r0 == 0) goto L16
            X.0CHH r0 = r0.getGameOpenInfo()
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.LIZJ
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CHG.LJFF():java.lang.String");
    }

    public static void LJII(C0CHJ c0chj) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LJJZZI(linkedHashMap);
        if (LIZIZ > 0) {
            linkedHashMap.put("duration", String.valueOf((System.currentTimeMillis() - LIZIZ) / 1000));
            LIZIZ = 0L;
            linkedHashMap.put("play_mode", C297540Bef.LJIIIZ(31));
            if (c0chj == null || (str = c0chj.LIZIZ) == null) {
                str = "";
            }
            linkedHashMap.put("game_id", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link_duration", linkedHashMap, IRoom.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(boolean r7) {
        /*
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.lang.String r1 = "request_page"
            java.lang.String r0 = "interact_panel"
            r5.put(r1, r0)
            java.lang.String r1 = "game_id"
            java.lang.String r0 = LJ()
            r5.put(r1, r0)
            java.lang.String r1 = "danmu_name"
            java.lang.String r0 = LJFF()
            r5.put(r1, r0)
            java.lang.String r1 = "user_id"
            java.lang.String r0 = X.C307660Buz.LIZJ()
            r5.put(r1, r0)
            boolean r0 = X.C309430Bxq.LJIIL()
            if (r0 == 0) goto La5
            java.lang.String r1 = "anchor"
        L2f:
            java.lang.String r0 = "user_type"
            r5.put(r0, r1)
            boolean r0 = X.C309430Bxq.LJIIL()
            if (r0 == 0) goto L89
            X.0CAf r0 = X.InterfaceC309910Byc.n2
            r0.getClass()
            X.0Byc r0 = X.C313420CAf.LIZ()
            if (r0 == 0) goto La3
            X.0CAV r0 = r0.LJJIJIIJI()
            if (r0 == 0) goto La3
            int r0 = r0.getUserCount()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L53:
            r6 = 0
            if (r0 == 0) goto L87
            int r0 = r0.intValue()
        L5a:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "user_num"
            r5.put(r0, r1)
            java.lang.String r1 = X.C295200Bat.LIZ()
            java.lang.String r0 = "play_mode"
            r5.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r4 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            if (r7 == 0) goto L84
            java.lang.String r3 = "livesdk_danmu_seatcollapse_click"
        L74:
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r6] = r0
            r1 = 1
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r1] = r0
            r4.sendLog(r3, r5, r2)
            return
        L84:
            java.lang.String r3 = "livesdk_danmu_seatexpand_click"
            goto L74
        L87:
            r0 = 0
            goto L5a
        L89:
            X.0C7v r0 = X.InterfaceC309940Byf.o2
            r0.getClass()
            X.0Byf r0 = X.C312800C7v.LIZ()
            if (r0 == 0) goto La3
            X.0CAV r0 = r0.LJJIJIIJI()
            if (r0 == 0) goto La3
            int r0 = r0.getUserCount()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L53
        La3:
            r0 = 0
            goto L53
        La5:
            java.lang.String r1 = "guest"
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CHG.LJI(boolean):void");
    }

    @Override // X.InterfaceC1462520o3L
    public final void LIZIZ(String gameId, String gameName) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        LIZJ = gameId;
        LIZLLL = gameName;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", "interact_panel");
        linkedHashMap.put("game_id", gameId);
        linkedHashMap.put("danmu_name", gameName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickDanmuStartPlay: ");
        sb.append(linkedHashMap);
        ALogger.i("LinkMicGameLogUtil", StringBuilderCache.release(sb));
        MiddlewareLiveLogger.inst().sendLog("livesdk_danmu_startplay_click", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1462520o3L
    public final void LIZ(String gameId, String gameName, String pageType) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", "interact_panel");
        linkedHashMap.put("page_type", pageType);
        linkedHashMap.put("game_id", gameId);
        linkedHashMap.put("danmu_name", gameName);
        MiddlewareLiveLogger.inst().sendLog("livesdk_danmu_start_click", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1462520o3L
    public final void LIZJ(String gameId, String gameName, String pageType) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", "interact_panel");
        linkedHashMap.put("page_type", pageType);
        linkedHashMap.put("game_id", gameId);
        linkedHashMap.put("danmu_name", gameName);
        MiddlewareLiveLogger.inst().sendLog("livesdk_danmu_start_show", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1462520o3L
    public final void LIZLLL(String str, String str2, String str3, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", "interact_panel");
        linkedHashMap.put("game_id", LIZJ);
        linkedHashMap.put("danmu_name", LIZLLL);
        if (z) {
            linkedHashMap.put("result", "success");
        } else {
            linkedHashMap.put("result", "failed");
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("failed_reason", str);
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put("error_code", str2);
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("error_msg", str3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDanmuStartPlayRes: ");
        sb.append(linkedHashMap);
        ALogger.i("LinkMicGameLogUtil", StringBuilderCache.release(sb));
        MiddlewareLiveLogger.inst().sendLog("livesdk_danmu_start_res", linkedHashMap, IRoom.class, C274780Aj3.class);
    }
}
