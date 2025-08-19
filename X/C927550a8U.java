package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a8U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927550a8U implements InterfaceC18371071i, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18371071i
    public final boolean enable() {
        return true;
    }

    @Override // X.InterfaceC18371071i
    public final void LIZ(int i) {
        C636870Ori.LIZLLL(i);
    }

    @Override // X.InterfaceC18371071i
    public final void LIZIZ(int i) {
        C636870Ori.LIZ(i);
    }

    @Override // X.InterfaceC18371071i
    public final void LIZJ(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        C636870Ori.LIZJ(hashCode(), map);
    }

    @Override // X.InterfaceC18371071i
    public final Map<String, String> LIZLLL(Episode episode) {
        Integer numValueOf;
        String strLIZ;
        Intrinsics.checkNotNullParameter(episode, "episode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String str = episode.seasonId;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("live_season_id", str);
            linkedHashMap.put("live_room_id", String.valueOf(episode.roomId));
            linkedHashMap.put("live_anchor_id", C1708206fl.LIZ(episode));
            EpisodeMod episodeMod = episode.episodeMod;
            if (episodeMod != null && (strLIZ = C927540a8T.LIZ(Integer.valueOf(episodeMod.episodeStage))) != null) {
                linkedHashMap.put("live_episode_stage", strLIZ);
            }
            EpisodeMod episodeMod2 = episode.episodeMod;
            String str2 = null;
            if (episodeMod2 != null) {
                numValueOf = Integer.valueOf(episodeMod2.episodeSubType);
            } else {
                numValueOf = null;
            }
            if (numValueOf == null || numValueOf.intValue() != 0) {
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    str2 = "NORMAL";
                } else if (numValueOf != null && numValueOf.intValue() == 2) {
                    str2 = "GUIDE";
                }
            }
            if (str2 != null) {
                linkedHashMap.put("live_episode_sub_type", str2);
                return linkedHashMap;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.liv211", "gepiima", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveCrashTag", "get episode info map error:" + e);
        }
        return linkedHashMap;
    }
}
