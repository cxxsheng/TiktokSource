package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Atg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198091Atg {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ = "musician_personal_homepage";
    public String LIZIZ = "";

    public static void LIZIZ(MusicModel musicModel) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("group_id", "");
        eventMapBuilder.appendParam("author_id", "");
        eventMapBuilder.appendParam("music_id", musicModel.getMusicId());
        eventMapBuilder.appendParam("enter_from", "personal_homepage_list");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail_failed", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logEnterMusicDetailFailed", "(Lcom/ss/android/ugc/aweme/shortvideo/model/MusicModel;)V", "0");
    }

    public final void LJI(String metaSongId) {
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("meta_song_id", metaSongId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_song_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logMusicianSongClick", "(Ljava/lang/String;)V", "0");
    }

    public final void LJII(String metaSongId) {
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("meta_song_id", metaSongId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_song_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logMusicianSongShow", "(Ljava/lang/String;)V", "0");
    }

    public final void LJIIIIZZ(String metaSongId) {
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("meta_song_id", metaSongId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("song_like_notice_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logSongLikeNoticeClick", "(Ljava/lang/String;)V", "0");
    }

    public final void LJIIIZ(String metaSongId) {
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("meta_song_id", metaSongId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("song_like_notice_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logSongLikeNoticeShow", "(Ljava/lang/String;)V", "0");
    }

    public static void LJFF(int i, String str) {
        if (str == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page", "musician_personal_homepage");
        eventMapBuilderNewBuilder.appendParam("musician_id", str);
        eventMapBuilderNewBuilder.appendParam("style", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_music_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logMusicTabShow", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public final void LIZLLL(String metaSongId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("meta_song_id", metaSongId);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        if (z) {
            str = "favourite_song";
        } else {
            str = "cancel_favourite_song";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, mapBuilder, "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logFavouriteSong", "(ZLjava/lang/String;)V", "0");
    }

    public final void LIZ(String str, MusicModel musicModel) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("previous_page", this.LIZIZ);
        eventMapBuilder.appendParam("music_id", musicModel.getMusicId());
        eventMapBuilder.appendParam("queue_name", "musician_music_tab_clip");
        eventMapBuilder.appendParam("enter_method", "personal_list");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_favourite_song", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logCancelFavoriteSong", "(Lcom/ss/android/ugc/aweme/shortvideo/model/MusicModel;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LIZJ(MusicModel musicModel, JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("previous_page", this.LIZIZ);
        eventMapBuilder.appendParam("queue_name", "musician_music_tab_clip");
        eventMapBuilder.appendParam("music_id", musicModel.getMusicId());
        eventMapBuilder.appendParam("enter_method", "personal_list");
        ProfileMobEvent.LIZJ(ProfileMobEvent.Name.favourite_song, eventMapBuilder.builder(), jSONObject);
    }

    public final void LJ(String metaSongId, String requestId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(metaSongId, "metaSongId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", metaSongId);
        eventMapBuilderNewBuilder.appendParam("group_type", "track");
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        MiniLunaSceneName.Companion.getClass();
        eventMapBuilderNewBuilder.appendParam("scene_name", MiniLunaSceneName.MUSICIAN_PERSONAL_HOMEPAGE.getSceneName());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        if (z) {
            str = "group_collect";
        } else {
            str = "group_cancel_collect";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, mapBuilder, "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "com.ss.android.ugc.aweme.music.logger.OriginMusicLoggerHelper", "logGroupCollectSong", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
