package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.PrepareConfig;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.ugc.aweme.VideoInsertionAdConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20111113fm {
    public final AnonymousClass1450 LIZ;
    public final OnUIPlayListener LIZIZ;
    public final InterfaceC20097713dc LIZJ;
    public final InterfaceC20111213fn LIZLLL;
    public final InterfaceC20111413fp LJ;
    public final String LJFF;
    public boolean LJI;
    public boolean LJII;

    public final boolean LIZIZ(Aweme aweme) {
        String aid;
        boolean z;
        String str;
        String str2;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        PrepareData prepareDataLJIIZILJ;
        ISimPlayer.IVideoInfoProvider videoInfoProvider2;
        PrepareData prepareDataLJJII;
        ISimPlayer.IPlayState playState;
        Aweme aweme2 = this.LIZ.LIZ;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            return false;
        }
        ISimPlayer iSimPlayer = this.LIZ.LJII;
        if (iSimPlayer != null && (playState = iSimPlayer.getPlayState()) != null && playState.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        ISimPlayer iSimPlayer2 = this.LIZ.LJII;
        String aid2 = null;
        if (iSimPlayer2 != null && (videoInfoProvider2 = iSimPlayer2.getVideoInfoProvider()) != null && (prepareDataLJJII = videoInfoProvider2.LJJII()) != null) {
            str = prepareDataLJJII.LJI;
        } else {
            str = null;
        }
        if (z) {
            return false;
        }
        ISimPlayer iSimPlayer3 = this.LIZ.LJII;
        if (iSimPlayer3 != null && (videoInfoProvider = iSimPlayer3.getVideoInfoProvider()) != null && (prepareDataLJIIZILJ = videoInfoProvider.LJIIZILJ()) != null) {
            str2 = prepareDataLJIIZILJ.LJI;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(aid, str2) || !AwemeRawAdExtensions.LJIIZILJ(str)) {
            return false;
        }
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        if (!Intrinsics.areEqual(aid2, str) || this.LJII) {
            return false;
        }
        return true;
    }

    public final void LIZ(Aweme aweme, Surface surface) {
        VideoInsertionAdConfig videoInsertionAdConfig;
        List<Long> list;
        Long l;
        String aid;
        String str;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        PrepareData prepareDataLJIIZILJ;
        if (this.LJ.LIZ()) {
            return;
        }
        if (aweme == null) {
            this.LIZLLL.LIZJ("adAweme is null");
            return;
        }
        if (surface == null) {
            this.LIZLLL.LIZJ("adSurface is null");
            return;
        }
        Aweme aweme2 = this.LIZ.LIZ;
        if (aweme2 != null && (videoInsertionAdConfig = aweme2.insertionAdConfig) != null && (list = videoInsertionAdConfig.insertTime) != null && (l = (Long) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            long jLongValue = l.longValue();
            Aweme aweme3 = this.LIZ.LIZ;
            if (aweme3 != null && (aid = aweme3.getAid()) != null) {
                ISimPlayer iSimPlayer = this.LIZ.LJII;
                UrlModel originCover = null;
                if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null && (prepareDataLJIIZILJ = videoInfoProvider.LJIIZILJ()) != null) {
                    str = prepareDataLJIIZILJ.LJI;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(aid, str)) {
                    ALog.i(this.LJFF, "initAdPlayer, is not the correct integrated player, return");
                    this.LIZLLL.LIZJ("initAdPlayer, is not the correct integrated player, return");
                    return;
                }
                boolean zLIZIZ = LIZIZ(aweme);
                if (this.LJI && zLIZIZ) {
                    ALog.i(this.LJFF, "initAdPlayer, adPlayer init completed, return");
                    this.LIZLLL.LIZ();
                    return;
                }
                ALog.i(this.LJFF, "initAdPlayer start");
                this.LJI = true;
                this.LIZLLL.LIZIZ(zLIZIZ);
                if (zLIZIZ) {
                    ALog.i(this.LJFF, "initAdPlayer, adPlayerExist, reuse");
                    ISimPlayer iSimPlayer2 = this.LIZ.LJII;
                    if (iSimPlayer2 != null) {
                        iSimPlayer2.setMidRollSurface(surface, true);
                    }
                } else {
                    ALog.i(this.LJFF, "initAdPlayer, adPlayerNotExist, create");
                    this.LJII = false;
                    Video video = aweme.getVideo();
                    if (video != null) {
                        video.setSourceId(aweme.getAid());
                    }
                    PrepareConfig normalConfig = PrepareConfig.getNormalConfig();
                    normalConfig.setLoop(false);
                    normalConfig.setTag("mid_roll_ads");
                    normalConfig.setSubTag(this.LIZ.LJ);
                    C20073313Zg c20073313Zg = new C20073313Zg();
                    c20073313Zg.LIZ.LJIJJ = normalConfig;
                    SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(aweme.getVideo());
                    PlayRequest playRequest = c20073313Zg.LIZ;
                    playRequest.LIZJ = simVideoLJIIIZ;
                    playRequest.setLoop(true);
                    c20073313Zg.LJFF("mid_roll_ads");
                    c20073313Zg.LJ(this.LIZ.LJ);
                    PlayRequest playRequest2 = c20073313Zg.LIZ;
                    playRequest2.LJJLIIIIJ = true;
                    playRequest2.LJJLIIIJLLLLLLLZ = true;
                    Video video2 = aweme.getVideo();
                    if (video2 != null) {
                        originCover = video2.getOriginCover();
                    }
                    SimUrlModel simUrlModelLJIIIIZZ = C20055213Sh.LJIIIIZZ(originCover);
                    PlayRequest playRequest3 = c20073313Zg.LIZ;
                    playRequest3.LJJLIIJ = simUrlModelLJIIIIZZ;
                    playRequest3.LJJLIL = jLongValue;
                    playRequest3.LJIILIIL = surface;
                    ISimPlayer iSimPlayer3 = this.LIZ.LJII;
                    if (iSimPlayer3 != null) {
                        iSimPlayer3.prepareMidRoll(c20073313Zg.LIZ());
                    }
                }
                ISimPlayer iSimPlayer4 = this.LIZ.LJII;
                if (iSimPlayer4 != null) {
                    iSimPlayer4.setAdOnUIPlayListener(this.LIZIZ);
                }
                ISimPlayer iSimPlayer5 = this.LIZ.LJII;
                if (iSimPlayer5 != null) {
                    iSimPlayer5.setOnSurfaceSwitchListener(this.LIZJ);
                }
                this.LIZLLL.LIZLLL();
            }
        }
    }

    public C20111113fm(AnonymousClass1450 midAdParam, C202475144g adOnUIPlayListener, C202487144s onSurfaceSwitchListener, C202488144t playerListener, C20203713ui interceptor) {
        Intrinsics.checkNotNullParameter(midAdParam, "midAdParam");
        Intrinsics.checkNotNullParameter(adOnUIPlayListener, "adOnUIPlayListener");
        Intrinsics.checkNotNullParameter(onSurfaceSwitchListener, "onSurfaceSwitchListener");
        Intrinsics.checkNotNullParameter(playerListener, "playerListener");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LIZ = midAdParam;
        this.LIZIZ = adOnUIPlayListener;
        this.LIZJ = onSurfaceSwitchListener;
        this.LIZLLL = playerListener;
        this.LJ = interceptor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLVideoMidAdPlayAbility_");
        sb.append(midAdParam.LJ);
        this.LJFF = StringBuilderCache.release(sb);
    }
}
