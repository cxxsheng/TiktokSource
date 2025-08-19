package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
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

/* renamed from: X.0kWJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326720kWJ implements OnUIPlayListener, InterfaceC20053613Rr, InterfaceC1326710kWI {
    public static final PlayStatusHelper d = new PlayStatusHelper();
    public final ArrayList<InterfaceC1326790kWQ> a;
    public final C1326780kWP b;
    public boolean c;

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
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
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

    public final void LIZJ() {
        C1326780kWP c1326780kWP = this.b;
        if (c1326780kWP != null) {
            c1326780kWP.LIZ.getClass();
            C1326840kWV.LIZ.pause();
        }
        LJ(3);
        C1326780kWP c1326780kWP2 = this.b;
        if (c1326780kWP2 != null) {
            c1326780kWP2.LIZ.getClass();
            C1326840kWV.LIZ.getVideoInfoProvider().stopSamplePlayProgress();
        }
    }

    public final void LIZIZ() {
        LIZJ();
        C13J7.LIZ().LJFF(this);
        C13J7.LIZ().LJJJJ(this);
        C1326780kWP c1326780kWP = this.b;
        if (c1326780kWP != null) {
            C1326740kWL c1326740kWL = c1326780kWP.LIZ;
            c1326740kWL.getClass();
            ISimPlayer iSimPlayer = C1326840kWV.LIZ;
            if (iSimPlayer.getVideoInfoProvider().getOnUIPlayListener() == c1326740kWL.LIZ) {
                iSimPlayer.setOnUIPlayListener(null);
                c1326740kWL.LIZJ.LJ(c1326740kWL.LJII);
                c1326740kWL.LIZJ.LJ(c1326740kWL.LJIIIIZZ);
                c1326740kWL.LIZJ.LJ(c1326740kWL.LJIIIZ);
            }
            C1326740kWL.LJIILIIL.clear();
        }
        this.a.clear();
        C1326780kWP c1326780kWP2 = this.b;
        if (c1326780kWP2 != null) {
            c1326780kWP2.LIZ.LIZIZ.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDecoderBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompletedFirstTime(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayFailed(mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame(playerFirstFrameEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onRenderReady(playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onRetryOnError(mediaError);
        }
    }

    public final void LJ(int i) {
        if (i >= 0 && i <= 4) {
            PlayStatusHelper playStatusHelper = d;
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
        Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPreparePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        LIZJ();
        LJ(0);
        C1326780kWP c1326780kWP = this.b;
        if (c1326780kWP != null) {
            c1326780kWP.LIZ.getClass();
            C1326840kWV.LIZ.seek(0.0f);
        }
        if (this.c) {
            C1326780kWP c1326780kWP2 = this.b;
            if (c1326780kWP2 != null) {
                c1326780kWP2.LIZ.getClass();
                C1326840kWV.LIZ.getVideoInfoProvider().startSamplePlayProgress();
            }
            C1326780kWP c1326780kWP3 = this.b;
            if (c1326780kWP3 != null) {
                C1326740kWL c1326740kWL = c1326780kWP3.LIZ;
                c1326740kWL.getClass();
                ISimPlayer iSimPlayer = C1326840kWV.LIZ;
                iSimPlayer.setOnUIPlayListener(c1326740kWL.LIZ);
                iSimPlayer.resume();
                c1326740kWL.LIZ();
            }
            LJ(4);
            Iterator<InterfaceC1326790kWQ> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().LLJJJJLIIL();
            }
            Iterator<InterfaceC1326790kWQ> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().onPlayCompleted(str);
            }
            Iterator<InterfaceC1326790kWQ> it3 = this.a.iterator();
            while (it3.hasNext()) {
                it3.next().onResumePlay(str);
            }
            return;
        }
        Iterator<InterfaceC1326790kWQ> it4 = this.a.iterator();
        while (it4.hasNext()) {
            it4.next().onPlayCompleted(str);
        }
    }

    public C1326720kWJ(ViewGroup rootView, FeedParam param) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = new ArrayList<>();
        this.b = new C1326780kWP(rootView, this, false);
    }

    public static void LIZ(C1326720kWJ c1326720kWJ, Aweme aweme) {
        c1326720kWJ.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1326780kWP c1326780kWP = c1326720kWJ.b;
        if (c1326780kWP != null) {
            final C1326740kWL c1326740kWL = c1326780kWP.LIZ;
            c1326740kWL.LJ = aweme;
            Video video = aweme.getVideo();
            c1326740kWL.LIZLLL = video;
            if (video != null) {
                View view = c1326740kWL.LIZIZ.getView();
                view.getLayoutParams().height = (int) (view.getMeasuredWidth() * ((c1326740kWL.LIZLLL.getHeight() * 1.0f) / c1326740kWL.LIZLLL.getWidth()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kWK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view2;
                        C1326740kWL c1326740kWL2 = c1326740kWL;
                        if (c1326740kWL2.LJI && (view2 = c1326740kWL2.LIZIZ.getView()) != null) {
                            view2.setTranslationY((view2.getMeasuredHeight() - c1326740kWL2.LJFF.getMeasuredHeight()) / 2);
                        }
                    }
                });
            }
        }
        c1326720kWJ.LJ(0);
        C1326780kWP c1326780kWP2 = c1326720kWJ.b;
        if (c1326780kWP2 != null) {
            C1326740kWL c1326740kWL2 = c1326780kWP2.LIZ;
            if (c1326740kWL2.LJ != null && c1326740kWL2.LIZLLL != null) {
                ISimPlayer iSimPlayer = C1326840kWV.LIZ;
                iSimPlayer.setOnUIPlayListener(c1326740kWL2.LIZ);
                c1326740kWL2.LIZ();
                C20073313Zg c20073313Zg = new C20073313Zg();
                c20073313Zg.LJFF("trending_page_video_list");
                c20073313Zg.LJ("trending_page_video_list");
                c20073313Zg.LIZ.LJIIIZ = true;
                c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIIZ(c1326740kWL2.LIZLLL);
                IResolution resolution = ResolutionWrapper.SuperHigh.getResolution();
                PlayRequest playRequest = c20073313Zg.LIZ;
                playRequest.LJ = resolution;
                playRequest.setInitialStartTimeMs(0);
                c20073313Zg.LIZ.setLoop(true);
                iSimPlayer.prepare(c20073313Zg.LIZ());
            }
        }
        C1326780kWP c1326780kWP3 = c1326720kWJ.b;
        if (c1326780kWP3 != null) {
            c1326780kWP3.LIZ.getClass();
            C1326840kWV.LIZ.getVideoInfoProvider().startSamplePlayProgress();
        }
        c1326720kWJ.LJ(2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindAwemeAndPlay:start:");
        sb.append(d.LIZ);
        StringBuilderCache.release(sb);
    }
}
