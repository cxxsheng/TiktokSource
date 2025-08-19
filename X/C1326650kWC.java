package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.resolution.ResolutionWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0kWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326650kWC implements OnUIPlayListener, InterfaceC20053613Rr, InterfaceC1326710kWI {
    public static final PlayStatusHelper f = new PlayStatusHelper();
    public FeedParam a;
    public final ArrayList<InterfaceC881480YbH> b;
    public final C881500YbJ c;
    public boolean d;
    public Aweme e;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // X.InterfaceC20053613Rr
    public final /* synthetic */ void onAllUrlInvalid(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // X.InterfaceC20053613Rr
    public final void onDownloadProgress(String str, long j, long j2) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
        C1024360ced.LIZIZ(this, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepare(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        OnUIPlayListener.CC.$default$onPlayRelease(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, boolean z) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str) {
        OnUIPlayListener.CC.$default$onPlaying(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
        OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSeekStart(String str, int i, float f2) {
        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f2) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f2);
    }

    @Override // X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2) {
        C1024360ced.LIZJ(this, str, i, i2, str2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    public final void LJ() {
        this.c.LIZ.getClass();
        ISimPlayer iSimPlayer = C1326850kWW.LIZ;
        iSimPlayer.pause();
        LJI(3);
        this.c.LIZ.getClass();
        iSimPlayer.getVideoInfoProvider().stopSamplePlayProgress();
    }

    public final void LJFF() {
        this.c.LIZ();
        C1326670kWE c1326670kWE = this.c.LIZ;
        c1326670kWE.getClass();
        ISimPlayer iSimPlayer = C1326850kWW.LIZ;
        iSimPlayer.setOnUIPlayListener(c1326670kWE.LIZ);
        iSimPlayer.resume();
        c1326670kWE.LIZ();
        LJI(4);
    }

    public final boolean LIZJ() {
        String str;
        String aid;
        this.c.LIZ.getClass();
        ISimPlayer iSimPlayer = C1326850kWW.LIZ;
        if (iSimPlayer.getVideoInfoProvider().LJJIJIIJI() == null) {
            str = "";
        } else {
            str = iSimPlayer.getVideoInfoProvider().LJJIJIIJI().LJI;
        }
        Aweme aweme = this.e;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompletedFirstTime(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayFailed(mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f2) {
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(f2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame(playerFirstFrameEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onRenderReady(playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onRetryOnError(mediaError);
        }
    }

    public final void LJI(int i) {
        if (i >= 0 && i <= 4) {
            PlayStatusHelper playStatusHelper = f;
            if (i != 0) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && playStatusHelper.LIZ == 3) {
                            playStatusHelper.LIZ = 4;
                            return;
                        }
                        return;
                    }
                    int i2 = playStatusHelper.LIZ;
                    if (i2 != 2 && i2 != 4) {
                        return;
                    }
                    playStatusHelper.LIZ = 3;
                    return;
                }
                if (playStatusHelper.LIZ != 0) {
                    return;
                }
                playStatusHelper.LIZ = 2;
                return;
            }
            if (playStatusHelper.LIZ != 3) {
                return;
            }
            playStatusHelper.LIZ = 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        C13J7.LIZ().LJJIJLIJ(this);
        C13J7.LIZ().LJIILL(this);
        Iterator<InterfaceC881480YbH> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPreparePlay(str);
        }
    }

    public final void LIZ(Aweme aweme) {
        this.e = aweme;
        final C1326670kWE c1326670kWE = this.c.LIZ;
        c1326670kWE.getClass();
        Video video = aweme.getVideo();
        c1326670kWE.LIZLLL = video;
        if (video != null) {
            View view = c1326670kWE.LIZIZ.getView();
            view.getLayoutParams().height = (int) (view.getMeasuredWidth() * ((c1326670kWE.LIZLLL.getHeight() * 1.0f) / c1326670kWE.LIZLLL.getWidth()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kWD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1326670kWE c1326670kWE2 = c1326670kWE;
                    if (c1326670kWE2.LJFF) {
                        c1326670kWE2.LIZIZ.getView();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        LJ();
        LJI(0);
        this.c.LIZ.getClass();
        C1326850kWW.LIZ.seek(0.0f);
        if (this.d) {
            LJFF();
            Iterator<InterfaceC881480YbH> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().LLJJJJLIIL();
            }
            Iterator<InterfaceC881480YbH> it2 = this.b.iterator();
            while (it2.hasNext()) {
                it2.next().onPlayCompleted(str);
            }
            Iterator<InterfaceC881480YbH> it3 = this.b.iterator();
            while (it3.hasNext()) {
                it3.next().onResumePlay(str);
            }
            return;
        }
        Iterator<InterfaceC881480YbH> it4 = this.b.iterator();
        while (it4.hasNext()) {
            it4.next().onPlayCompleted(str);
        }
    }

    public C1326650kWC(ViewGroup rootView, FeedParam param) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        this.b = new ArrayList<>();
        this.c = new C881500YbJ(rootView, this, false);
    }

    public static void LIZIZ(C1326650kWC c1326650kWC, Aweme aweme) {
        VideoUrlModel playAddr;
        Video video;
        c1326650kWC.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        c1326650kWC.LIZ(aweme);
        c1326650kWC.LJI(0);
        C1326670kWE c1326670kWE = c1326650kWC.c.LIZ;
        c1326670kWE.getClass();
        ISimPlayer iSimPlayer = C1326850kWW.LIZ;
        iSimPlayer.setOnUIPlayListener(c1326670kWE.LIZ);
        C20073313Zg c20073313Zg = new C20073313Zg();
        c20073313Zg.LJFF("trending_page_video_list");
        c20073313Zg.LJ("trending_page_video_list");
        c20073313Zg.LIZ.LJIIIZ = true;
        c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIIZ(c1326670kWE.LIZLLL);
        IResolution resolution = ResolutionWrapper.SuperHigh.getResolution();
        PlayRequest playRequest = c20073313Zg.LIZ;
        playRequest.LJ = resolution;
        playRequest.setInitialStartTimeMs(0);
        c20073313Zg.LIZ.setLoop(true);
        iSimPlayer.prepare(c20073313Zg.LIZ());
        c1326670kWE.LIZ();
        c1326650kWC.c.LIZ();
        c1326650kWC.LJI(2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindAwemeAndPlay:start:");
        sb.append(f.LIZ);
        StringBuilderCache.release(sb);
        IVideoPreloadManager iVideoPreloadManagerLIZ = C13J7.LIZ();
        Aweme aweme2 = c1326650kWC.e;
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            playAddr = video.getPlayAddr();
        } else {
            playAddr = null;
        }
        iVideoPreloadManagerLIZ.isCache(C20055213Sh.LJIIJJI(playAddr));
    }
}
