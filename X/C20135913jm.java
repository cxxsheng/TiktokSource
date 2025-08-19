package X;

import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.follow.preload.player.FollowPreloadPlaySessionManager$registerPlayerEvents$1;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.experiment.PrerenderWithoutSurfaceOptExperiment;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.13jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20135913jm {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r1v5, types: [X.0Uu4, X.13jp] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0Uu4, X.13jn] */
    public static void LIZ(Aweme aweme) {
        final String aid;
        if (!C217400lt.LIZ) {
            return;
        }
        if (aweme == null) {
            CrashlyticsWrapper.log("PreloadPlaySessionTAG", "tryPrepareFirstVideo() exception aweme is null");
            return;
        }
        if (C1233890i6a.LIZ && (aid = aweme.getAid()) != null && aid.length() != 0) {
            ?? r5 = new InterfaceC791210Uu4<C20081513b0>() { // from class: X.13jn
                @Override // X.InterfaceC791210Uu4
                public final void accept(C20081513b0 c20081513b0) {
                    C1233880i6Z.LIZIZ("player_prepared");
                    C20091713ce.LJIJI.LIZIZ.LIZLLL(aid, this);
                }
            };
            C20091713ce c20091713ce = C20091713ce.LJIJI;
            c20091713ce.LIZIZ.LIZJ(aid, r5);
            ?? r1 = new InterfaceC791210Uu4<C20057313Tc>() { // from class: X.13jp
                @Override // X.InterfaceC791210Uu4
                public final void accept(C20057313Tc c20057313Tc) {
                    if (!C1233880i6Z.LIZ.contains("player_first_render")) {
                        C1233880i6Z.LIZIZ("player_first_render");
                        FamiliarFeedCommonExtensionsKt.LIZIZ(RunnableC1233870i6Y.a);
                    }
                    C20091713ce.LJIJI.LIZJ.LIZLLL(aid, this);
                }
            };
            c20091713ce.LIZJ.LIZJ(aid, r1);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new FollowPreloadPlaySessionManager$registerPlayerEvents$1(aid, r5, r1, null), 3, null);
        }
        Video video = aweme.getVideo();
        if (video == null) {
            return;
        }
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        video.setRationAndSourceId(aid2);
        C20073313Zg c20073313Zg = new C20073313Zg();
        c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIIZ(video);
        c20073313Zg.LIZ.setNeedCookie(video.isNeedSetCookie());
        boolean zLIZ = PrerenderWithoutSurfaceOptExperiment.LIZ();
        PlayRequest playRequest = c20073313Zg.LIZ;
        playRequest.LJJIJIIJIL = zLIZ;
        playRequest.LJJIJL = true;
        c20073313Zg.LJ("follow_preload");
        if (SubtitleAndTranslationExp.LIZIZ()) {
            c20073313Zg.LIZLLL(C20065313We.LIZ(null, aweme, null));
        }
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLLILLLL(c20073313Zg.LIZ());
        CrashlyticsWrapper.log("PreloadPlaySessionTAG", "tryPrepareFirstVideo() prepare success");
        C1233880i6Z.LIZIZ("prerender_player");
    }
}
