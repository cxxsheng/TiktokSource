package X;

import android.text.TextUtils;
import com.bytedance.android.live.ktv.common.model.api.GuessWord;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.live.soloktv.model.EnterRtChorusRoomSource;
import com.bytedance.android.live.soloktv.model.PracticeSongModel;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PcA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652710PcA implements InterfaceC651360PZz {
    public static final C652710PcA LIZ = new C652710PcA();

    @Override // X.InterfaceC651360PZz
    public final void LJIL(boolean z) {
    }

    public static String LJJIII() {
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        String strLIZIZ;
        C653580PdZ.G.getClass();
        C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
        if (c653490PdQ == null || (c653900Pe5 = c653490PdQ.LIZ) == null || (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) == null || (strLIZIZ = c653890Pe4LIZIZ.LIZIZ()) == null) {
            return "";
        }
        return strLIZIZ;
    }

    public static String LJJIIZ() {
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        String strLIZJ;
        C653580PdZ.G.getClass();
        C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
        if (c653490PdQ == null || (c653900Pe5 = c653490PdQ.LIZ) == null || (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) == null || (strLIZJ = c653890Pe4LIZIZ.LIZJ()) == null) {
            return "";
        }
        return strLIZJ;
    }

    public static String LJJIIJ() {
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        C653580PdZ.G.getClass();
        C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
        if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null && c653890Pe4LIZIZ.LJII() != null) {
            return "clip";
        }
        return "full";
    }

    public static String LJJIIJZLJL() {
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        C660770PpA c660770PpALJIIIIZZ;
        String strLIZIZ;
        C653580PdZ.G.getClass();
        C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
        if (c653490PdQ == null || (c653900Pe5 = c653490PdQ.LIZ) == null || (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) == null || (c660770PpALJIIIIZZ = c653890Pe4LIZIZ.LJIIIIZZ()) == null || (strLIZIZ = c660770PpALJIIIIZZ.LIZIZ()) == null) {
            return "";
        }
        return strLIZIZ;
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIIIZZ() {
        HashMap map = new HashMap();
        map.put("live_type", C270760AcZ.LIZLLL());
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        map.put("is_solo_ktv", ProfileManager.VERSION);
        MiddlewareLiveLogger.inst().sendLog("livesdk_ksong_oppo_echo_setting_guide_click", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJJIJIIJIL() {
        MusicPanel value;
        String fromRequestType;
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        if (value != null) {
            LJJIFFI(value, map);
        }
        map.put("button_type", "play");
        if (value == null || (fromRequestType = value.getFromRequestType()) == null) {
            fromRequestType = "";
        }
        map.put("from_request_type", fromRequestType);
        LJJI(false, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_preview_click", map, IRoom.class);
    }

    public static void LJJJJI() {
        Long l;
        MusicPanel value;
        HashMap map = new HashMap();
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            LJJIFFI(value, map);
        }
        PracticeSongModel practiceSongModel = C652510Pbq.LIZ().i;
        if (practiceSongModel != null && (l = practiceSongModel.LIZIZ) != null) {
            map.put("session_id", String.valueOf(l.longValue()));
        }
        LJJII(map);
        LJJ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_play", map, IRoom.class);
    }

    public static void LJJII(Map map) {
        map.put("record_type", LJJIIJ());
    }

    public static void LJJ(HashMap map) {
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        SegmentSelectResult segmentSelectResultLJII;
        C653580PdZ.G.getClass();
        C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
        if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null && (segmentSelectResultLJII = c653890Pe4LIZIZ.LJII()) != null) {
            long jLIZLLL = segmentSelectResultLJII.LIZLLL();
            long jLIZIZ = segmentSelectResultLJII.LIZIZ() - jLIZLLL;
            map.put("clip_start_time", String.valueOf(jLIZLLL));
            map.put("clip_duration", String.valueOf(jLIZIZ));
        }
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIJJLI(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        MiddlewareLiveLogger.inst().sendLog("song_feedback_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", requestPage)), IRoom.class, C274780Aj3.class);
    }

    public static void LJJIJIL(String btnType) {
        MusicPanel value;
        String fromRequestType;
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        HashMap map = new HashMap();
        if (value != null) {
            LJJIFFI(value, map);
        }
        map.put("button_type", btnType);
        if (value == null || (fromRequestType = value.getFromRequestType()) == null) {
            fromRequestType = "";
        }
        map.put("from_request_type", fromRequestType);
        LJJII(map);
        LJJI(false, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_record_song_click", map, IRoom.class);
    }

    public static void LJJJ(String btnType) {
        MusicPanel value;
        C652510Pbq c652510Pbq = C653580PdZ.G;
        c652510Pbq.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        HashMap map = new HashMap();
        if (value != null) {
            LJJIFFI(value, map);
        }
        c652510Pbq.getClass();
        String str = C652510Pbq.LIZ().l;
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        map.put("button_type", btnType);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_clip_page_button_click", map, IRoom.class);
    }

    public static void LJJJJIZL(String leaveType) {
        String fromRequestType;
        MusicPanel value;
        Long l;
        MusicPanel value2;
        Intrinsics.checkNotNullParameter(leaveType, "leaveType");
        HashMap map = new HashMap();
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null && (value2 = interfaceC1162704ZyAl1.getValue()) != null) {
            LJJIFFI(value2, map);
        }
        map.put("duration", String.valueOf(C652510Pbq.LIZ().D));
        C652510Pbq.LIZ().D = 0L;
        PracticeSongModel practiceSongModel = C652510Pbq.LIZ().i;
        if (practiceSongModel != null && (l = practiceSongModel.LIZIZ) != null) {
            map.put("session_id", String.valueOf(l.longValue()));
        }
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl12 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl12 == null || (value = interfaceC1162704ZyAl12.getValue()) == null || (fromRequestType = value.getFromRequestType()) == null) {
            fromRequestType = "";
        }
        map.put("from_request_type", fromRequestType);
        map.put("leave_type", leaveType);
        LJJI(false, map);
        LJJII(map);
        LJJ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_play_duration", map, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIZILJ(String userType, String str) {
        Intrinsics.checkNotNullParameter(userType, "userType");
    }

    @Override // X.InterfaceC651360PZz
    public final void LIZJ(String userId, String enterFrom) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIIZ(String userId, String enterFrom) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIL(String tag, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    public static void LJJIJIIJI(MusicPanel music, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(music, "music");
        HashMap map = new HashMap();
        LJJIFFI(music, map);
        map.put("button_type", "begin");
        map.put("from_request_type", music.getFromRequestType());
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_auto_begin", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_view_song_click", map, IRoom.class);
    }

    public static void LJJIL(MusicPanel musicPanel, String str) {
        HashMap map = new HashMap();
        if (musicPanel != null) {
            LJJIFFI(musicPanel, map);
            map.put("from_request_type", musicPanel.getFromRequestType());
        }
        if (str == null) {
            str = "";
        }
        map.put("click_page", str);
        LJJI(false, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_return_click", map, IRoom.class);
    }

    public static void LJJJJ(MusicPanel music, String clickPage) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(clickPage, "clickPage");
        HashMap map = new HashMap();
        map.put("from_request_type", music.getFromRequestType());
        LJJIFFI(music, map);
        map.put("click_page", clickPage);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_save_cancel_click", map, IRoom.class);
    }

    public static void LJJI(boolean z, HashMap map) {
        String str;
        String str2;
        String str3;
        String str4;
        C653580PdZ.G.getClass();
        C655530Pgi c655530Pgi = C652510Pbq.LIZ().h;
        String str5 = "";
        if (c655530Pgi == null || (str = c655530Pgi.LIZLLL) == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            C655530Pgi c655530Pgi2 = C652510Pbq.LIZ().h;
            if (c655530Pgi2 == null || (str4 = c655530Pgi2.LIZLLL) == null) {
                str4 = "";
            }
            map.put("live_type", str4);
        }
        if (z) {
            String str6 = C652510Pbq.LIZ().l;
            if (str6 == null) {
                str6 = "";
            }
            map.put("enter_from", str6);
        }
        C655530Pgi c655530Pgi3 = C652510Pbq.LIZ().h;
        if (c655530Pgi3 == null || (str2 = c655530Pgi3.LJ) == null) {
            str2 = "";
        }
        if (!TextUtils.isEmpty(str2)) {
            C655530Pgi c655530Pgi4 = C652510Pbq.LIZ().h;
            if (c655530Pgi4 != null && (str3 = c655530Pgi4.LJ) != null) {
                str5 = str3;
            }
            map.put("function_type2", str5);
        }
    }

    public static void LJJIFFI(MusicPanel music, HashMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(music, "music");
        map.put("song_id", String.valueOf(music.getMusic().LJIILIIL()));
        String strLJIJJ = music.getMusic().LJIJJ();
        String str = "";
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        map.put("song_name", strLJIJJ);
        String strLJIIJ = music.getMusic().LJIIJ();
        if (strLJIIJ != null) {
            str = strLJIIJ;
        }
        map.put("singer", str);
        map.put("from_request_type", music.getFromRequestType());
    }

    @Override // X.InterfaceC651360PZz
    public final void LJ(int i, GuessWord guessWord) {
        Intrinsics.checkNotNullParameter(guessWord, "guessWord");
        HashMap map = new HashMap();
        map.put("word_source", "sug");
        map.put("word_position", String.valueOf(i));
        map.put("word_content", guessWord.getContent());
        map.put("group_id", guessWord.getGroupId());
        map.put("impr_id", guessWord.getImprId());
        MiddlewareLiveLogger.inst().sendLogWithPrefixCheck("trending_words_click", false, map, new Object[0]);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJI(int i, GuessWord guessWord) {
        Intrinsics.checkNotNullParameter(guessWord, "guessWord");
        HashMap map = new HashMap();
        map.put("word_source", "sug");
        map.put("word_position", String.valueOf(i));
        map.put("word_content", guessWord.getContent());
        map.put("group_id", guessWord.getGroupId());
        map.put("impr_id", guessWord.getImprId());
        MiddlewareLiveLogger.inst().sendLogWithPrefixCheck("trending_words_show", false, map, new Object[0]);
    }

    public static void LJJJIL(String tabName, String pageFrom, String mainTab) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(pageFrom, "pageFrom");
        Intrinsics.checkNotNullParameter(mainTab, "mainTab");
        HashMap map = new HashMap();
        map.put("tab_name", tabName);
        map.put("page_from", pageFrom);
        map.put("main_tab", mainTab);
        LJJI(false, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_request_song_show", map, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LIZIZ(String str, String content, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("first_feedback", str);
        linkedHashMap.put("second_feedback", content);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_chat_feedback_success", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJJ(java.lang.String r5, java.lang.String r6, int r7) {
        /*
            r0 = r7 & 1
            r2 = 0
            if (r0 == 0) goto L8b
            X.0Pbq r0 = X.C653580PdZ.G
            r0.getClass()
            X.0PdZ r0 = X.C652510Pbq.LIZ()
            X.04Zy r0 = r0.al1()
            if (r0 == 0) goto L8b
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.livesdk.message.model.MusicPanel r1 = (com.bytedance.android.livesdk.message.model.MusicPanel) r1
        L1a:
            r0 = r7 & 4
            if (r0 == 0) goto L1f
            r6 = r2
        L1f:
            java.lang.String r0 = "btnType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            if (r1 == 0) goto L2e
            LJJIFFI(r1, r4)
        L2e:
            java.lang.String r2 = ""
            if (r1 == 0) goto L38
            java.lang.String r1 = r1.getFromRequestType()
            if (r1 != 0) goto L39
        L38:
            r1 = r2
        L39:
            java.lang.String r0 = "from_request_type"
            r4.put(r0, r1)
            X.0Pbq r0 = X.C653580PdZ.G
            r0.getClass()
            X.0PdZ r0 = X.C652510Pbq.LIZ()
            java.lang.String r0 = r0.l
            if (r0 == 0) goto L4c
            r2 = r0
        L4c:
            java.lang.String r0 = "enter_from"
            r4.put(r0, r2)
            java.lang.String r0 = "button_type"
            r4.put(r0, r5)
            if (r6 != 0) goto L5c
            java.lang.String r6 = LJJIII()
        L5c:
            java.lang.String r0 = "mv_type"
            r4.put(r0, r6)
            java.lang.String r1 = LJJIIZ()
            java.lang.String r0 = "mv_id"
            r4.put(r0, r1)
            java.lang.String r1 = LJJIIJZLJL()
            java.lang.String r0 = "template_type"
            r4.put(r0, r1)
            LJJII(r4)
            r3 = 0
            LJJI(r3, r4)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r1[r3] = r0
            java.lang.String r0 = "livesdk_solo_enter_video_background_editpage_click"
            r2.sendLog(r0, r4, r1)
            return
        L8b:
            r1 = r2
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C652710PcA.LJJJJJ(java.lang.String, java.lang.String, int):void");
    }

    public static void LJJIJ(long j, String str, float f, long j2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("speed", String.valueOf(f));
        linkedHashMap.put("template_type", String.valueOf(str));
        linkedHashMap.put("video_duration", String.valueOf(j));
        linkedHashMap.put("export_duration", String.valueOf(j2));
        MiddlewareLiveLogger.inst().sendLog("ttlive_solo_ktv_export_success", linkedHashMap, new Object[0]);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJFF(String userType, String source, String str, String str2) {
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map = new HashMap();
        map.put("user_type", userType);
        map.put("source", source);
        if (str != null) {
            map.put("sub_tab", str);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_request_search", map, new Object[0]);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIJI(String searchContent, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(searchContent, "searchContent");
        HashMap map = new HashMap();
        map.put("search_content", searchContent);
        if (str != null) {
            map.put("search_content_type", str);
        }
        map.put("sub_tab", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_request_search_click", map, IRoom.class);
    }

    public static void LJJIJL(MusicPanel music, String pageFrom, String pageStatus, String loadingDuration) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(pageFrom, "pageFrom");
        Intrinsics.checkNotNullParameter(pageStatus, "pageStatus");
        Intrinsics.checkNotNullParameter(loadingDuration, "loadingDuration");
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(pageStatus)) {
            map.put("page_status", pageStatus);
        }
        if (!TextUtils.isEmpty(loadingDuration)) {
            map.put("loading_duration", loadingDuration);
        }
        LJJIFFI(music, map);
        map.put("page_from", pageFrom);
        map.put("from_request_type", music.getFromRequestType());
        LJJI(false, map);
        LJJII(map);
        LJJ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_record_song_show", map, IRoom.class);
    }

    public static void LJJIJLIJ(MusicPanel music, String clickType, String str, String str2) {
        String strOb0;
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        HashMap map = new HashMap();
        LJJIFFI(music, map);
        map.put("click_type", clickType);
        LJJI(false, map);
        if (Intrinsics.areEqual(music.getFromRequestType(), "搜索")) {
            SoloKtvOrderSongDataContext.e.getClass();
            InterfaceC655600Pgp interfaceC655600PgpLIZJ = SoloKtvOrderSongDataContext.Companion.LIZJ();
            if (interfaceC655600PgpLIZJ == null || (strOb0 = interfaceC655600PgpLIZJ.Ob0()) == null) {
                strOb0 = "";
            }
            map.put("from_request_type", strOb0);
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            map.put("to_room_id", String.valueOf(str));
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str2)) {
            map.put("to_anchor_id", String.valueOf(str2));
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_request_single_song_click", map, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LIZLLL(String requestPage, String songName, String singerName, String feedback) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(singerName, "singerName");
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        MiddlewareLiveLogger.inst().sendLog("song_feedback_success", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", requestPage), TuplesKt.to("song_name", songName), TuplesKt.to("singer_name", singerName), TuplesKt.to("feedback", feedback)), IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIILLIIL(String requestPage, String eventPage, String iconType, String str, String isResourceInfo) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        Intrinsics.checkNotNullParameter(isResourceInfo, "isResourceInfo");
    }

    public static void LJJJI(MusicPanel music, String result, String str, long j, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            j = -1;
        }
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(result, "result");
        HashMap map = new HashMap();
        map.put("from_request_type", music.getFromRequestType());
        LJJIFFI(music, map);
        map.put("result", result);
        if (str == null) {
            str = "";
        }
        map.put("fail_reason", str);
        LJJI(false, map);
        if (j != -1) {
            map.put("duration", String.valueOf(j));
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_request_single_song_result", map, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIILJJIL(String searchWord, String liveType, String roomType, boolean z, boolean z2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        HashMap map = new HashMap();
        map.put("live_type", liveType);
        map.put("room_type", roomType);
        map.put("search_word", searchWord);
        if (z) {
            str = "recent";
        } else {
            str = "frequent";
        }
        map.put("word_type", str);
        map.put("function", "audience_sing");
        if (z2) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_anchor", str2);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJII(MusicPanel musicPanel, String fromRequestType, String enterFrom, HashMap<String, String> map, String str) {
        KtvMusic music;
        List<C262010A8m> listLJJIIJ;
        C262010A8m c262010A8m;
        List<C2519009nF> list;
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        HashMap map2 = new HashMap();
        if (musicPanel != null) {
            map2.put("from_request_type", musicPanel.getFromRequestType());
            LJJIFFI(musicPanel, map2);
        }
        LJJI(false, map2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_request_single_song_show", map2, IRoom.class);
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && (listLJJIIJ = music.LJJIIJ()) != null && (c262010A8m = (C262010A8m) CollectionsKt___CollectionsKt.getOrNull(listLJJIIJ, 0)) != null && (list = c262010A8m.e) != null && (!list.isEmpty())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map2);
            linkedHashMap.put("tab_name", fromRequestType);
            EnterRtChorusRoomSource enterRtChorusRoomSource = EnterRtChorusRoomSource.SOLO_KTV_PAGE;
            linkedHashMap.put("enter_from_merge", enterRtChorusRoomSource.getPair().getFirst());
            linkedHashMap.put("enter_method", enterRtChorusRoomSource.getPair().getSecond());
            MiddlewareLiveLogger.inst().sendLog("livesdk_live_show", linkedHashMap, IRoom.class, new C274780Aj3());
        }
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIJJ(String liveType, String roomType, String effectName, String functionType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
    }

    public static void LJJIIZI(long j, String songName, String singer, String fromRequestType, String enterFrom, String eventPage, String eventType) {
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(singer, "singer");
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("song_id", String.valueOf(j));
        linkedHashMap.put("song_name", songName);
        linkedHashMap.put("enter_from", enterFrom);
        linkedHashMap.put("event_page", eventPage);
        linkedHashMap.put("event_type", eventType);
        linkedHashMap.put("effect_type", eventType);
        linkedHashMap.put("singer", singer);
        linkedHashMap.put("from_request_type", fromRequestType);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_audio_effect_click", linkedHashMap, new Object[0]);
    }

    @Override // X.InterfaceC651360PZz
    public final void LIZ(String liveType, String roomType, Boolean bool, Boolean bool2, String str, String str2, String str3, Boolean bool3) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
    }

    public static void LJJJJJL(long j, String songName, String enterFrom, String eventPage, int i, int i2, Integer num, Integer num2, int i3) {
        if ((i3 & 64) != 0) {
            num = null;
        }
        if ((i3 & 128) != 0) {
            num2 = null;
        }
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("song_id", String.valueOf(j));
        linkedHashMap.put("song_name", songName);
        linkedHashMap.put("enter_from", enterFrom);
        linkedHashMap.put("event_page", eventPage);
        linkedHashMap.put("vocal_volume", String.valueOf(i));
        linkedHashMap.put("bgm_volume", String.valueOf(i2));
        if (num != null) {
            num.intValue();
            linkedHashMap.put("is_score", num.toString());
        }
        if (num2 != null) {
            num2.intValue();
            linkedHashMap.put("vocal_bgm_time", num2.toString());
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_tune_set", linkedHashMap, new Object[0]);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIILIIL(String liveType, String roomType, String source, String content, boolean z, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(content, "content");
        HashMap map = new HashMap();
        map.put("function", "audience_sing");
        map.put("source", source);
        map.put("search_content", content);
        if (str != null) {
            map.put("search_content_type", str);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_request_search_success", map, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIILL(long j, Integer num, String liveType, String roomType, String buttonActionType, String userType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(buttonActionType, "buttonActionType");
        Intrinsics.checkNotNullParameter(userType, "userType");
        HashMap map = new HashMap();
        map.put("button_action_type", buttonActionType);
        map.put("ksong_id", String.valueOf(j));
        if (num != null) {
            map.put("song_top_n", String.valueOf(num.intValue()));
        }
        if (str2 != null) {
            map.put("search_id", str2);
        }
        if (str3 != null) {
            map.put("request_id", str3);
        }
        if (str != null) {
            map.put("from_request_type", str);
        }
        map.put("search_result_id", String.valueOf(j));
    }

    public static void LJJJJL(long j, String songName, String enterFrom, String eventPage, int i, int i2, Integer num, Integer num2, int i3) {
        String fromRequestType;
        MusicPanel value;
        if ((i3 & 64) != 0) {
            num = null;
        }
        if ((i3 & 128) != 0) {
            num2 = null;
        }
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        HashMap map = new HashMap();
        map.put("song_id", String.valueOf(j));
        map.put("song_name", songName);
        map.put("enter_from", enterFrom);
        map.put("event_page", eventPage);
        map.put("vocal_volume", String.valueOf(i));
        map.put("bgm_volume", String.valueOf(i2));
        if (num != null) {
            num.intValue();
            map.put("is_score", num.toString());
        }
        if (num2 != null) {
            num2.intValue();
            map.put("vocal_bgm_time", num2.toString());
        }
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 == null || (value = interfaceC1162704ZyAl1.getValue()) == null || (fromRequestType = value.getFromRequestType()) == null) {
            fromRequestType = "";
        }
        map.put("from_request_type", fromRequestType);
        LJJI(false, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_tune_show", map, new Object[0]);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIJ(String anchorId, long j, String liveType, String roomType, String functionType, long j2, boolean z, String tuneType, int i, int i2, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        Intrinsics.checkNotNullParameter(tuneType, "tuneType");
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIJJI(MusicPanel musicPanel, String enterFrom, String userType, String songName, long j, String fromRequestType, boolean z, String artistId, String artistName, HashMap<String, String> map, String str, String str2, Integer num, String str3, String str4, Boolean bool) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(artistId, "artistId");
        Intrinsics.checkNotNullParameter(artistName, "artistName");
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIJ(String buttonType, String liveType, String roomType, String functionType, String requestPage, String songName, long j, String userType, String fromRequestType, String artistId, String artistName, HashMap<String, String> map, String str, String str2, String str3, Boolean bool, Boolean bool2, MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(artistId, "artistId");
        Intrinsics.checkNotNullParameter(artistName, "artistName");
    }
}
