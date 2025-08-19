package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicChartRankInfo;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349350l6o {
    public static C1349350l6o LIZ;

    @JvmStatic
    public static final C1349350l6o LIZIZ() {
        return C1349360l6p.LIZ();
    }

    public static void LJII(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch_original_music_list: ");
        sb.append(eventMapBuilderNewBuilder.builder());
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb));
    }

    public static void LJIIJJI(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_original_music_list: ");
        sb.append(eventMapBuilderNewBuilder.builder());
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb));
    }

    public static EventMapBuilder LIZ(EventMapBuilder eventMapBuilder, C960430azW errorParam) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(errorParam, "errorParam");
        eventMapBuilder.appendParam("msg", errorParam.LIZ);
        eventMapBuilder.appendParam("error_code", errorParam.LIZIZ);
        return eventMapBuilder;
    }

    public static void LIZJ(MusicModel musicModel, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("music_id", musicModel.getMusic().getId());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type);
        sb.append("_song: ");
        sb.append(mapBuilder);
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb));
    }

    public static void LJIIL(MusicModel musicModel, String type) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("music_id", musicModel.getMusic().getId());
        eventMapBuilderNewBuilder.appendParam("type", type);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use_to_shoot: ");
        sb.append(mapBuilder);
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb));
    }

    public static void LJ(MusicChartRankInfo chartInfo, MusicModel musicModel) {
        Intrinsics.checkNotNullParameter(chartInfo, "chartInfo");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        String rankId = chartInfo.getRankId();
        if (rankId == null) {
            rankId = "null";
        }
        sb.append(rankId);
        sb.append(" url_is_null:");
        sb.append(TextUtils.isEmpty(chartInfo.getRankDetailUrl()));
        sb.append(" num:");
        sb.append(chartInfo.getRankNum());
        sb.append(" rankInfo_is_usable:");
        sb.append(chartInfo.checkInfo());
        eventMapBuilderNewBuilder.appendParam("chart_info", StringBuilderCache.release(sb));
        eventMapBuilderNewBuilder.appendParam("music_id", musicModel.getMusic().getId());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enter_chart: ");
        sb2.append(mapBuilder);
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb2));
    }

    public static void LJIIIIZZ(boolean z, String type, C960430azW errorParam) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errorParam, "errorParam");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        if (z) {
            str = "success";
        } else {
            str = "error";
        }
        eventMapBuilderNewBuilder.appendParam("result", str);
        if (!z) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZ(eventMapBuilderNewBuilder, errorParam);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch_original_music_list_result: ");
        sb.append(eventMapBuilderNewBuilder.builder());
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb));
    }

    public static void LJFF(boolean z, MusicModel musicModel, C960430azW errorParam) {
        String str;
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(errorParam, "errorParam");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("music_id", musicModel.getMusic().getId());
        if (z) {
            str = "success";
        } else {
            str = "error";
        }
        eventMapBuilderNewBuilder.appendParam("result", str);
        if (!z) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZ(eventMapBuilderNewBuilder, errorParam);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter_chart_result: ");
        sb.append(eventMapBuilderNewBuilder.builder());
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb));
    }

    public static void LJI(boolean z, MusicModel musicModel, C960430azW errorParam) {
        String str;
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(errorParam, "errorParam");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("music_id", musicModel.getMusic().getId());
        if (z) {
            str = "success";
        } else {
            str = "error";
        }
        eventMapBuilderNewBuilder.appendParam("result", str);
        if (!z) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZ(eventMapBuilderNewBuilder, errorParam);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter_music_detail_result: ");
        sb.append(eventMapBuilderNewBuilder.builder());
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb));
    }

    public static void LJIILIIL(boolean z, MusicBuzModel musicBuzModel, C960430azW errorParam) {
        Object objValueOf;
        String str;
        Music music;
        Intrinsics.checkNotNullParameter(errorParam, "errorParam");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
            objValueOf = Long.valueOf(music.getId());
        } else {
            objValueOf = "";
        }
        eventMapBuilderNewBuilder.appendParam("music_id", objValueOf);
        if (z) {
            str = "success";
        } else {
            str = "error";
        }
        eventMapBuilderNewBuilder.appendParam("result", str);
        if (!z) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZ(eventMapBuilderNewBuilder, errorParam);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use_to_shoot_music_download_result: ");
        sb.append(eventMapBuilderNewBuilder.builder());
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String type, boolean z, MusicModel musicModel, C960430azW errorParam) {
        Object objValueOf;
        String str;
        Music music;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errorParam, "errorParam");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (musicModel != null && (music = musicModel.getMusic()) != null) {
            objValueOf = Long.valueOf(music.getId());
        } else {
            objValueOf = "";
        }
        eventMapBuilderNewBuilder.appendParam("music_id", objValueOf);
        if (z) {
            str = "success";
        } else {
            str = "error";
        }
        eventMapBuilderNewBuilder.appendParam("result", str);
        if (!z) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZ(eventMapBuilderNewBuilder, errorParam);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type);
        sb.append("_song_result: ");
        sb.append(eventMapBuilderNewBuilder.builder());
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb));
    }

    public static void LJIIJ(boolean z, MusicModel musicModel, boolean z2, C960430azW errorParam) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(errorParam, "errorParam");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("music_id", musicModel.getMusic().getId());
        eventMapBuilderNewBuilder.appendParam("isFold", Boolean.valueOf(z2));
        if (!z) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZ(eventMapBuilderNewBuilder, errorParam);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play_music: ");
        sb.append(eventMapBuilderNewBuilder.builder());
        CrashlyticsWrapper.log(4, "OriginMusicLog-", StringBuilderCache.release(sb));
    }
}
