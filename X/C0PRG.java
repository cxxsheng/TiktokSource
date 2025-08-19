package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.ktv.common.util.MusicInfoError;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PRG, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PRG extends C0PQC implements InterfaceC649400PSl {
    public static boolean LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static final C0PRG LIZIZ = new C0PRG();
    public static final String LJFF = "err_path";
    public static final boolean LJI = ((Boolean) C668970Q5s.LLLZZIL.getValue(null, C668970Q5s.LIZ[219])).booleanValue();
    public static final String LJII = "err_path_paid_check";
    public static final String LJIIIIZZ = "same_music";
    public static final String LJIIIZ = "node_timeout";
    public static final String LJIIJ = "param_error";
    public static final Map<Long, Long> LJIIJJI = new LinkedHashMap();
    public static final C0PRI LJIIL = new C0PRI();
    public static final C0PRH LJIILIIL = new C0PRH();

    public final void LJJIZ(long j) {
        LJJIIZI(LinkMonitorData.BusinessMidiStatus, C0PQC.LJJ(j, new JSONObject()));
    }

    public static void LJJIIJZLJL(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObjectPut = new JSONObject().put("source", source);
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessAdjustToneButtonClick;
        Intrinsics.checkNotNull(jSONObjectPut);
        LJJIIZI(linkMonitorData, jSONObjectPut);
    }

    @Override // X.InterfaceC649400PSl
    public final void LJ(String keyword) throws JSONException {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        JSONObject jSONObjectPut = new JSONObject().put("keyword", keyword);
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessSearch;
        Intrinsics.checkNotNull(jSONObjectPut);
        LJJIIZI(linkMonitorData, jSONObjectPut);
    }

    public static void LJJJI(Map extraParams) throws JSONException {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : extraParams.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        LJJIIZI(LinkMonitorData.BusinessPanelAction, jSONObject);
    }

    @Override // X.InterfaceC649400PSl
    public final void LJII(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        JSONObject jSONObjectLJJ = C0PQC.LJJ(musicPanel.getMusic().LJIILIIL(), new JSONObject());
        String strLJIJJ = musicPanel.getMusic().LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        LJJIIZI(LinkMonitorData.BusinessFavoriteSong, C0PQC.LJJI(strLJIJJ, jSONObjectLJJ));
    }

    public static void LJJIJLIJ(long j) throws JSONException {
        Long lValueOf;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null && (curState = value.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null) {
            lValueOf = Long.valueOf(music.LJIILIIL());
        } else {
            lValueOf = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (lValueOf != null) {
            C0PQC.LJJ(lValueOf.longValue(), jSONObject);
        }
        BaseMonitor.LJIILIIL(jSONObject, "delta", j);
        LJJIIZI(LinkMonitorData.BusinessLyricsShowInvalid, jSONObject);
    }

    public final void LJJJJJL(MusicPanel musicPanel) throws JSONException {
        String str;
        int iLJIJJ;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        JSONObject jSONObjectLJJ = C0PQC.LJJ(musicPanel.getMusic().LJIILIIL(), new JSONObject());
        List<String> listLJIILLIIL = musicPanel.getMusic().LJIILLIIL();
        if (listLJIILLIIL != null && !listLJIILLIIL.isEmpty()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        BaseMonitor.LJIILJJIL(jSONObjectLJJ, "hasLyric", str);
        KtvContext.L1.getClass();
        if (C0PWP.LJIIIZ()) {
            iLJIJJ = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().LJIIJJI();
        } else {
            iLJIJJ = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIJJ(C270760AcZ.LJIIIIZZ());
        }
        BaseMonitor.LJIIL(jSONObjectLJJ, "audioRoute", iLJIJJ);
        LJJIIZI(LinkMonitorData.BusinessMusicStartSing, jSONObjectLJJ);
        LIZLLL(musicPanel, "start_sing", null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJJJJLI(java.lang.String r2) {
        /*
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1573175220: goto L5a;
                case -1017267399: goto L4f;
                case -980878517: goto L44;
                case -451847020: goto L39;
                case -251973555: goto L2e;
                case 278176884: goto L23;
                case 450050607: goto L18;
                case 825102518: goto Ld;
                default: goto Lc;
            }
        Lc:
            return r2
        Ld:
            java.lang.String r0 = "choose_api_success"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "success"
            return r2
        L18:
            java.lang.String r0 = "choose_check_permission_fail"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "check_auth_permission_failed"
            return r2
        L23:
            java.lang.String r0 = "choose_download_success"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "download_success"
            return r2
        L2e:
            java.lang.String r0 = "choose_download_fail"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "download_failed"
            return r2
        L39:
            java.lang.String r0 = "start_choose"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "start"
            return r2
        L44:
            java.lang.String r0 = "choose_api_fail"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "api_fail"
            return r2
        L4f:
            java.lang.String r0 = "choose_song_limit"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "song_limt"
            return r2
        L5a:
            java.lang.String r1 = "start_sing"
            boolean r0 = r2.equals(r1)
            if (r0 == 0) goto Lc
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PRG.LJJJJLI(java.lang.String):java.lang.String");
    }

    public static void LJJJ(String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObjectPut = new JSONObject().put("source", source).put("isFirst", z);
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessOrderSongPanelShow;
        Intrinsics.checkNotNull(jSONObjectPut);
        LJJIIZI(linkMonitorData, jSONObjectPut);
    }

    @JvmStatic
    public static final void LJJIIZ(LinkMonitorData data, Map<String, String> map) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        LJJIIZI(data, jSONObject);
    }

    public static void LJJIJIIJIL(MusicPanel musicPanel, float f) throws JSONException {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        JSONObject jSONObjectLJJ = C0PQC.LJJ(musicPanel.getMusic().LJIILIIL(), new JSONObject());
        BaseMonitor.LJIIJJI(jSONObjectLJJ, "ratio", f);
        LJJIIZI(LinkMonitorData.BusinessMusicFinishSing, jSONObjectLJJ);
    }

    @Override // X.InterfaceC649400PSl
    public final void LJIIIZ(KtvMusic ktvMusic, MusicInfoError errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        if (ktvMusic == null) {
            return;
        }
        JSONObject jSONObjectLJJ = C0PQC.LJJ(ktvMusic.LJIILIIL(), new JSONObject());
        String strLJIJJ = ktvMusic.LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        LJJIIZI(LinkMonitorData.BusinessMusicInfoStatus, C0PQC.LJIJJ(errorInfo.getErrorMsg(), C0PQC.LJIJI(C0PQC.LJJI(strLJIJJ, jSONObjectLJJ), Integer.valueOf(errorInfo.getErrorCode()))));
    }

    public static void LJJIII(MusicPanel musicPanel, String interuptPath) throws JSONException {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(interuptPath, "interuptPath");
        if (C668970Q5s.LJIILIIL()) {
            C0PRI c0pri = LJIIL;
            C0PRQ c0prq = new C0PRQ(musicPanel, MapsKt__MapsKt.hashMapOf(TuplesKt.to(LJFF, interuptPath)));
            c0pri.getClass();
            LIZIZ.getClass();
            c0pri.LIZ(c0prq, LJJJJLI("choose_song_path_interrupt"));
            return;
        }
        LJJIIJ(musicPanel, "choose_song_path_interrupt", MapsKt__MapsKt.hashMapOf(TuplesKt.to(LJFF, interuptPath)));
    }

    @JvmStatic
    public static final void LJJIIZI(LinkMonitorData data, JSONObject extra) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LIZIZ.getClass();
        C648800PQd.LIZ(extra);
        C0CKT.LJIJJLI(C0CKT.LIZ, data, extra, LiveTracingMonitor.EventModule.KTV, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("businessName:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(extra);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0PRG.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    @JvmStatic
    public static final void LJJIJIIJI(long j, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (Intrinsics.areEqual(path, "start_cut")) {
            LIZJ = true;
            LJ = j;
            LIZLLL = System.currentTimeMillis();
        } else if (!LIZJ) {
            return;
        }
        if (LIZLLL != 0 && System.currentTimeMillis() - LIZLLL > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            LIZJ = false;
            LIZLLL = 0L;
            LJ = 0L;
            return;
        }
        C0PRG c0prg = LIZIZ;
        JSONObject jSONObject = new JSONObject();
        c0prg.getClass();
        JSONObject jSONObjectLJJIFFI = C0PQC.LJJIFFI(path, C0PQC.LJJ(j, jSONObject));
        if (!Intrinsics.areEqual(path, "start_cut")) {
            C0PQC.LJIJ(System.currentTimeMillis() - LIZLLL, jSONObjectLJJIFFI);
        }
        LJJIIZI(LinkMonitorData.BusinessCutMusicPath, jSONObjectLJJIFFI);
        if (Intrinsics.areEqual(path, "cut_api_fail")) {
            LIZJ = false;
            LIZLLL = 0L;
            LJ = 0L;
        } else {
            if (!Intrinsics.areEqual(path, "cut_music_list_change")) {
                return;
            }
            LIZJ = false;
            LIZLLL = 0L;
            LJ = 0L;
        }
    }

    public static void LJJIJL(List list, KtvMusic ktvMusic) {
        long jLJIILIIL;
        String strLJIJJ;
        int size;
        List<String> listLJIILLIIL;
        String str;
        JSONObject jSONObject = new JSONObject();
        if (ktvMusic != null) {
            jLJIILIIL = ktvMusic.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        JSONObject jSONObjectLJJ = C0PQC.LJJ(jLJIILIIL, jSONObject);
        String str2 = "";
        if (ktvMusic == null || (strLJIJJ = ktvMusic.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        JSONObject jSONObjectLJJI = C0PQC.LJJI(strLJIJJ, jSONObjectLJJ);
        if (ktvMusic != null && (listLJIILLIIL = ktvMusic.LJIILLIIL()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIILLIIL)) != null) {
            str2 = str;
        }
        C0PQC.LJIL(str2, jSONObjectLJJI);
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "lyrics_size", String.valueOf(size));
        LJJIIZI(LinkMonitorData.BusinessLyricsRender, jSONObject);
    }

    public static void LJJJIL(MusicPanel musicPanel, String curPath) throws JSONException {
        long jLJIILIIL;
        Intrinsics.checkNotNullParameter(curPath, "curPath");
        JSONObject jSONObjectPut = new JSONObject().put("cur_path", curPath);
        if (musicPanel != null) {
            C0PRG c0prg = LIZIZ;
            Intrinsics.checkNotNull(jSONObjectPut);
            KtvMusic music = musicPanel.getMusic();
            if (music != null) {
                jLJIILIIL = music.LJIILIIL();
            } else {
                jLJIILIIL = 0;
            }
            c0prg.getClass();
            JSONObject jSONObjectLJJ = C0PQC.LJJ(jLJIILIIL, jSONObjectPut);
            String strLJIJJ = musicPanel.getMusic().LJIJJ();
            if (strLJIJJ == null) {
                strLJIJJ = "";
            }
            C0PQC.LJIIZILJ(musicPanel, C0PQC.LJJI(strLJIJJ, jSONObjectLJJ));
        }
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessReportMidiScore;
        Intrinsics.checkNotNull(jSONObjectPut);
        LJJIIZI(linkMonitorData, jSONObjectPut);
    }

    @Override // X.InterfaceC649400PSl
    public final void LIZ(long j, long j2, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LJJIIZI(LinkMonitorData.BusinessLyricsDownloadSuccess, C0PQC.LJIL(url, C0PQC.LJJ(j, new JSONObject())));
    }

    public static void LJJIJIL(MusicPanel musicPanel, String path, HashMap map) throws JSONException {
        Intrinsics.checkNotNullParameter(path, "path");
        if (musicPanel != null) {
            C0PRG c0prg = LIZIZ;
            LinkMonitorData linkMonitorData = LinkMonitorData.BusinessChooseSongPath;
            c0prg.getClass();
            LJJIJ(linkMonitorData, path, musicPanel, map);
            if (C668970Q5s.LJIILIIL()) {
                LJIIL.LJFF(path, new C0PRQ(musicPanel, map));
            } else {
                LJJIJ(LinkMonitorData.BusinessMultiKtvChooseSongPath, path, musicPanel, map);
            }
        }
    }

    public static void LJJJJIZL(C0PRG c0prg, long j, String process) {
        c0prg.getClass();
        Intrinsics.checkNotNullParameter(process, "process");
        if (((Boolean) C0Q6W.u.getValue(null, C0Q6W.LIZ[252])).booleanValue()) {
            LJIILIIL.LJ(process, new C608802Ix(j, null));
        }
    }

    public static void LJJJJJ(C0PRG c0prg, MusicPanel musicPanel, String process) {
        c0prg.getClass();
        Intrinsics.checkNotNullParameter(process, "process");
        if (((Boolean) C0Q6W.u.getValue(null, C0Q6W.LIZ[252])).booleanValue() && musicPanel != null) {
            LJIILIIL.LJ(process, new C608802Ix(musicPanel.getMusicId(), null));
        }
    }

    @Override // X.InterfaceC649400PSl
    public final void LIZLLL(MusicPanel musicPanel, String path, HashMap map) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        LJJIJ(LinkMonitorData.BusinessChooseSongPath, path, musicPanel, map);
        if (C668970Q5s.LJIILIIL()) {
            LJIIL.LJFF(path, new C0PRQ(musicPanel, map));
        } else {
            LJJIJ(LinkMonitorData.BusinessMultiKtvChooseSongPath, path, musicPanel, map);
        }
    }

    public static void LJJIIJ(MusicPanel musicPanel, String originPath, HashMap map) throws JSONException {
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        JSONObject jSONObjectLJJ = C0PQC.LJJ(musicPanel.getMusic().LJIILIIL(), new JSONObject());
        String strLJIJJ = musicPanel.getMusic().LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        JSONObject jSONObjectLJJIFFI = C0PQC.LJJIFFI(originPath, C0PQC.LJJI(strLJIJJ, jSONObjectLJJ));
        C0PQC.LJJII(originPath, jSONObjectLJJIFFI);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObjectLJJIFFI.put((String) entry.getKey(), entry.getValue());
            }
        }
        LJJIIZI(LinkMonitorData.BusinessMultiKtvChooseSongPath, jSONObjectLJJIFFI);
    }

    @Override // X.InterfaceC649400PSl
    public final void LIZJ(long j, String page, Map extraParams) throws JSONException {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        JSONObject jSONObjectPut = new JSONObject().put("page", page);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        JSONObject jSONObjectLJIJ = C0PQC.LJIJ(j, jSONObjectPut);
        for (Map.Entry entry : extraParams.entrySet()) {
            jSONObjectLJIJ.put((String) entry.getKey(), entry.getValue());
        }
        LJJIIZI(LinkMonitorData.BusinessFirstFrameTime, jSONObjectLJIJ);
    }

    public final void LJJIL(LinkMonitorData data, IMessage msg, JSONObject extra) {
        long messageId;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullExpressionValue(extra.put("message_id", String.valueOf(msg.getMessageId())), "put(...)");
        if (msg instanceof IBaseLiveMessage) {
            ICommonMessageData baseMessage = ((IBaseLiveMessage) msg).getBaseMessage();
            if (baseMessage != null) {
                messageId = baseMessage.getMessageId();
            } else {
                messageId = 0;
            }
            Intrinsics.checkNotNullExpressionValue(extra.put("server_message_name", String.valueOf(messageId)), "put(...)");
        }
        C648800PQd.LIZ(extra);
        C0CKT.LJIJJLI(C0CKT.LIZ, data, extra, LiveTracingMonitor.EventModule.KTV, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on Message:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(extra);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0PRG.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    public static void LJJJJL(long j, String lyricsUrl, int i, C0PYC info) {
        Intrinsics.checkNotNullParameter(lyricsUrl, "lyricsUrl");
        Intrinsics.checkNotNullParameter(info, "info");
        LJJIIZI(LinkMonitorData.BusinessLyricsParseStatusFail, C0PQC.LJIJJ(info.LIZIZ, C0PQC.LJIJI(C0PQC.LJIJJLI(i, C0PQC.LJIL(lyricsUrl, C0PQC.LJJ(j, new JSONObject()))), Integer.valueOf(info.LIZ))));
    }

    @Override // X.InterfaceC649400PSl
    public final void LJFF(int i, long j, String url, String errorMsg) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LJJIIZI(LinkMonitorData.BusinessLyricsDownloadFail, C0PQC.LJIJI(C0PQC.LJIJJ(errorMsg, C0PQC.LJIL(url, C0PQC.LJJ(j, new JSONObject()))), Integer.valueOf(i)));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    @Override // X.InterfaceC649400PSl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(long r8, com.bytedance.android.livesdk.message.model.MusicPanel r10, java.lang.String r11, java.lang.String r12) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r6 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r6)
            java.lang.String r0 = "downloadUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            if (r10 != 0) goto Ld
            return
        Ld:
            java.lang.String r0 = "full_track"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 == 0) goto L58
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r10.getMusic()
            X.0AXg r0 = r0.LJIIL()
            if (r0 == 0) goto L6d
            long r1 = r0.LIZJ
        L21:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r10.getMusic()
            long r3 = r0.LJIILIIL()
            org.json.JSONObject r3 = X.C0PQC.LJJ(r3, r5)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            org.json.JSONObject r4 = r3.put(r6, r11)
            java.lang.String r3 = "put(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            java.lang.String r0 = "audio_id"
            org.json.JSONObject r1 = r4.put(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.String r0 = "download _url"
            org.json.JSONObject r1 = r1.put(r0, r12)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData r0 = com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData.BusinessMusicDownloadStatusSuccess
            LJJIIZI(r0, r1)
            return
        L58:
            java.lang.String r0 = "accompaniment_track"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 == 0) goto L6d
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r10.getMusic()
            X.0AXg r0 = r0.LJIIIZ()
            if (r0 == 0) goto L6d
            long r1 = r0.LIZJ
            goto L21
        L6d:
            r1 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PRG.LIZIZ(long, com.bytedance.android.livesdk.message.model.MusicPanel, java.lang.String, java.lang.String):void");
    }

    @Override // X.InterfaceC649400PSl
    public final void LJI(LinkMonitorData data, long j, Throwable th, JSONObject extra) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C648800PQd.LIZ(extra);
        C0CKT.LIZ.LJJ(data, LiveTracingMonitor.EventModule.KTV, j, th, extra, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api call fail:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(extra);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0PRG.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC649400PSl
    public final void LJIIJ(LinkMonitorData data, long j, String logId, JSONObject extra) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C648800PQd.LIZ(extra);
        C0CKT.LJJIFFI(data, LiveTracingMonitor.EventModule.KTV, j, logId, extra, 96);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api call success:");
        sb.append(data.getEventTypeValue());
        sb.append(", extra:");
        sb.append(extra);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvFullLinkMonitor");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0PRG.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
    }

    public static void LJJIJ(LinkMonitorData data, String originPath, MusicPanel musicPanel, HashMap map) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        JSONObject jSONObjectLJJ = C0PQC.LJJ(musicPanel.getMusic().LJIILIIL(), new JSONObject());
        String strLJIJJ = musicPanel.getMusic().LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        JSONObject jSONObjectLJJIFFI = C0PQC.LJJIFFI(originPath, C0PQC.LJJI(strLJIJJ, jSONObjectLJJ));
        if (data == LinkMonitorData.BusinessMultiKtvChooseSongPath) {
            C0PQC.LJJII(LJJJJLI(originPath), jSONObjectLJJIFFI);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObjectLJJIFFI.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
        if (Intrinsics.areEqual(originPath, "start_choose") || Intrinsics.areEqual(originPath, "start")) {
            LJIIJJI.put(Long.valueOf(musicPanel.getMusic().LJIILIIL()), Long.valueOf(System.currentTimeMillis()));
        }
        if (!Intrinsics.areEqual(originPath, "start_choose") && !Intrinsics.areEqual(originPath, "start")) {
            Map<Long, Long> map2 = LJIIJJI;
            Long l = (Long) ((LinkedHashMap) map2).get(Long.valueOf(musicPanel.getMusic().LJIILIIL()));
            if (l != null) {
                long jLongValue = l.longValue();
                C0PRG c0prg = LIZIZ;
                long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                c0prg.getClass();
                C0PQC.LJIJ(jCurrentTimeMillis, jSONObjectLJJIFFI);
                if (Intrinsics.areEqual(originPath, "start_sing") || Intrinsics.areEqual(originPath, "start_sing")) {
                    map2.remove(Long.valueOf(musicPanel.getMusic().LJIILIIL()));
                }
            }
        }
        LJJIIZI(data, jSONObjectLJJIFFI);
    }

    public static void LJJJJI(MusicPanel musicPanel, String funcType, int i, Exception exc) throws JSONException {
        long jLJIILIIL;
        String strLJIJJ;
        String str;
        String str2;
        String message;
        String str3;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(funcType, "funcType");
        JSONObject jSONObject = new JSONObject();
        KtvMusic music = musicPanel.getMusic();
        if (music != null) {
            jLJIILIIL = music.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        JSONObject jSONObjectLJJ = C0PQC.LJJ(jLJIILIIL, jSONObject);
        KtvMusic music2 = musicPanel.getMusic();
        String str4 = "";
        if (music2 == null || (strLJIJJ = music2.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        JSONObject jSONObjectLJJI = C0PQC.LJJI(strLJIJJ, jSONObjectLJJ);
        List<String> listLJIILLIIL = musicPanel.getMusic().LJIILLIIL();
        if (listLJIILLIIL == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIILLIIL)) == null) {
            str = "";
        }
        JSONObject jSONObjectLJIL = C0PQC.LJIL(str, jSONObjectLJJI);
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "full_track_local_path", musicPanel.getFullTrackLocalPath());
        C268450AXg c268450AXgLJIIL = musicPanel.getMusic().LJIIL();
        if (c268450AXgLJIIL == null || (str2 = c268450AXgLJIIL.LIZ) == null) {
            str2 = "";
        }
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "full_track_url", str2);
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "accompaniment_track_local_path", musicPanel.getAccompanimentTrackLocalPath());
        C268450AXg c268450AXgLJIIIZ = musicPanel.getMusic().LJIIIZ();
        if (c268450AXgLJIIIZ != null && (str3 = c268450AXgLJIIIZ.LIZ) != null) {
            str4 = str3;
        }
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "accompaniment_track_url", str4);
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "lyrics_local_path", musicPanel.getLrcLocalPath());
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "midi_local_path", musicPanel.getMidiLocalPath());
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "midi_url", musicPanel.getMusic().LJIJJLI());
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "function_type", funcType);
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "status_code", String.valueOf(i));
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, MiPushCommandMessage.KEY_REASON, String.valueOf(KtvCoreController.LJIJJLI.get(Integer.valueOf(i))));
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        BaseMonitor.LJIILJJIL(jSONObjectLJIL, "stack_trace", String.valueOf(message));
        LJJIIZI(LinkMonitorData.BusinessPlayMusicPlayFailed, jSONObjectLJIL);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    @Override // X.InterfaceC649400PSl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.android.livesdk.message.model.MusicPanel r7, java.lang.String r8, java.lang.String r9, int r10, java.lang.String r11) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r4 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
            java.lang.String r0 = "downloadUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "errorMsg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            if (r7 != 0) goto L12
            return
        L12:
            java.lang.String r0 = "full_track"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L69
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r7.getMusic()
            X.0AXg r0 = r0.LJIIL()
            if (r0 == 0) goto L7e
            long r0 = r0.LIZJ
        L26:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            com.bytedance.android.livesdk.message.model.KtvMusic r2 = r7.getMusic()
            long r2 = r2.LJIILIIL()
            org.json.JSONObject r3 = X.C0PQC.LJJ(r2, r5)
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            java.lang.String r2 = "audio_id"
            org.json.JSONObject r0 = r3.put(r2, r0)
            java.lang.String r2 = "put(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            org.json.JSONObject r1 = r0.put(r4, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r0 = "download _url"
            org.json.JSONObject r0 = r1.put(r0, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            org.json.JSONObject r1 = X.C0PQC.LJIJJ(r11, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            org.json.JSONObject r1 = X.C0PQC.LJIJI(r1, r0)
            com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData r0 = com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData.BusinessMusicDownloadStatusFail
            LJJIIZI(r0, r1)
            return
        L69:
            java.lang.String r0 = "accompaniment_track"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L7e
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r7.getMusic()
            X.0AXg r0 = r0.LJIIIZ()
            if (r0 == 0) goto L7e
            long r0 = r0.LIZJ
            goto L26
        L7e:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PRG.LJIIIIZZ(com.bytedance.android.livesdk.message.model.MusicPanel, java.lang.String, java.lang.String, int, java.lang.String):void");
    }

    public static void LJJJJ(C0PRG c0prg, String reason, String str, Long l, Queue queue, int i) {
        Integer numValueOf = null;
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        if ((i & 8) != 0) {
            queue = null;
        }
        c0prg.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, MiPushCommandMessage.KEY_REASON, reason);
        int iHashCode = reason.hashCode();
        if (iHashCode != -981062358) {
            if (iHashCode != 28675372) {
                if (iHashCode == 1333677739) {
                    reason.equals("processor_fail");
                }
            } else if (reason.equals("cache_full")) {
                if (queue != null) {
                    numValueOf = Integer.valueOf(queue.size());
                }
                BaseMonitor.LJIILJJIL(jSONObject, "sei_cache_capacity", String.valueOf(numValueOf));
            }
        } else if (reason.equals("parse_fail")) {
            BaseMonitor.LJIILJJIL(jSONObject, "sei_content", str);
            BaseMonitor.LJIILJJIL(jSONObject, "cost_time", String.valueOf(l));
            BaseMonitor.LJIILJJIL(jSONObject, "sei_cache_capacity", String.valueOf(((Number) C668970Q5s.LLZLLIL.getValue(null, C668970Q5s.LIZ[226])).intValue()));
            if (queue != null) {
                numValueOf = Integer.valueOf(queue.size());
            }
            BaseMonitor.LJIILJJIL(jSONObject, "sei_cache_size", String.valueOf(numValueOf));
        }
        LJJIIZI(LinkMonitorData.BusinessSeiFail, jSONObject);
    }
}
