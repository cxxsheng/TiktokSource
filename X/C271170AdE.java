package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271170AdE {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(Map<String, String> logMap) {
        String str;
        C269730Aau c269730Aau;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LIZIZ) {
            str = "on";
        } else {
            str = "off";
        }
        logMap.put("chorus_status", str);
    }

    public static final void LIZIZ(Map<String, String> logMap) {
        String string;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C298690BgW.f.getClass();
        C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
        if (c298690BgWLIZ == null || (string = Integer.valueOf(c298690BgWLIZ.d).toString()) == null) {
            string = "0";
        }
        logMap.put("chorus_user", string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZJ(Map<String, String> logMap) {
        String str;
        C269730Aau c269730Aau;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LIZ) {
            str = "on";
        } else {
            str = "off";
        }
        logMap.put("order_status", str);
    }

    public static final void LIZLLL(Map<String, String> logMap, MusicPanel musicPanel, String subTab) {
        C269580Aaf c269580AafLJIIJ;
        C269580Aaf c269580AafLJIIJ2;
        C269580Aaf c269580AafLJIIJ3;
        Long l;
        KtvMusic music;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(subTab, "subTab");
        Long lValueOf = null;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
            lValueOf = Long.valueOf(music.LJIILIIL());
        }
        if (lValueOf != null && musicPanel.getMusic().LJIILIIL() != 0) {
            C298690BgW.f.getClass();
            List listLJIIJJI = C271160AdD.LJIIJJI();
            if (listLJIIJJI != null && listLJIIJJI.size() > 1 && (c269580AafLJIIJ = C271160AdD.LJIIJ()) != null && c269580AafLJIIJ.LIZJ != null && (((c269580AafLJIIJ2 = C271160AdD.LJIIJ()) == null || (l = c269580AafLJIIJ2.LIZJ) == null || l.longValue() != 0) && (c269580AafLJIIJ3 = C271160AdD.LJIIJ()) != null)) {
                Long l2 = c269580AafLJIIJ3.LIZJ;
                long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                if (l2 != null && l2.longValue() == jLJIILIIL && (Intrinsics.areEqual(subTab, C1621630sBy.LJJIII(R.string.__res_0x7f119dfc)) || Intrinsics.areEqual(subTab, C1621630sBy.LJJIII(R.string.__res_0x7f119dfd)) || !Intrinsics.areEqual(logMap.get("button_type"), ""))) {
                    logMap.put("song_status", "chorus");
                    return;
                }
            }
        }
        logMap.put("song_status", "order");
    }

    public static final void LJ(MusicPanel musicPanel, String clickPosition, String clickButton) {
        String string;
        String str;
        KtvMusic music;
        String strLJIJJ;
        KtvMusic music2;
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(clickButton, "clickButton");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C271180AdF.LJIILIIL(linkedHashMap);
        linkedHashMap.put("play_mode", KtvLoggerHelper.LJJIIZ());
        linkedHashMap.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionTypeForLog());
        C271180AdF.LJIILL(linkedHashMap);
        String str2 = "";
        if (musicPanel == null || (music2 = musicPanel.getMusic()) == null || (string = Long.valueOf(music2.LJIILIIL()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("song_id", string);
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && (strLJIJJ = music.LJIJJ()) != null) {
            str2 = strLJIJJ;
        }
        linkedHashMap.put("song_name", str2);
        linkedHashMap.put("click_position", clickPosition);
        linkedHashMap.put("click_button", clickButton);
        if (C0PSX.LIZ(musicPanel)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_in_play", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_chorus_button_click", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    public static final void LJFF(MusicPanel musicPanel, String clickPosition, String clickButton) {
        String str;
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(clickButton, "clickButton");
        if (musicPanel == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C271180AdF.LJIILIIL(linkedHashMap);
        linkedHashMap.put("play_mode", KtvLoggerHelper.LJJIIZ());
        linkedHashMap.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionTypeForLog());
        C271180AdF.LJIILL(linkedHashMap);
        linkedHashMap.put("song_id", String.valueOf(musicPanel.getMusic().LJIILIIL()));
        String strLJIJJ = musicPanel.getMusic().LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        linkedHashMap.put("song_name", strLJIJJ);
        linkedHashMap.put("click_position", clickPosition);
        linkedHashMap.put("click_button", clickButton);
        if (C0PSX.LIZ(musicPanel)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_in_play", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_chorus_join", linkedHashMap, IRoom.class, C274780Aj3.class);
    }
}
