package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AmH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193501AmH {
    public static final boolean LIZIZ(IPlayable iPlayable) {
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        return LIZ(iPlayable).LIZ;
    }

    public static final boolean LIZJ(IPlayable iPlayable) {
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if (iPlayable instanceof TrackPlayable) {
            Track track = ((TrackPlayable) iPlayable).getTrack();
            Intrinsics.checkNotNullParameter(track, "<this>");
            return track.getOnlyVipPlayable();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C20300014Ol LIZ(IPlayable iPlayable) {
        C20300014Ol c20300014Ol;
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if (iPlayable instanceof TrackPlayable) {
            TrackPlayable trackPlayable = (TrackPlayable) iPlayable;
            c20300014Ol = new C20300014Ol(trackPlayable.getTrack().isCollected(), trackPlayable.getTrack().getCountCollected());
        } else if (iPlayable instanceof VideoPlayable) {
            VideoPlayable videoPlayable = (VideoPlayable) iPlayable;
            c20300014Ol = new C20300014Ol(videoPlayable.getVideo().isCollected(), videoPlayable.getVideo().getCountCollected());
        } else {
            c20300014Ol = new C20300014Ol(false, 0);
        }
        MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
        if (mediaCollectServiceLIZ != null) {
            String id = iPlayable.getOriginalID();
            Intrinsics.checkNotNullParameter(id, "id");
            Object obj = mediaCollectServiceLIZ.LIZIZ.get(id);
            if (obj != 0) {
                c20300014Ol = obj;
            }
            return c20300014Ol;
        }
        return c20300014Ol;
    }
}
