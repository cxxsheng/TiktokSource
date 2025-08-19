package X;

import com.ss.android.ugc.aweme.abtest.VideoPreloadExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.model.router.RelatedVideoPlaySharedInfo;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.resolution.ResolutionWrapper;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;

/* renamed from: X.0tiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680110tiI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, RelatedVideoPlaySharedInfo relatedVideoPlaySharedInfo) {
        Long position;
        if (((Boolean) VideoPreloadExperiment.LIZ.getValue()).booleanValue() && aweme.getAid() != null && aweme.getVideo() != null) {
            Video video = aweme.getVideo();
            if (video != null) {
                video.setSourceId(aweme.getAid());
            }
            C20073313Zg c20073313Zg = new C20073313Zg();
            SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(aweme.getVideo());
            PlayRequest playRequest = c20073313Zg.LIZ;
            playRequest.LIZJ = simVideoLJIIIZ;
            int iLongValue = 0;
            playRequest.setLoop(false);
            c20073313Zg.LIZ.setRequireSurface(false);
            if (relatedVideoPlaySharedInfo != null && (position = relatedVideoPlaySharedInfo.getPosition()) != null) {
                iLongValue = (int) position.longValue();
            }
            c20073313Zg.LIZ.setInitialStartTimeMs(iLongValue);
            c20073313Zg.LIZ.LJ = ResolutionWrapper.SuperHigh.getResolution();
            c20073313Zg.LJFF("related_video_page");
            c20073313Zg.LJ("related_video_page");
            C1690690tzM.LIZJ().getClass();
            DPlayerFeedUtilsKt.LJI().prepareNext(c20073313Zg.LIZ());
        }
    }
}
