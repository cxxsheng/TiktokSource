package X;

import android.view.Surface;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.video.experiment.PrerenderWithoutSurfaceOptExperiment;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697810uAq {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4, long r5, java.lang.Boolean r7) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 != 0) goto Lc
            return
        Lc:
            java.lang.String r0 = r4.getAid()
            X.C13YK.LIZJ(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.playlet.exp.PlayletPreloadSizeExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L24
            r5 = 921600(0xe1000, double:4.55331E-318)
        L24:
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            r3 = 0
            if (r0 == 0) goto L51
            boolean r1 = r0.LJ(r4)
            r0 = 1
            if (r1 != r0) goto L51
        L32:
            r2 = 2
            if (r0 == 0) goto L57
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager r0 = X.C13U1.LIZ()
            r0.cancelAll()
            com.ss.android.ugc.aweme.video.preload.PreloadType$Normal r1 = com.ss.android.ugc.aweme.video.preload.PreloadType.Normal.INSTANCE
            com.ss.android.ugc.aweme.video.preload.IPreloader$TaskConfig r0 = new com.ss.android.ugc.aweme.video.preload.IPreloader$TaskConfig
            r0.<init>(r3)
            r0.LIZ = r2
            X.C13S7.LJIIL(r4, r5, r1, r0)
            return
        L51:
            r0 = 0
            goto L32
        L53:
            X.C13S7.LJIIJ(r5, r4)
            return
        L57:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager r0 = X.C13U1.LIZ()
            r0.cancelAll()
            com.ss.android.ugc.aweme.video.preload.PreloadType$Normal r1 = com.ss.android.ugc.aweme.video.preload.PreloadType.Normal.INSTANCE
            com.ss.android.ugc.aweme.video.preload.IPreloader$TaskConfig r0 = new com.ss.android.ugc.aweme.video.preload.IPreloader$TaskConfig
            r0.<init>(r3)
            r0.LIZ = r2
            X.C13S7.LJIIL(r4, r5, r1, r0)
            return
        L73:
            X.C13S7.LJIIJ(r5, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1697810uAq.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, long, java.lang.Boolean):void");
    }

    public static void LIZJ(Aweme aweme, boolean z, boolean z2, int i, Boolean bool) {
        PlayRequest playRequestLIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1694630u5i.LIZ(aweme) || (playRequestLIZ = LIZ(aweme, z, z2, i, null, bool)) == null) {
            return;
        }
        C1690690tzM.LIZJ().getClass();
        DPlayerFeedUtilsKt.LJI().prepareNext(playRequestLIZ);
    }

    public static PlayRequest LIZ(Aweme aweme, boolean z, boolean z2, int i, Surface surface, Boolean bool) {
        SimPlayOption simPlayOption;
        SimPlayOption simPlayOption2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        if (video == null) {
            return null;
        }
        C13YK.LIZJ(aweme.getAid());
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null && iAwemeServiceLJIJI.LJ(aweme)) {
            if (!z2) {
                return null;
            }
            if (z) {
                PlayerJatoHelper.onPreRender();
            }
            video.setRationAndSourceId(aweme.getAid());
            C20073313Zg c20073313Zg = new C20073313Zg();
            c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIJ(aweme.getAid(), video);
            boolean zLIZ = PrerenderWithoutSurfaceOptExperiment.LIZ();
            PlayRequest playRequest = c20073313Zg.LIZ;
            playRequest.LJJIJIIJIL = zLIZ;
            playRequest.LJJLIIIJJIZ = true;
            playRequest.LJJIJL = true;
            playRequest.setInitialStartTimeMs(i);
            if (surface != null) {
                c20073313Zg.LIZ.LJIILIIL = surface;
            }
            PlayRequest playRequestLIZ = c20073313Zg.LIZ();
            SimPlayOption simPlayOption3 = playRequestLIZ.LJJLIIIJLJLI;
            if (simPlayOption3 != null) {
                simPlayOption3.LJIIJJI = C1698550uC2.LIZ(aweme);
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE) && (simPlayOption2 = playRequestLIZ.LJJLIIIJLJLI) != null) {
                simPlayOption2.LJIIL = true;
            }
            return playRequestLIZ;
        }
        if (z) {
            PlayerJatoHelper.onPreRender();
        }
        video.setRationAndSourceId(aweme.getAid());
        C20073313Zg c20073313Zg2 = new C20073313Zg();
        c20073313Zg2.LIZ.LIZJ = C20055213Sh.LJIIJ(aweme.getAid(), video);
        boolean zLIZ2 = PrerenderWithoutSurfaceOptExperiment.LIZ();
        PlayRequest playRequest2 = c20073313Zg2.LIZ;
        playRequest2.LJJIJIIJIL = zLIZ2;
        playRequest2.LJJLIIIJJIZ = true;
        playRequest2.LJJIJL = true;
        playRequest2.setInitialStartTimeMs(i);
        if (surface != null) {
            c20073313Zg2.LIZ.LJIILIIL = surface;
        }
        PlayRequest playRequestLIZ2 = c20073313Zg2.LIZ();
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (simPlayOption = playRequestLIZ2.LJJLIIIJLJLI) != null) {
            simPlayOption.LJIIL = true;
        }
        return playRequestLIZ2;
    }
}
