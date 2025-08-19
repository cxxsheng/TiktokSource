package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.MusicAnchorType;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact.MusicActivityController;
import com.ss.android.ugc.aweme.music.fullsong.service.FullSongServiceImpl;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.Copyright;
import com.ss.android.ugc.aweme.music.service.IFullSongService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339200kqR {
    public static void LIZ(C780180UcH data) {
        Music music;
        MatchedSongStruct matchedSongStructValid;
        Music music2;
        Music music3;
        Intrinsics.checkNotNullParameter(data, "data");
        C1339290kqa c1339290kqa = MusicAnchorType.Companion;
        Aweme aweme = data.LIZIZ;
        String str = data.LIZJ;
        c1339290kqa.getClass();
        switch (C1339260kqX.LIZ[C1339290kqa.LIZIZ(aweme, str).ordinal()]) {
            case 1:
                return;
            case 2:
                Aweme aweme2 = data.LIZIZ;
                if (aweme2 != null && (music = aweme2.getMusic()) != null && (matchedSongStructValid = music.getMatchedSongStructValid()) != null) {
                    IFullSongService iFullSongServiceLIZJ = FullSongServiceImpl.LIZJ();
                    String strValueOf = String.valueOf(music.getId());
                    String ownerId = music.getOwnerId();
                    String sourceId = matchedSongStructValid.getSourceId();
                    String aid = aweme2.getAid();
                    String authorUid = aweme2.getAuthorUid();
                    String str2 = data.LIZJ;
                    Copyright.Companion.getClass();
                    iFullSongServiceLIZJ.LIZ(new C1348470l5O(strValueOf, ownerId, sourceId, aid, authorUid, str2, "video_bottom", C1338680kpb.LIZ(matchedSongStructValid)));
                    return;
                }
                return;
            case 3:
                InterpolatorC836940Wld interpolatorC836940Wld = MusicActivityController.LJIILL;
                Aweme aweme3 = data.LIZIZ;
                if (aweme3 != null && (music3 = aweme3.getMusic()) != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("news_ticker_type", "douyin_music_activity");
                    eventMapBuilderNewBuilder.appendParam("enter_method", "video_bottom");
                    eventMapBuilderNewBuilder.appendParam("enter_from", data.LIZJ);
                    eventMapBuilderNewBuilder.appendParam("author_id", aweme3.getAuthorUid());
                    eventMapBuilderNewBuilder.appendParam("group_id", aweme3.getAid());
                    eventMapBuilderNewBuilder.appendParam("music_id", music3.getMid());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_news_ticker_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact.MusicActivityController", "com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact.MusicActivityController$Companion", "logImpression", "(Lcom/ss/android/ugc/aweme/feed/widget/feedbottommusicanchor/controller/common/PageSelectData;)V", "0");
                    return;
                }
                return;
            case 4:
                Aweme aweme4 = data.LIZIZ;
                if (aweme4 != null && (music2 = aweme4.getMusic()) != null) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", data.LIZJ);
                    eventMapBuilderNewBuilder2.appendParam("author_id", aweme4.getAuthorUid());
                    eventMapBuilderNewBuilder2.appendParam("group_id", aweme4.getAid());
                    eventMapBuilderNewBuilder2.appendParam("music_id", music2.getMid());
                    eventMapBuilderNewBuilder2.appendParam("icon_type", "chorus");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_music_icon_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.DuetSingAnchorController", "com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.DuetSingAnchorController$Companion", "logImpression", "(Lcom/ss/android/ugc/aweme/feed/widget/feedbottommusicanchor/controller/common/PageSelectData;)V", "0");
                    return;
                }
                return;
            case 5:
                C1339310kqc.LJII(data, "500");
                return;
            case 6:
                C1339310kqc.LJII(data, ProfileManager.VERSION);
                return;
            case 7:
                C1339310kqc.LJII(data, "2");
                return;
            case 8:
                C08S4.LIZIZ(data.LIZIZ, "show");
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
