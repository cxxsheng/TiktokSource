package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoOptType;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.video.experiment.PrerenderWithoutSurfaceOptExperiment;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IALog;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20073913Zm {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(ISimPlayer iSimPlayer, String str) {
        PrepareData prepareDataLJJIJIIJI;
        if (iSimPlayer == null || str == null || (prepareDataLJJIJIIJI = iSimPlayer.getVideoInfoProvider().LJJIJIIJI()) == null) {
            return false;
        }
        ISimPlayer.IPlayState playState = iSimPlayer.getPlayState();
        if (!Intrinsics.areEqual(prepareDataLJJIJIIJI.LJI, str)) {
            return false;
        }
        if (!playState.isPlaying() && !playState.isPaused()) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Aweme aweme, String str, C1688730twC c1688730twC) {
        C1690690tzM.LIZJ().getClass();
        LIZJ(aweme, str, c1688730twC, DPlayerFeedUtilsKt.LJI());
    }

    public static long LIZ(Aweme aweme, String str, C1688730twC c1688730twC) {
        Integer num;
        if (aweme == null) {
            return 0L;
        }
        if (c1688730twC != null && (num = c1688730twC.LIZJ) != null) {
            return num.intValue();
        }
        if (!((Boolean) ClickVideoPreOptExperiment.LJ.getValue()).booleanValue()) {
            return 0L;
        }
        return C1693360u3f.LIZLLL(aweme, str, "click_video_preload");
    }

    public static void LIZJ(Aweme aweme, String str, C1688730twC c1688730twC, ISimPlayer iSimPlayer) {
        String aid;
        VideoUrlModel properPlayAddr;
        Aweme forwardItem;
        Video video;
        ManualResolution manualResolution;
        if (!ClickVideoPreOptExperiment.LIZIZ(str)) {
            return;
        }
        C138O.LJ(new DaspSignal("nav_detail_page", true));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryOptVideoWhenClick sourceId ");
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", optType ");
        Lazy lazy = ClickVideoPreOptExperiment.LJFF;
        sb.append(lazy.getValue());
        StringBuilderCache.release(sb);
        if (((Boolean) ClickVideoPreOptExperiment.LIZLLL.getValue()).booleanValue()) {
            C13U1.LIZ().cancelAll();
        }
        int i = C20102513eO.LIZ[((ClickVideoOptType) lazy.getValue()).ordinal()];
        if (i != 1) {
            if (i == 2 && iSimPlayer != null && aweme != null) {
                String aid3 = aweme.getAid();
                if (aweme.isForwardAweme()) {
                    forwardItem = aweme.getForwardItem();
                    if (forwardItem == null) {
                        return;
                    }
                } else {
                    forwardItem = aweme;
                }
                if (!forwardItem.isLive() && !C21629519e6.LJJJIL(forwardItem) && (video = forwardItem.getVideo()) != null) {
                    if (((Boolean) ClickVideoPreOptExperiment.LIZJ.getValue()).booleanValue() && forwardItem.getAwemeType() != 0) {
                        return;
                    }
                    C19909812oP c19909812oP = (C19909812oP) ClickVideoPreOptExperiment.LJII.getValue();
                    if (c19909812oP.LIZJ() && LIZIZ(iSimPlayer, aid3)) {
                        return;
                    }
                    if (c19909812oP.LIZIZ()) {
                        PlayerJatoHelper.onPreRender();
                    }
                    C20073313Zg c20073313Zg = new C20073313Zg();
                    c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIJ(aid3, video);
                    c20073313Zg.LIZ.LJJIJIIJIL = PrerenderWithoutSurfaceOptExperiment.LIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append("_click_preload");
                    c20073313Zg.LJ(StringBuilderCache.release(sb2));
                    c20073313Zg.LIZ.LJJLIIIJJIZ = true;
                    c20073313Zg.LIZIZ("CLICK");
                    c20073313Zg.LIZ.LJJIJL = true;
                    c20073313Zg.LIZLLL(C20065313We.LIZ(null, aweme, "_click_preload"));
                    PlayRequest playRequestLIZ = c20073313Zg.LIZ();
                    if (c1688730twC != null && (manualResolution = c1688730twC.LIZIZ) != null) {
                        playRequestLIZ.LJFF = manualResolution;
                    }
                    playRequestLIZ.setInitialStartTimeMs((int) LIZ(forwardItem, str, c1688730twC));
                    if (c1688730twC != null) {
                        playRequestLIZ.LJIILJJIL = c1688730twC.LIZ;
                    }
                    SimVideo simVideo = playRequestLIZ.LIZJ;
                    if (simVideo != null) {
                        Bundle bundleLIZ = C13Z2.LIZ(simVideo.getMeta());
                        playRequestLIZ.LJJLI = bundleLIZ;
                        if (bundleLIZ.getInt("use_effect", 0) == 1) {
                            playRequestLIZ.LJIIZILJ = "nake_3d";
                            if (C687002fR.LIZ()) {
                                IALog iALogLIZ = C20059413Tx.LIZ();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("tryPrerenderWhenClick aid: ");
                                sb3.append(aid3);
                                sb3.append(" setAutoStereoscopyParams true");
                                iALogLIZ.e("PlayerManager", StringBuilderCache.release(sb3));
                            }
                        }
                    }
                    iSimPlayer.prepareNext(playRequestLIZ);
                    return;
                }
                return;
            }
            return;
        }
        C19909712oO c19909712oO = (C19909712oO) ClickVideoPreOptExperiment.LJI.getValue();
        if (aweme != null) {
            C13YK.LIZJ(aweme.getAid());
        }
        if (!C20058113Tk.LJIIIZ()) {
            C13U1.LIZ().cancelAll();
        }
        if (c19909712oO.LIZIZ()) {
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (LIZIZ(iSimPlayer, aid2)) {
                return;
            }
        }
        C20065013Wb c20065013Wb = new C20065013Wb();
        c20065013Wb.LIZ = LIZ(aweme, str, c1688730twC);
        C13S7.LJIILIIL(aweme, 0L, PreloadType.Normal.INSTANCE, null, c20065013Wb);
        if (aweme == null || aweme.getVideo() == null) {
            return;
        }
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            video2.setSourceId(aweme.getAid());
        }
        Video video3 = aweme.getVideo();
        if (video3 == null || (properPlayAddr = video3.getProperPlayAddr()) == null) {
            return;
        }
        properPlayAddr.setSourceId(aweme.getAid());
    }
}
