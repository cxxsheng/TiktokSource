package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.CameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MainCameraMatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.07Jh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1883807Jh {
    public static final VSCameraInfo LIZ(long j, Room room) {
        EpisodeExtraInfo episodeComponentData;
        long j2;
        String str;
        long jLongValue;
        long matchId;
        List<Long> listEmptyList;
        MainCameraMatchInfo mainCameraMatchInfo;
        MainCameraMatchInfo mainCameraMatchInfo2;
        MainCameraMatchInfo mainCameraMatchInfo3;
        Long l;
        IImageModel iImageModel;
        Object next;
        long contentId;
        List<Long> listEmptyList2;
        IImageModel iImageModel2 = null;
        if (room == null || (episodeComponentData = room.getEpisodeComponentData()) == null) {
            return null;
        }
        long contentId2 = 0;
        if (episodeComponentData.defaultCameraId != j && j != 0) {
            List<VSCameraInfo> list = episodeComponentData.cameraInfos;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((VSCameraInfo) next).cameraId == j) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                VSCameraInfo vSCameraInfo = (VSCameraInfo) next;
                if (vSCameraInfo != null) {
                    if (vSCameraInfo.cameraMatchInfo == null) {
                        CameraMatchInfo cameraMatchInfo = new CameraMatchInfo();
                        MainCameraMatchInfo mainCameraMatchInfo4 = episodeComponentData.mainCameraMatchInfo;
                        if (mainCameraMatchInfo4 != null) {
                            contentId = mainCameraMatchInfo4.getContentId();
                        } else {
                            contentId = 0;
                        }
                        cameraMatchInfo.setContentId(contentId);
                        MainCameraMatchInfo mainCameraMatchInfo5 = episodeComponentData.mainCameraMatchInfo;
                        if (mainCameraMatchInfo5 != null) {
                            contentId2 = mainCameraMatchInfo5.getMatchId();
                        }
                        cameraMatchInfo.setMatchId(contentId2);
                        MainCameraMatchInfo mainCameraMatchInfo6 = episodeComponentData.mainCameraMatchInfo;
                        if (mainCameraMatchInfo6 == null || (listEmptyList2 = mainCameraMatchInfo6.getEventId()) == null) {
                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        cameraMatchInfo.setEventId(listEmptyList2);
                        vSCameraInfo.setCameraMathInfo(cameraMatchInfo);
                    }
                    return vSCameraInfo;
                }
            }
            return null;
        }
        VSCameraInfo vSCameraInfo2 = new VSCameraInfo();
        EpisodeExtraInfo episodeComponentData2 = room.getEpisodeComponentData();
        if (episodeComponentData2 != null) {
            j2 = episodeComponentData2.defaultCameraId;
        } else {
            j2 = 0;
        }
        vSCameraInfo2.cameraId = j2;
        vSCameraInfo2.cameraIdStr = String.valueOf(j2);
        EpisodeExtraInfo episodeComponentData3 = room.getEpisodeComponentData();
        if (episodeComponentData3 == null || (str = episodeComponentData3.mainCameraTitle) == null) {
            EpisodeExtraInfo episodeComponentData4 = room.getEpisodeComponentData();
            if (episodeComponentData4 != null) {
                str = episodeComponentData4.title;
            } else {
                str = null;
            }
        }
        vSCameraInfo2.title = str;
        EpisodeExtraInfo episodeComponentData5 = room.getEpisodeComponentData();
        if (episodeComponentData5 != null && (iImageModel = episodeComponentData5.mainCameraCover) != null) {
            iImageModel2 = iImageModel;
        } else {
            EpisodeExtraInfo episodeComponentData6 = room.getEpisodeComponentData();
            if (episodeComponentData6 != null) {
                iImageModel2 = episodeComponentData6.cover;
            }
        }
        vSCameraInfo2.cover = iImageModel2;
        vSCameraInfo2.verticalCover = room.getCover();
        vSCameraInfo2.streamUrl = room.getStreamUrl();
        vSCameraInfo2.style = C18470075d.LIZIZ(room);
        EpisodeExtraInfo episodeComponentData7 = room.getEpisodeComponentData();
        if (episodeComponentData7 != null && (l = episodeComponentData7.groupId) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        vSCameraInfo2.groupId = jLongValue;
        CameraMatchInfo cameraMatchInfo2 = new CameraMatchInfo();
        EpisodeExtraInfo episodeComponentData8 = room.getEpisodeComponentData();
        if (episodeComponentData8 != null && (mainCameraMatchInfo3 = episodeComponentData8.mainCameraMatchInfo) != null) {
            matchId = mainCameraMatchInfo3.getMatchId();
        } else {
            matchId = 0;
        }
        cameraMatchInfo2.setMatchId(matchId);
        EpisodeExtraInfo episodeComponentData9 = room.getEpisodeComponentData();
        if (episodeComponentData9 != null && (mainCameraMatchInfo2 = episodeComponentData9.mainCameraMatchInfo) != null) {
            contentId2 = mainCameraMatchInfo2.getContentId();
        }
        cameraMatchInfo2.setContentId(contentId2);
        EpisodeExtraInfo episodeComponentData10 = room.getEpisodeComponentData();
        if (episodeComponentData10 == null || (mainCameraMatchInfo = episodeComponentData10.mainCameraMatchInfo) == null || (listEmptyList = mainCameraMatchInfo.getEventId()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        cameraMatchInfo2.setEventId(listEmptyList);
        vSCameraInfo2.cameraMatchInfo = cameraMatchInfo2;
        return vSCameraInfo2;
    }
}
