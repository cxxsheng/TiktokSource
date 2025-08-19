package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;

/* renamed from: X.0aD6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930410aD6 {
    public static final HashMap<String, String> LIZ(EpisodeExtraInfo episodeExtraInfo) {
        String string;
        String str;
        String strLIZIZ;
        String strLIZLLL;
        String strLIZJ;
        String str2;
        HashMap<String, String> map = new HashMap<>();
        String str3 = "";
        if (episodeExtraInfo == null || (string = Long.valueOf(episodeExtraInfo.id).toString()) == null) {
            string = "";
        }
        map.put("vs_episode_id", string);
        if (episodeExtraInfo == null || (str = episodeExtraInfo.seasonId) == null) {
            str = "";
        }
        map.put("vs_season_id", str);
        if (episodeExtraInfo == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = LIZIZ(episodeExtraInfo);
        }
        map.put("vs_episode_stage", strLIZIZ);
        if (episodeExtraInfo == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = LIZLLL(episodeExtraInfo);
        }
        map.put("vs_episode_type", strLIZLLL);
        if (episodeExtraInfo == null) {
            strLIZJ = "";
        } else {
            strLIZJ = LIZJ(episodeExtraInfo);
        }
        map.put("vs_episode_sub_type", strLIZJ);
        if (episodeExtraInfo != null && (str2 = episodeExtraInfo.itemId) != null) {
            str3 = str2;
        }
        map.put("vs_ep_group_id", str3);
        map.put("vs_screen_type", "portrait");
        map.put("vs_is_auto_play", "0");
        map.put("action_type", "click");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> String LIZIZ(T t2) {
        Integer numValueOf;
        Integer numValueOf2;
        if (t2 instanceof EpisodeExtraInfo) {
            EpisodeExtraInfo episodeExtraInfo = (EpisodeExtraInfo) t2;
            EpisodeMod episodeMod = episodeExtraInfo.episodeMod;
            if ((episodeMod != null || (episodeMod = episodeExtraInfo.mod) != null) && (numValueOf2 = Integer.valueOf(episodeMod.episodeStage)) != null) {
                if (numValueOf2.intValue() != 1) {
                    if (numValueOf2.intValue() != 3) {
                        if (numValueOf2.intValue() == 2) {
                            return "premiere";
                        }
                    }
                    return "record";
                }
                return "live";
            }
            return "unknown";
        }
        if (t2 instanceof Episode) {
            EpisodeMod episodeMod2 = ((Episode) t2).episodeMod;
            if (episodeMod2 != null && (numValueOf = Integer.valueOf(episodeMod2.episodeStage)) != null) {
                if (numValueOf.intValue() != 1) {
                    if (numValueOf.intValue() != 3) {
                        if (numValueOf.intValue() == 2) {
                            return "premiere";
                        }
                    }
                    return "record";
                }
                return "live";
            }
            return "unknown";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> String LIZJ(T t2) {
        Integer numValueOf;
        Integer numValueOf2;
        if (t2 instanceof EpisodeExtraInfo) {
            EpisodeExtraInfo episodeExtraInfo = (EpisodeExtraInfo) t2;
            EpisodeMod episodeMod = episodeExtraInfo.episodeMod;
            if ((episodeMod != null || (episodeMod = episodeExtraInfo.mod) != null) && (numValueOf2 = Integer.valueOf(episodeMod.episodeSubType)) != null) {
                if (numValueOf2.intValue() != 1) {
                    if (numValueOf2.intValue() != 2) {
                        if (numValueOf2.intValue() == 3) {
                            return "vs_match";
                        }
                    }
                    return "pilot_file";
                }
                return LiveAudienceAvatarConfig.DEFAULT;
            }
            return "unknown";
        }
        if (t2 instanceof Episode) {
            EpisodeMod episodeMod2 = ((Episode) t2).episodeMod;
            if (episodeMod2 != null && (numValueOf = Integer.valueOf(episodeMod2.episodeSubType)) != null) {
                if (numValueOf.intValue() != 1) {
                    if (numValueOf.intValue() != 2) {
                        if (numValueOf.intValue() == 3) {
                            return "vs_match";
                        }
                    }
                    return "pilot_file";
                }
                return LiveAudienceAvatarConfig.DEFAULT;
            }
            return "unknown";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> String LIZLLL(T t2) {
        Integer numValueOf;
        Integer numValueOf2;
        if (t2 instanceof EpisodeExtraInfo) {
            EpisodeExtraInfo episodeExtraInfo = (EpisodeExtraInfo) t2;
            EpisodeMod episodeMod = episodeExtraInfo.episodeMod;
            if ((episodeMod != null || (episodeMod = episodeExtraInfo.mod) != null) && (numValueOf2 = Integer.valueOf(episodeMod.episodeType)) != null) {
                if (numValueOf2.intValue() != 1) {
                    if (numValueOf2.intValue() == 2) {
                        return "special";
                    }
                }
                return "formal";
            }
            return "unknown";
        }
        if (t2 instanceof Episode) {
            EpisodeMod episodeMod2 = ((Episode) t2).episodeMod;
            if (episodeMod2 != null && (numValueOf = Integer.valueOf(episodeMod2.episodeType)) != null) {
                if (numValueOf.intValue() != 1) {
                    if (numValueOf.intValue() == 2) {
                        return "special";
                    }
                }
                return "formal";
            }
            return "unknown";
        }
        return "";
    }
}
