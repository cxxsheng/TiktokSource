package X;

import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.im.infra.utils.NullableExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907960Zct {
    public static final StreamUrl LIZIZ(Room room) {
        IBaseStreamUrl iBaseStreamUrl;
        EpisodeExtraInfo episodeExtraInfo;
        VSCameraInfo vSCameraInfo;
        if (!LIZLLL(room)) {
            return null;
        }
        if (room != null && (episodeExtraInfo = room.episodeExtra) != null && (vSCameraInfo = episodeExtraInfo.priorityCameraInfo) != null) {
            iBaseStreamUrl = vSCameraInfo.streamUrl;
        } else {
            iBaseStreamUrl = null;
        }
        if (!(iBaseStreamUrl instanceof StreamUrl)) {
            return null;
        }
        return (StreamUrl) iBaseStreamUrl;
    }

    public static final boolean LIZJ(Room room) {
        EpisodeExtraInfo episodeExtraInfo;
        VSCameraInfo vSCameraInfo;
        IBaseStreamUrl iBaseStreamUrl;
        Integer numValueOf;
        if (!LIZLLL(room) || room == null || (episodeExtraInfo = room.episodeExtra) == null || (vSCameraInfo = episodeExtraInfo.priorityCameraInfo) == null || (iBaseStreamUrl = vSCameraInfo.streamUrl) == null || (numValueOf = Integer.valueOf(iBaseStreamUrl.getVrType())) == null) {
            return false;
        }
        if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(Room room) {
        VSCameraInfo vSCameraInfo;
        VSCameraInfo vSCameraInfo2;
        if (room == null || !room.isMergeVSRoom()) {
            return false;
        }
        EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
        Long lValueOf = null;
        if (episodeExtraInfo != null && episodeExtraInfo.priorityCameraInfo != null && episodeExtraInfo != null && (vSCameraInfo = episodeExtraInfo.priorityCameraInfo) != null && vSCameraInfo.streamUrl != null) {
            if (episodeExtraInfo != null && (vSCameraInfo2 = episodeExtraInfo.priorityCameraInfo) != null) {
                lValueOf = Long.valueOf(vSCameraInfo2.cameraId);
            }
            if (NullableExtensionsKt.LIZIZ(lValueOf) > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZ(Room room, String str) {
        String multiStreamData;
        if (str == null || !LIZLLL(room)) {
            return false;
        }
        StreamUrl streamUrlLIZIZ = LIZIZ(room);
        if (streamUrlLIZIZ != null) {
            multiStreamData = streamUrlLIZIZ.getMultiStreamData();
        } else {
            multiStreamData = null;
        }
        if (!Intrinsics.areEqual(multiStreamData, str)) {
            return false;
        }
        return true;
    }
}
