package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1883907Ji {
    public static final IRoom LIZ = (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class));

    public static final EpisodeExtraInfo LIZ(IRoom iRoom) {
        IEpisodeExtraInfo episodeComponentData;
        if (iRoom != null) {
            episodeComponentData = iRoom.getEpisodeComponentData();
        } else {
            episodeComponentData = null;
        }
        if (!(episodeComponentData instanceof EpisodeExtraInfo)) {
            return null;
        }
        return (EpisodeExtraInfo) episodeComponentData;
    }

    public static final boolean LIZIZ(IRoom iRoom) {
        EpisodeExtraInfo episodeExtraInfoLIZ;
        VSLinkedRoomInfo vSLinkedRoomInfo;
        List<VSLinkedRoomNode> rooms;
        if (iRoom == null || (episodeExtraInfoLIZ = LIZ(iRoom)) == null || (vSLinkedRoomInfo = episodeExtraInfoLIZ.vsLinkedRoomInfo) == null || (rooms = vSLinkedRoomInfo.getRooms()) == null || !(!rooms.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final IRoom LJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_room", (String) LIZ);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (IRoom) obj;
    }

    public static final boolean LIZJ(IRoom iRoom) {
        IEpisodeExtraInfo episodeComponentData;
        List<? extends IVSCameraInfo> cameraInfos;
        if (iRoom != null && (episodeComponentData = iRoom.getEpisodeComponentData()) != null && (cameraInfos = episodeComponentData.getCameraInfos()) != null) {
            for (Object obj : cameraInfos) {
                if (((IVSCameraInfo) obj).isPaidCamera()) {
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

    public static final boolean LIZLLL(IRoom iRoom) {
        EpisodeExtraInfo episodeExtraInfoLIZ;
        VSLinkedRoomInfo vSLinkedRoomInfo;
        List<VSLinkedRoomNode> rooms;
        EpisodeExtraInfo episodeExtraInfoLIZ2;
        VSLinkedRoomInfo vSLinkedRoomInfo2;
        if (iRoom != null && (episodeExtraInfoLIZ = LIZ(iRoom)) != null && (vSLinkedRoomInfo = episodeExtraInfoLIZ.vsLinkedRoomInfo) != null && (rooms = vSLinkedRoomInfo.getRooms()) != null && (!rooms.isEmpty()) && (episodeExtraInfoLIZ2 = LIZ(iRoom)) != null && (vSLinkedRoomInfo2 = episodeExtraInfoLIZ2.vsLinkedRoomInfo) != null && Intrinsics.areEqual(vSLinkedRoomInfo2.isMainRoom(), Boolean.FALSE)) {
            return true;
        }
        return false;
    }
}
