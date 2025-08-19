package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0a8T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927540a8T {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num) {
        if (num == null || num.intValue() == 0) {
            return null;
        }
        if (num.intValue() == 1) {
            return "LIVE";
        }
        if (num.intValue() == 2) {
            return "PREMIERE";
        }
        if (num.intValue() == 3) {
            return "RECORD";
        }
        if (num.intValue() == 4) {
            return "REPLAY";
        }
        return num.toString();
    }

    public static Map LIZIZ(Room room) {
        String str;
        boolean z;
        Integer numValueOf;
        List<MultiTab.TabItem> validTabs;
        EpisodeMod episodeMod;
        String strLIZ;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (room != null) {
            try {
                EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
                if (episodeExtraInfo != null && (str2 = episodeExtraInfo.seasonId) != null) {
                    linkedHashMap.put("live_season_id", str2);
                }
                linkedHashMap.put("live_room_id", String.valueOf(room.getRoomId()));
                linkedHashMap.put("live_anchor_id", room.getOwnerUserIdString());
                linkedHashMap.put("live_room_type", C0C7G.LIZ(room.getStreamType()));
                if (room.isPaidRoom()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_paidlive", str);
                EpisodeExtraInfo episodeExtraInfo2 = room.episodeExtra;
                if (episodeExtraInfo2 != null && (episodeMod = episodeExtraInfo2.mod) != null && (strLIZ = LIZ(Integer.valueOf(episodeMod.episodeStage))) != null) {
                    linkedHashMap.put("live_episode_stage", strLIZ);
                }
                EpisodeExtraInfo episodeExtraInfo3 = room.episodeExtra;
                String str3 = null;
                if (episodeExtraInfo3 != null) {
                    MultiTab multiTab = episodeExtraInfo3.multiTab;
                    if (multiTab != null && (validTabs = multiTab.getValidTabs()) != null && (!validTabs.isEmpty())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str3 = "multi_tab";
                    } else {
                        EpisodeMod episodeMod2 = episodeExtraInfo3.mod;
                        if (episodeMod2 != null) {
                            numValueOf = Integer.valueOf(episodeMod2.episodeSubType);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf == null || numValueOf.intValue() != 0) {
                            if (numValueOf != null && numValueOf.intValue() == 1) {
                                str3 = "NORMAL";
                            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                                str3 = "GUIDE";
                            }
                        }
                    }
                }
                if (str3 != null) {
                    linkedHashMap.put("live_episode_sub_type", str3);
                }
                String liveRoomEnterFromMerge = LiveRoomEventParamUtils.getLiveRoomEnterFromMerge();
                if (liveRoomEnterFromMerge != null) {
                    linkedHashMap.put("enter_from_merge", liveRoomEnterFromMerge);
                }
                String liveRoomEnterMethod = LiveRoomEventParamUtils.getLiveRoomEnterMethod();
                if (liveRoomEnterMethod != null) {
                    linkedHashMap.put("enter_method", liveRoomEnterMethod);
                    return linkedHashMap;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cr.liv211", "groima", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveCrashTag", "get room info map error:" + e);
            }
        }
        return linkedHashMap;
    }
}
