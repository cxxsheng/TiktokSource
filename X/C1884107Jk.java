package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode;
import java.util.List;

/* renamed from: X.07Jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1884107Jk {
    public static final boolean LIZ(Room room) {
        EpisodeExtraInfo episodeComponentData;
        VSLinkedRoomInfo vSLinkedRoomInfo;
        List<VSLinkedRoomNode> rooms;
        if (room == null || (episodeComponentData = room.getEpisodeComponentData()) == null || (vSLinkedRoomInfo = episodeComponentData.vsLinkedRoomInfo) == null || (rooms = vSLinkedRoomInfo.getRooms()) == null || !(!rooms.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(Room room) {
        EpisodeExtraInfo episodeComponentData;
        List<VSCameraInfo> list;
        if (room == null || (episodeComponentData = room.getEpisodeComponentData()) == null || (list = episodeComponentData.cameraInfos) == null || !(!list.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(Room room) {
        EpisodeExtraInfo episodeComponentData;
        List<VSCameraInfo> list;
        if (room != null && (episodeComponentData = room.getEpisodeComponentData()) != null && (list = episodeComponentData.cameraInfos) != null) {
            for (Object obj : list) {
                if (((VSCameraInfo) obj).isPaidCamera()) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }
}
