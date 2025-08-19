package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AoK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194771AoK {
    public static final String LIZ(MDLunaDataSource mDLunaDataSource) {
        VideoPlayable videoPlayable;
        Video video;
        TrackPlayable trackPlayable;
        Track track;
        Intrinsics.checkNotNullParameter(mDLunaDataSource, "<this>");
        IPlayable lunaOriginData = mDLunaDataSource.getLunaOriginData();
        if (lunaOriginData instanceof TrackPlayable) {
            IPlayable lunaOriginData2 = mDLunaDataSource.getLunaOriginData();
            if (!(lunaOriginData2 instanceof TrackPlayable) || (trackPlayable = (TrackPlayable) lunaOriginData2) == null || (track = trackPlayable.getTrack()) == null) {
                return null;
            }
            return C2194571Ao0.LJFF(track);
        }
        if (!(lunaOriginData instanceof VideoPlayable)) {
            return null;
        }
        IPlayable lunaOriginData3 = mDLunaDataSource.getLunaOriginData();
        if (!(lunaOriginData3 instanceof VideoPlayable) || (videoPlayable = (VideoPlayable) lunaOriginData3) == null || (video = videoPlayable.getVideo()) == null) {
            return null;
        }
        return C2194701AoD.LIZ(video);
    }
}
