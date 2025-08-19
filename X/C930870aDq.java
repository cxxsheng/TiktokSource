package X;

import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.SlimRoom;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aDq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930870aDq {
    public static void LJ(Map map) {
        if (map == null) {
            return;
        }
        for (String str : LiveVSLog.r) {
            map.remove(str);
        }
    }

    public static int LJFF(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return 2;
            }
            if (num.intValue() == 2) {
                return 1;
            }
            return 0;
        }
        return 0;
    }

    public static LiveVSLog LIZ(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        Room room2 = (Room) ModelUtilsKt.LIZ(Room.class, room);
        if (room2 != null) {
            LiveVSLog.p.getClass();
            return LIZIZ(room2);
        }
        return new LiveVSLog(null, null, null, null, 0, 8191);
    }

    public static int LIZLLL(IRoom iRoom) {
        IEpisodeExtraInfo episodeComponentData;
        IEpisodeExtraInfo episodeComponentData2;
        if (iRoom == null) {
            return 0;
        }
        Integer numValueOf = null;
        if (LiveVSLog.q) {
            IBaseStreamUrl streamUrl = iRoom.getStreamUrl();
            if (streamUrl != null) {
                numValueOf = Integer.valueOf(streamUrl.getStreamOrientation());
            }
            int iLJFF = LJFF(numValueOf);
            if (iRoom.isVrRoom()) {
                return 2;
            }
            return iLJFF;
        }
        IEpisodeExtraInfo episodeComponentData3 = iRoom.getEpisodeComponentData();
        if (episodeComponentData3 != null && episodeComponentData3.style() == 0 && (episodeComponentData2 = iRoom.getEpisodeComponentData()) != null) {
            IBaseStreamUrl streamUrl2 = iRoom.getStreamUrl();
            if (streamUrl2 != null) {
                numValueOf = Integer.valueOf(streamUrl2.getStreamOrientation());
            }
            episodeComponentData2.updateStyle(LJFF(numValueOf));
        }
        if (iRoom.isVrRoom() && (episodeComponentData = iRoom.getEpisodeComponentData()) != null) {
            episodeComponentData.updateStyle(2);
        }
        IEpisodeExtraInfo episodeComponentData4 = iRoom.getEpisodeComponentData();
        if (episodeComponentData4 == null) {
            return 0;
        }
        return episodeComponentData4.style();
    }

    public static LiveVSLog LIZIZ(Room room) {
        long j;
        String str;
        int i;
        boolean zIsInteractConfigExist;
        EpisodeMod episodeMod;
        EpisodeMod episodeMod2;
        String str2;
        Intrinsics.checkNotNullParameter(room, "room");
        LiveVSLog liveVSLog = new LiveVSLog(null, null, null, null, 0, 8191);
        EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
        long j2 = -1;
        if (episodeExtraInfo != null) {
            j = episodeExtraInfo.id;
        } else {
            j = -1;
        }
        String strValueOf = String.valueOf(j);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        liveVSLog.c = strValueOf;
        EpisodeExtraInfo episodeExtraInfo2 = room.episodeExtra;
        String str3 = "";
        if (episodeExtraInfo2 == null || (str = episodeExtraInfo2.itemId) == null) {
            str = "";
        }
        liveVSLog.a = str;
        String strValueOf2 = String.valueOf(room.getId());
        Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
        liveVSLog.b = strValueOf2;
        EpisodeExtraInfo episodeExtraInfo3 = room.episodeExtra;
        if (episodeExtraInfo3 != null && (str2 = episodeExtraInfo3.seasonId) != null) {
            str3 = str2;
        }
        liveVSLog.d = str3;
        EpisodeExtraInfo episodeExtraInfo4 = room.episodeExtra;
        if (episodeExtraInfo4 != null) {
            j2 = episodeExtraInfo4.id;
        }
        String strValueOf3 = String.valueOf(j2);
        Intrinsics.checkNotNullParameter(strValueOf3, "<set-?>");
        liveVSLog.c = strValueOf3;
        EpisodeExtraInfo episodeExtraInfo5 = room.episodeExtra;
        int i2 = -1;
        if (episodeExtraInfo5 != null && (episodeMod2 = episodeExtraInfo5.mod) != null) {
            i = episodeMod2.episodeStage;
        } else {
            i = -1;
        }
        liveVSLog.g = i;
        LiveVSLog.p.getClass();
        liveVSLog.i = LIZLLL(room);
        EpisodeExtraInfo episodeExtraInfo6 = room.episodeExtra;
        if (episodeExtraInfo6 != null) {
            zIsInteractConfigExist = episodeExtraInfo6.isInteractConfigExist();
        } else {
            zIsInteractConfigExist = false;
        }
        liveVSLog.n = zIsInteractConfigExist;
        EpisodeExtraInfo episodeExtraInfo7 = room.episodeExtra;
        if (episodeExtraInfo7 != null && (episodeMod = episodeExtraInfo7.mod) != null) {
            i2 = episodeMod.episodeSubType;
        }
        liveVSLog.o = i2;
        return liveVSLog;
    }

    public static LiveVSLog LIZJ(SlimRoom room) {
        long j;
        String str;
        int i;
        int iLJFF;
        EpisodeMod episodeMod;
        Integer numValueOf;
        EpisodeMod episodeMod2;
        String str2;
        Intrinsics.checkNotNullParameter(room, "room");
        LiveVSLog liveVSLog = new LiveVSLog(null, null, null, null, 0, 8191);
        EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
        long j2 = -1;
        if (episodeExtraInfo != null) {
            j = episodeExtraInfo.id;
        } else {
            j = -1;
        }
        String strValueOf = String.valueOf(j);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        liveVSLog.c = strValueOf;
        EpisodeExtraInfo episodeExtraInfo2 = room.episodeExtra;
        String str3 = "";
        if (episodeExtraInfo2 == null || (str = episodeExtraInfo2.itemId) == null) {
            str = "";
        }
        liveVSLog.a = str;
        String strValueOf2 = String.valueOf(room.getId());
        Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
        liveVSLog.b = strValueOf2;
        EpisodeExtraInfo episodeExtraInfo3 = room.episodeExtra;
        if (episodeExtraInfo3 != null && (str2 = episodeExtraInfo3.seasonId) != null) {
            str3 = str2;
        }
        liveVSLog.d = str3;
        EpisodeExtraInfo episodeExtraInfo4 = room.episodeExtra;
        if (episodeExtraInfo4 != null) {
            j2 = episodeExtraInfo4.id;
        }
        String strValueOf3 = String.valueOf(j2);
        Intrinsics.checkNotNullParameter(strValueOf3, "<set-?>");
        liveVSLog.c = strValueOf3;
        EpisodeExtraInfo episodeExtraInfo5 = room.episodeExtra;
        int i2 = -1;
        if (episodeExtraInfo5 != null && (episodeMod2 = episodeExtraInfo5.mod) != null) {
            i = episodeMod2.episodeStage;
        } else {
            i = -1;
        }
        liveVSLog.g = i;
        LiveVSLog.p.getClass();
        boolean zIsInteractConfigExist = false;
        if (LiveVSLog.q) {
            StreamUrl streamUrl = room.getStreamUrl();
            if (streamUrl != null) {
                numValueOf = Integer.valueOf(streamUrl.streamOrientation);
            } else {
                numValueOf = null;
            }
            iLJFF = LJFF(numValueOf);
        } else {
            EpisodeExtraInfo episodeExtraInfo6 = room.episodeExtra;
            if (episodeExtraInfo6 != null) {
                iLJFF = episodeExtraInfo6.style;
            } else {
                iLJFF = 0;
            }
        }
        liveVSLog.i = iLJFF;
        EpisodeExtraInfo episodeExtraInfo7 = room.episodeExtra;
        if (episodeExtraInfo7 != null) {
            zIsInteractConfigExist = episodeExtraInfo7.isInteractConfigExist();
        }
        liveVSLog.n = zIsInteractConfigExist;
        EpisodeExtraInfo episodeExtraInfo8 = room.episodeExtra;
        if (episodeExtraInfo8 != null && (episodeMod = episodeExtraInfo8.mod) != null) {
            i2 = episodeMod.episodeSubType;
        }
        liveVSLog.o = i2;
        return liveVSLog;
    }

    public static void LJI(LiveVSLog liveVSLog, Map map) {
        if (map == null) {
            return;
        }
        for (String str : LiveVSLog.r) {
            map.remove(str);
        }
        if (liveVSLog == null) {
            return;
        }
        map.putAll(liveVSLog.LIZ());
    }
}
