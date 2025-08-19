package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.ChorusStruct;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SongStruct;
import java.util.List;
import kotlin.Pair;
import org.json.JSONObject;

/* renamed from: X.1IEU, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IEU {
    public static List<ChapterInfo> LIZ(InterfaceC1366030lXi interfaceC1366030lXi) {
        Aweme awemeLJII = interfaceC1366030lXi.LJII();
        if (awemeLJII != null) {
            return awemeLJII.getMoreChapterList();
        }
        return null;
    }

    public static String LIZJ(InterfaceC1366030lXi interfaceC1366030lXi) {
        Aweme awemeLJII = interfaceC1366030lXi.LJII();
        if (awemeLJII != null) {
            return awemeLJII.getAid();
        }
        return null;
    }

    public static long LIZIZ(InterfaceC1366030lXi interfaceC1366030lXi) {
        Video video;
        Aweme awemeLJII = interfaceC1366030lXi.LJII();
        if (awemeLJII != null && (video = awemeLJII.getVideo()) != null) {
            return video.getDuration();
        }
        return -1L;
    }

    public static List<EpisodeHighlight> LIZLLL(InterfaceC1366030lXi interfaceC1366030lXi) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        Aweme awemeLJII = interfaceC1366030lXi.LJII();
        if (awemeLJII != null && (lVideoBriefStruct = awemeLJII.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            return episodeInfoStructNew.highlights;
        }
        return null;
    }

    public static long LJ(InterfaceC1366030lXi interfaceC1366030lXi) {
        Music music;
        SongStruct songStruct;
        ChorusStruct chorusStruct;
        Aweme awemeLJII = interfaceC1366030lXi.LJII();
        if (awemeLJII != null && (music = awemeLJII.getMusic()) != null && (songStruct = music.song) != null && (chorusStruct = songStruct.chorus) != null) {
            return chorusStruct.startMs;
        }
        return 0L;
    }

    public static long LJFF(InterfaceC1366030lXi interfaceC1366030lXi) {
        Video video;
        Aweme awemeLJII = interfaceC1366030lXi.LJII();
        if (awemeLJII != null && (video = awemeLJII.getVideo()) != null) {
            return video.getDuration();
        }
        return -1L;
    }

    public static boolean LJI(InterfaceC1366030lXi interfaceC1366030lXi) {
        Aweme awemeLJII = interfaceC1366030lXi.LJII();
        boolean z = false;
        if (awemeLJII == null) {
            return false;
        }
        List<ChapterInfo> moreChapterList = awemeLJII.getMoreChapterList();
        if (moreChapterList == null || moreChapterList.isEmpty()) {
            z = true;
        }
        return !z;
    }

    public static Pair<Integer, Integer> LJII(InterfaceC1366030lXi interfaceC1366030lXi) {
        Video video;
        List<JsonElement> videoThumbs;
        JsonElement jsonElement;
        String string;
        Aweme awemeLJII = interfaceC1366030lXi.LJII();
        if (awemeLJII != null && (video = awemeLJII.getVideo()) != null && (videoThumbs = video.getVideoThumbs()) != null && videoThumbs.size() != 0 && (jsonElement = videoThumbs.get(0)) != null && (string = jsonElement.toString()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (!TextUtils.isEmpty(JSONObjectProtectorUtils.getString(jSONObject, "img_url"))) {
                    return new Pair<>(Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "img_x_size")), Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "img_y_size")));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ose.mo.oi", "vithusi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
