package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeBasicInfo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeMod;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodePaidInfo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideoModelContainer;
import com.ss.android.ugc.aweme.feed.model.live.vs.ItemDetail;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0aVB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941620aVB {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"episode_id", "episode_stage", "enter_from_merge", "enter_method", "search_params"});

    @JvmStatic
    public static final Episode LIZ(Aweme aweme) {
        VSEpisodeStruct episodeStruct;
        if (aweme != null && (episodeStruct = aweme.getEpisodeStruct()) != null) {
            return episodeStruct.episode;
        }
        return null;
    }

    @JvmStatic
    public static final long LIZIZ(Aweme aweme) {
        VSEpisodeStruct episodeStruct;
        Episode episode;
        if (aweme != null && (episodeStruct = aweme.getEpisodeStruct()) != null && (episode = episodeStruct.episode) != null) {
            return episode.id;
        }
        return 0L;
    }

    @JvmStatic
    public static final ItemDetail LIZJ(Aweme aweme) {
        VSEpisodeStruct episodeStruct;
        Episode episode;
        EpisodePaidInfo episodePaidInfo;
        List<ItemDetail> list;
        if (aweme != null && (episodeStruct = aweme.getEpisodeStruct()) != null && (episode = episodeStruct.episode) != null && (episodePaidInfo = episode.paidInfo) != null && (list = episodePaidInfo.itemsDetail) != null) {
            return (ItemDetail) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    @JvmStatic
    public static final String LIZLLL(Aweme aweme) {
        VSEpisodeStruct episodeStruct;
        Episode episode;
        EpisodeVideo episodeVideo;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        if (aweme != null && (episodeStruct = aweme.getEpisodeStruct()) != null && (episode = episodeStruct.episode) != null && (episodeVideo = episode.video) != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null) {
            return episodeVideoModelContainer.json;
        }
        return null;
    }

    @JvmStatic
    public static final long LJ(Aweme aweme) {
        ILive live;
        try {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
                return live.getLocalPlayProgress(LIZIZ(aweme));
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.pl.pro107.sea171", "gplpos", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    @JvmStatic
    public static final Map<String, String> LJFF(Aweme aweme) {
        String string;
        long j;
        String str;
        boolean z;
        Object obj;
        String str2;
        String string2;
        VSEpisodeStruct episodeStruct;
        Episode episode;
        EpisodeMod episodeMod;
        String subTypeStr;
        VSEpisodeStruct episodeStruct2;
        Episode episode2;
        EpisodeBasicInfo episodeBasicInfo;
        Integer replayType;
        VSEpisodeStruct episodeStruct3;
        Episode episode3;
        EpisodeVideo episodeVideo;
        VSEpisodeStruct episodeStruct4;
        Episode episode4;
        ReplayPaidInfo replayPaidInfo;
        VSEpisodeStruct episodeStruct5;
        Episode episode5;
        VSEpisodeStruct episodeStruct6;
        Episode episode6;
        VSEpisodeStruct episodeStruct7;
        Episode episode7;
        VSEpisodeStruct episodeStruct8;
        Episode episode8;
        VSEpisodeStruct episodeStruct9;
        Episode episode9;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = "";
        if (aweme == null || (episodeStruct9 = aweme.getEpisodeStruct()) == null || (episode9 = episodeStruct9.episode) == null || (string = Long.valueOf(episode9.roomId).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("room_id", string);
        long j2 = 0;
        if (aweme != null && (episodeStruct8 = aweme.getEpisodeStruct()) != null && (episode8 = episodeStruct8.episode) != null) {
            j = episode8.ownerUserId;
        } else {
            j = 0;
        }
        linkedHashMap.put("anchor_id", String.valueOf(j));
        if (aweme != null && (episodeStruct7 = aweme.getEpisodeStruct()) != null && (episode7 = episodeStruct7.episode) != null) {
            j2 = episode7.id;
        }
        linkedHashMap.put("vs_episode_id", String.valueOf(j2));
        if (aweme == null || (episodeStruct6 = aweme.getEpisodeStruct()) == null || (episode6 = episodeStruct6.episode) == null || (str = episode6.seasonId) == null) {
            str = "";
        }
        linkedHashMap.put("vs_season_id", str);
        if (aweme != null && (episodeStruct5 = aweme.getEpisodeStruct()) != null && (episode5 = episodeStruct5.episode) != null && episode5.style == 2) {
            z = true;
        } else {
            z = false;
        }
        String str4 = "0";
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("vs_is_portrait_content", obj);
        if (aweme != null && (episodeStruct4 = aweme.getEpisodeStruct()) != null && (episode4 = episodeStruct4.episode) != null && (replayPaidInfo = episode4.replayPaidInfo) != null && replayPaidInfo.isPaidEpisode()) {
            str4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_paidlive", str4);
        linkedHashMap.put("is_vs", ProfileManager.VERSION);
        if (aweme == null || (episodeStruct3 = aweme.getEpisodeStruct()) == null || (episode3 = episodeStruct3.episode) == null || (episodeVideo = episode3.video) == null || (str2 = episodeVideo.vid) == null) {
            str2 = "";
        }
        linkedHashMap.put("video_id", str2);
        if (aweme == null || (episodeStruct2 = aweme.getEpisodeStruct()) == null || (episode2 = episodeStruct2.episode) == null || (episodeBasicInfo = episode2.episodeBasicInfo) == null || (replayType = episodeBasicInfo.getReplayType()) == null || (string2 = replayType.toString()) == null) {
            string2 = "";
        }
        linkedHashMap.put("replay_type", string2);
        linkedHashMap.put("vs_episode_stage", "replay");
        linkedHashMap.put("action_type", "click");
        if (aweme != null && (episodeStruct = aweme.getEpisodeStruct()) != null && (episode = episodeStruct.episode) != null && (episodeMod = episode.mode) != null && (subTypeStr = episodeMod.getSubTypeStr()) != null) {
            str3 = subTypeStr;
        }
        linkedHashMap.put("vs_episode_sub_type", str3);
        return linkedHashMap;
    }
}
