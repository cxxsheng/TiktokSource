package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;

/* renamed from: X.06sK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1786106sK {
    public static final Boolean LIZ = VSSettingKeys.LIVE_VS_USE_STREAM_ORIENTATION.getValue();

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

    public static int LIZ(IVSCameraInfo iVSCameraInfo) {
        boolean z;
        IBaseStreamUrl streamUrl;
        Integer numValueOf;
        if (iVSCameraInfo == null) {
            return 0;
        }
        if (LIZ.booleanValue()) {
            IBaseStreamUrl streamUrl2 = iVSCameraInfo.getStreamUrl();
            if (streamUrl2 != null && streamUrl2.getVrType() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z || ((streamUrl = iVSCameraInfo.getStreamUrl()) != null && streamUrl.getVrType() == 2)) {
                return 2;
            }
            IBaseStreamUrl streamUrl3 = iVSCameraInfo.getStreamUrl();
            if (streamUrl3 != null) {
                numValueOf = Integer.valueOf(streamUrl3.getStreamOrientation());
            } else {
                numValueOf = null;
            }
            return LIZJ(numValueOf);
        }
        return iVSCameraInfo.getStyle();
    }

    public static int LIZIZ(IRoom iRoom) {
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeExtraInfo episodeExtraInfo2;
        if (iRoom == null) {
            return 0;
        }
        Integer numValueOf = null;
        if (LIZ.booleanValue()) {
            IBaseStreamUrl streamUrl = iRoom.getStreamUrl();
            if (streamUrl != null) {
                numValueOf = Integer.valueOf(streamUrl.getStreamOrientation());
            }
            int iLIZJ = LIZJ(numValueOf);
            if (iRoom.getVRType() == 1 || iRoom.getVRType() == 2) {
                return 2;
            }
            return iLIZJ;
        }
        IEpisodeExtraInfo episodeComponentData = iRoom.getEpisodeComponentData();
        if (episodeComponentData != null && episodeComponentData.style() == 0) {
            IEpisodeExtraInfo episodeComponentData2 = iRoom.getEpisodeComponentData();
            if ((episodeComponentData2 instanceof EpisodeExtraInfo) && (episodeExtraInfo2 = (EpisodeExtraInfo) episodeComponentData2) != null) {
                IBaseStreamUrl streamUrl2 = iRoom.getStreamUrl();
                if (streamUrl2 != null) {
                    numValueOf = Integer.valueOf(streamUrl2.getStreamOrientation());
                }
                episodeExtraInfo2.style = LIZJ(numValueOf);
            }
        }
        if (iRoom.getVRType() == 1 || iRoom.getVRType() == 2) {
            IEpisodeExtraInfo episodeComponentData3 = iRoom.getEpisodeComponentData();
            if ((episodeComponentData3 instanceof EpisodeExtraInfo) && (episodeExtraInfo = (EpisodeExtraInfo) episodeComponentData3) != null) {
                episodeExtraInfo.style = 2;
            }
        }
        IEpisodeExtraInfo episodeComponentData4 = iRoom.getEpisodeComponentData();
        if (episodeComponentData4 == null) {
            return 0;
        }
        return episodeComponentData4.style();
    }
}
