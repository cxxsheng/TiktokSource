package X;

import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PQD, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PQD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIIIZZ(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        JSONObject jSONObject = new JSONObject();
        LIZIZ(musicPanel, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.AddSongChain, "musicDownload", 0, null, jSONObject, 88);
    }

    public static void LJIILJJIL(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        JSONObject jSONObject = new JSONObject();
        LIZIZ(musicPanel, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "setBgmResourceError", -1, "resources are unavailable", jSONObject, 64);
    }

    public static void LIZJ(MusicPanel musicPanel) {
        long id;
        String title;
        JSONObject jSONObject = new JSONObject();
        if (musicPanel != null) {
            KtvMusic music = musicPanel.getMusic();
            if (music != null) {
                id = music.getId();
            } else {
                id = 0;
            }
            C648740PPx.LIZIZ(id, jSONObject);
            KtvMusic music2 = musicPanel.getMusic();
            if (music2 != null) {
                title = music2.getTitle();
            } else {
                title = "";
            }
            C648740PPx.LIZJ(title, jSONObject);
        }
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "liveCoreStartBgm", 0, null, jSONObject, 88);
    }

    public static void LIZLLL(MusicPanel musicPanel) {
        long id;
        String title;
        JSONObject jSONObject = new JSONObject();
        if (musicPanel != null) {
            KtvMusic music = musicPanel.getMusic();
            if (music != null) {
                id = music.getId();
            } else {
                id = 0;
            }
            C648740PPx.LIZIZ(id, jSONObject);
            KtvMusic music2 = musicPanel.getMusic();
            if (music2 != null) {
                title = music2.getTitle();
            } else {
                title = "";
            }
            C648740PPx.LIZJ(title, jSONObject);
        }
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "liveCoreStopBgm", 0, null, jSONObject, 88);
    }

    public static void LJIILL(MusicPanel musicPanel, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        LIZIZ(musicPanel, jSONObject);
        jSONObject.put("track", musicPanel.getTrack());
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "setTrackError", -1, msg, jSONObject, 64);
    }

    public static void LJIILLIIL(Long l, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (l != null) {
            l.longValue();
            jSONObject.put("songId", l.longValue());
        }
        if (str != null && str.length() != 0) {
            jSONObject.put("musicName", str);
        }
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "transitionBeginSing", 0, null, jSONObject, 88);
    }

    public static void LIZIZ(MusicPanel musicPanel, JSONObject jSONObject) {
        long id;
        String title;
        int iLJIILL;
        KtvMusic music = musicPanel.getMusic();
        if (music != null) {
            id = music.getId();
        } else {
            id = 0;
        }
        C648740PPx.LIZIZ(id, jSONObject);
        KtvMusic music2 = musicPanel.getMusic();
        if (music2 != null) {
            title = music2.getTitle();
        } else {
            title = "";
        }
        C648740PPx.LIZJ(title, jSONObject);
        KtvMusic music3 = musicPanel.getMusic();
        if (music3 != null) {
            iLJIILL = music3.LJIILL();
        } else {
            iLJIILL = 0;
        }
        C648740PPx.LIZ(iLJIILL, jSONObject);
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        jSONObject.put("full_track_path", musicPanel.getFullTrackLocalPath());
        jSONObject.put("accompaniment_track_path", musicPanel.getAccompanimentTrackLocalPath());
        jSONObject.put("midi_path", musicPanel.getMidiLocalPath());
        jSONObject.put("lyrics_path", musicPanel.getLrcLocalPath());
    }

    public static void LJFF(int i, int i2, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C648740PPx.LIZIZ(j, jSONObject);
        jSONObject.put("lyrics_type", i);
        jSONObject.put("lyrics_size", i2);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "lyricsShow", 0, null, jSONObject, 88);
    }

    public static void LJII(MusicPanel musicPanel, int i, String errMsg) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        JSONObject jSONObject = new JSONObject();
        LIZIZ(musicPanel, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.AddSongChain, "musicDownload", i, errMsg, jSONObject, 64);
    }

    public static void LIZ(String buttonType, String str, boolean z) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("buttonType", buttonType);
        jSONObject.put("checked", z);
        if (str != null) {
            jSONObject.put("musicName", str);
        }
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.KtvFeatureSwitch, "tonePanelSubSwitchClick", 0, null, jSONObject, 88);
    }

    public static void LJIIJ(MusicPanel musicPanel, Throwable throwable, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        LIZIZ(musicPanel, jSONObject);
        jSONObject.put("online", String.valueOf(z));
        Pair pairLJJII = C0CKT.LJJII(throwable, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.SongControl, "removeSong", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
    }

    public static void LJIIJJI(MusicPanel musicPanel, String logId, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        LIZIZ(musicPanel, jSONObject);
        jSONObject.put("logId", logId);
        jSONObject.put("online", String.valueOf(z));
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.SongControl, "removeSong", 0, null, jSONObject, 88);
    }

    public static void LJIIZILJ(int i, long j, Throwable throwable) throws JSONException {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        C648740PPx.LIZIZ(j, jSONObject);
        jSONObject.put("action", i);
        Pair pairLJJII = C0CKT.LJJII(throwable, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.SingFlow, "updateSingerState", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
    }

    public static void LJIJ(int i, long j, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        C648740PPx.LIZIZ(j, jSONObject);
        jSONObject.put("logId", logId);
        jSONObject.put("action", i);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.SingFlow, "updateSingerState", 0, null, jSONObject, 88);
    }

    public static void LJIIL(MusicPanel musicPanel, float f, Throwable throwable) throws JSONException {
        long jLJIILIIL;
        String title;
        KtvMusic music;
        KtvMusic music2;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null) {
            jLJIILIIL = music2.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        C648740PPx.LIZIZ(jLJIILIIL, jSONObject);
        if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
            title = music.getTitle();
        } else {
            title = "";
        }
        C648740PPx.LIZJ(title, jSONObject);
        jSONObject.put("score", Float.valueOf(f));
        Pair pairLJJII = C0CKT.LJJII(throwable, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "reportMidiScore", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
    }

    public static void LJIIIZ(String step, Map extraParams, Throwable th, int i) throws JSONException {
        if ((i & 4) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : extraParams.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        Pair pairLJJII = C0CKT.LJJII(th, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.OPEN_ORDER_SONG_PANEL, step, ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
    }

    @JvmStatic
    public static final void LJ(int i, int i2, long j, String lyricsUrl, String errorMsg) {
        Intrinsics.checkNotNullParameter(lyricsUrl, "lyricsUrl");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        C648740PPx.LIZIZ(j, jSONObject);
        Intrinsics.checkNotNullExpressionValue(jSONObject.put("lyrics_url", lyricsUrl), "put(...)");
        C648740PPx.LIZ(i, jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "lyricsParse", i2, errorMsg, jSONObject, 64);
    }

    public static void LJI(Long l, String str, String nickname, float f, boolean z) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        JSONObject jSONObject = new JSONObject();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C648740PPx.LIZIZ(jLongValue, jSONObject);
        if (str == null) {
            str = "";
        }
        C648740PPx.LIZJ(str, jSONObject);
        jSONObject.put("nickname", nickname);
        jSONObject.put("score", Float.valueOf(f));
        jSONObject.put("isHighScoreSong", z);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "midiFeedbackShow", 0, null, jSONObject, 88);
    }

    public static void LJIILIIL(MusicPanel musicPanel, boolean z, boolean z2, Long l, float f) throws JSONException {
        long jLJIILIIL;
        String title;
        KtvMusic music;
        KtvMusic music2;
        JSONObject jSONObject = new JSONObject();
        long jLongValue = 0;
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null) {
            jLJIILIIL = music2.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        C648740PPx.LIZIZ(jLJIILIIL, jSONObject);
        if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
            title = music.getTitle();
        } else {
            title = "";
        }
        C648740PPx.LIZJ(title, jSONObject);
        jSONObject.put("enoughTime", z);
        jSONObject.put("isHighScoreSong", z2);
        if (l != null) {
            jLongValue = l.longValue();
        }
        jSONObject.put("rank", jLongValue);
        jSONObject.put("score", Float.valueOf(f));
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "reportMidiScore", 0, null, jSONObject, 88);
    }
}
