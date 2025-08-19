package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicChartRankInfo;
import com.ss.android.ugc.aweme.player.queue.MediaType;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ao2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194591Ao2 {
    public static HashMap LIZIZ(Music music) {
        MusicChartRankInfo musicChartRankInfo;
        HashMap map = new HashMap();
        String mid = music.getMid();
        String str = "";
        if (mid == null) {
            mid = "";
        }
        map.put("music_id", mid);
        List<MusicChartRankInfo> musicChartRanks = music.getMusicChartRanks();
        if (musicChartRanks != null && (musicChartRankInfo = (MusicChartRankInfo) CollectionsKt___CollectionsKt.firstOrNull((List) musicChartRanks)) != null) {
            String rankId = musicChartRankInfo.getRankId();
            if (rankId != null) {
                str = rankId;
            }
            map.put("chart_id", str);
            map.put("order", String.valueOf(musicChartRankInfo.getRankNum()));
        }
        return map;
    }

    public static C2194651Ao8 LIZ(String page, String queueName, Music music) {
        String uri;
        String str;
        String str2;
        String str3;
        List<String> urlList;
        List<String> urlList2;
        List<String> urlList3;
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        String mid = music.getMid();
        String str4 = "";
        if (mid == null) {
            mid = "";
        }
        UrlModel playUrl = music.getPlayUrl();
        List<String> urlList4 = null;
        if (playUrl == null || (uri = playUrl.getUri()) == null) {
            uri = "";
        }
        UrlModel playUrl2 = music.getPlayUrl();
        if (playUrl2 != null) {
            urlList4 = playUrl2.getUrlList();
        }
        UrlModel coverThumb = music.getCoverThumb();
        if (coverThumb == null || (urlList3 = coverThumb.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3)) == null) {
            str = "";
        }
        UrlModel coverMedium = music.getCoverMedium();
        if (coverMedium == null || (urlList2 = coverMedium.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null) {
            str2 = "";
        }
        UrlModel coverLarge = music.getCoverLarge();
        if (coverLarge == null || (urlList = coverLarge.getUrlList()) == null || (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
            str3 = "";
        }
        if (str2.length() > 0) {
            str = str2;
        } else if (str3.length() > 0) {
            str = str3;
        }
        String musicName = music.getMusicName();
        if (musicName == null) {
            musicName = "";
        }
        String authorName = music.getAuthorName();
        if (authorName == null) {
            authorName = "";
        }
        String album = music.getAlbum();
        if (album != null) {
            str4 = album;
        }
        HashMap mapLIZIZ = LIZIZ(music);
        mapLIZIZ.put("page", page);
        mapLIZIZ.put("queue_name", queueName);
        HashMap mapLIZIZ2 = LIZIZ(music);
        mapLIZIZ2.put("page", page);
        mapLIZIZ2.put("queue_name", queueName);
        C2194651Ao8 c2194651Ao8 = new C2194651Ao8(music, mid, uri, urlList4, str, musicName, authorName, str4, music.getPresenterDuration() * 1000, mapLIZIZ, mapLIZIZ2, music.getDspStatus(), music.getPreviewInfo(), music.musicDiversion, music.isCanBackgroundPlay(), C2199621Aw9.LIZJ(music) * 1000);
        c2194651Ao8.setMediaType(MediaType.AUDIO);
        return c2194651Ao8;
    }
}
