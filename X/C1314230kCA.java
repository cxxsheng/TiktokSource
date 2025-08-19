package X;

import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.experiment.PrerenderWithoutSurfaceOptExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kCA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314230kCA {
    public static void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        if (video == null) {
            return;
        }
        video.setRationAndSourceId(aweme.getAid());
        C13U1.LIZ().cancelAll();
        IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
        C20073313Zg c20073313Zg = new C20073313Zg();
        c20073313Zg.LIZJ(aweme.getAid());
        c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIIZ(video);
        c20073313Zg.LIZ.setNeedCookie(video.isNeedSetCookie());
        boolean zLIZ = PrerenderWithoutSurfaceOptExperiment.LIZ();
        PlayRequest playRequest = c20073313Zg.LIZ;
        playRequest.LJJIJIIJIL = zLIZ;
        playRequest.LJJIJL = true;
        c20073313Zg.LJ("general_search_video_pre_render");
        ((FeedPlayerWrapperV3) iPlayerManagerLIZJ).LJLLILLLL(c20073313Zg.LIZ());
    }
}
