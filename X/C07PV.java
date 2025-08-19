package X;

import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.service.ILiveService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07PV, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07PV {
    public static final boolean LIZ;

    static {
        boolean zAreEqual;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            zAreEqual = Intrinsics.areEqual(liveService.getLiveSettingValue("live_vs_use_stream_orientation", Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        LIZ = zAreEqual;
    }

    public static int LIZJ(Integer num) {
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

    public static int LIZ(VSCameraInfo vSCameraInfo) {
        boolean z;
        IBaseStreamUrl iBaseStreamUrl;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(vSCameraInfo, "<this>");
        if (LIZ) {
            IBaseStreamUrl iBaseStreamUrl2 = vSCameraInfo.streamUrl;
            if (iBaseStreamUrl2 != null && iBaseStreamUrl2.getVrType() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z || ((iBaseStreamUrl = vSCameraInfo.streamUrl) != null && iBaseStreamUrl.getVrType() == 2)) {
                return 2;
            }
            IBaseStreamUrl iBaseStreamUrl3 = vSCameraInfo.streamUrl;
            if (iBaseStreamUrl3 != null) {
                numValueOf = Integer.valueOf(iBaseStreamUrl3.getStreamOrientation());
            } else {
                numValueOf = null;
            }
            return LIZJ(numValueOf);
        }
        return vSCameraInfo.style;
    }

    public static int LIZIZ(Room room) {
        EpisodeExtraInfo episodeComponentData;
        EpisodeExtraInfo episodeComponentData2;
        if (room == null) {
            return 0;
        }
        Integer numValueOf = null;
        if (LIZ) {
            StreamUrl streamUrl = room.getStreamUrl();
            if (streamUrl != null) {
                numValueOf = Integer.valueOf(streamUrl.streamOrientation);
            }
            int iLIZJ = LIZJ(numValueOf);
            if (room.isVrRoom()) {
                return 2;
            }
            return iLIZJ;
        }
        EpisodeExtraInfo episodeComponentData3 = room.getEpisodeComponentData();
        if (episodeComponentData3 != null && episodeComponentData3.style == 0 && (episodeComponentData2 = room.getEpisodeComponentData()) != null) {
            StreamUrl streamUrl2 = room.getStreamUrl();
            if (streamUrl2 != null) {
                numValueOf = Integer.valueOf(streamUrl2.streamOrientation);
            }
            episodeComponentData2.style = LIZJ(numValueOf);
        }
        if (room.isVrRoom() && (episodeComponentData = room.getEpisodeComponentData()) != null) {
            episodeComponentData.style = 2;
        }
        EpisodeExtraInfo episodeComponentData4 = room.getEpisodeComponentData();
        if (episodeComponentData4 == null) {
            return 0;
        }
        return episodeComponentData4.style;
    }
}
