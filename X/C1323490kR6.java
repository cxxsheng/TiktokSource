package X;

import Y.ACListenerS40S0100000_2;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.story.api.model.AwemeWithComment;
import com.ss.android.ugc.aweme.story.player.view.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.story.profile.view.VideoWrapperFragment;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kR6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323490kR6 extends RecyclerView.ViewHolder implements OnUIPlayListener, InterfaceC1323550kRC, ByteXGenericLifecycleObserver {
    public final View a;
    public final Fragment b;
    public AwemeWithComment c;
    public final C1323420kQz d;
    public final C1323520kR9 e;
    public final AnimatedImageView f;
    public final KeepSurfaceTextureView g;
    public final ImageView h;
    public boolean i;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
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
    public final void onBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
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
    public final void onPlayProgressChange(float f) {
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
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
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
    public final void onResumePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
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

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        C1323420kQz c1323420kQz = this.d;
        synchronized (c1323420kQz) {
            ((ArrayList) c1323420kQz.c).remove(this);
            c1323420kQz.d--;
        }
        Surface surface = this.g.getSurface();
        if (surface != null) {
            surface.release();
        }
        C1323420kQz c1323420kQz2 = this.d;
        if (c1323420kQz2.b == this.g.getSurface()) {
            c1323420kQz2.b = null;
        }
    }

    public final void h2() {
        C1323420kQz c1323420kQz = this.d;
        if (c1323420kQz.LIZ()) {
            c1323420kQz.a.pause();
        }
        C1323420kQz c1323420kQz2 = this.d;
        if (c1323420kQz2.LIZ()) {
            c1323420kQz2.a.stopSamplePlayProgress();
        }
        C1323420kQz c1323420kQz3 = this.d;
        if (c1323420kQz3.b == this.g.getSurface()) {
            c1323420kQz3.b = null;
        }
        getClass();
    }

    public final void j2() {
        if (this.b.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            AwemeWithComment awemeWithComment = this.c;
            AwemeWithComment awemeWithComment2 = null;
            if (awemeWithComment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStory");
                awemeWithComment = null;
            }
            if (awemeWithComment.getLifeStory() != null) {
                AwemeWithComment awemeWithComment3 = this.c;
                if (awemeWithComment3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStory");
                    awemeWithComment3 = null;
                }
                if (awemeWithComment3.getLifeStory().getVideo() != null) {
                    AwemeWithComment awemeWithComment4 = this.c;
                    if (awemeWithComment4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStory");
                        awemeWithComment4 = null;
                    }
                    Video video = awemeWithComment4.getLifeStory().getVideo();
                    AwemeWithComment awemeWithComment5 = this.c;
                    if (awemeWithComment5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStory");
                    } else {
                        awemeWithComment2 = awemeWithComment5;
                    }
                    video.setRationAndSourceId(awemeWithComment2.getStoryId());
                    this.d.b = this.g.getSurface();
                    C1323420kQz c1323420kQz = this.d;
                    if (c1323420kQz.LIZ()) {
                        c1323420kQz.a.startSamplePlayProgress();
                    }
                    C1323420kQz c1323420kQz2 = this.d;
                    if (c1323420kQz2.LIZ()) {
                        c1323420kQz2.a.resume(c1323420kQz2.b, video);
                    }
                }
            }
            getClass();
        }
    }

    public final void i2() {
        if (this.b.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            this.i = false;
            this.h.setVisibility(8);
            AwemeWithComment awemeWithComment = this.c;
            AwemeWithComment awemeWithComment2 = null;
            if (awemeWithComment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStory");
                awemeWithComment = null;
            }
            if (awemeWithComment.getLifeStory() != null) {
                AwemeWithComment awemeWithComment3 = this.c;
                if (awemeWithComment3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStory");
                    awemeWithComment3 = null;
                }
                if (awemeWithComment3.getLifeStory().getVideo() != null) {
                    AwemeWithComment awemeWithComment4 = this.c;
                    if (awemeWithComment4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStory");
                        awemeWithComment4 = null;
                    }
                    Video video = awemeWithComment4.getLifeStory().getVideo();
                    if (this.g.c) {
                        AwemeWithComment awemeWithComment5 = this.c;
                        if (awemeWithComment5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mStory");
                        } else {
                            awemeWithComment2 = awemeWithComment5;
                        }
                        video.setRationAndSourceId(awemeWithComment2.getStoryId());
                        this.d.b = this.g.getSurface();
                        C1323420kQz c1323420kQz = this.d;
                        if (c1323420kQz.LIZ()) {
                            c1323420kQz.a.startSamplePlayProgress();
                        }
                        C1323420kQz c1323420kQz2 = this.d;
                        if (c1323420kQz2.LIZ()) {
                            c1323420kQz2.a.start(c1323420kQz2.b, video);
                        }
                    }
                }
            }
            getClass();
        }
    }

    @Override // X.InterfaceC1323550kRC
    public final void LLLZLZ(AwemeWithComment awemeWithComment) {
        Intrinsics.checkNotNullParameter(awemeWithComment, "awemeWithComment");
        String storyId = awemeWithComment.getStoryId();
        AwemeWithComment awemeWithComment2 = this.c;
        if (awemeWithComment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStory");
            awemeWithComment2 = null;
        }
        if (Intrinsics.areEqual(storyId, awemeWithComment2.getStoryId())) {
            h2();
        }
    }

    @Override // X.InterfaceC1323550kRC
    public final void W1(AwemeWithComment awemeWithComment) {
        Intrinsics.checkNotNullParameter(awemeWithComment, "awemeWithComment");
        String storyId = awemeWithComment.getStoryId();
        AwemeWithComment awemeWithComment2 = this.c;
        if (awemeWithComment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStory");
            awemeWithComment2 = null;
        }
        if (Intrinsics.areEqual(storyId, awemeWithComment2.getStoryId())) {
            this.i = false;
            this.h.setVisibility(8);
            j2();
        }
    }

    @Override // X.InterfaceC1323550kRC
    public final void b1(AwemeWithComment awemeWithComment) {
        Intrinsics.checkNotNullParameter(awemeWithComment, "awemeWithComment");
        String storyId = awemeWithComment.getStoryId();
        AwemeWithComment awemeWithComment2 = this.c;
        if (awemeWithComment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStory");
            awemeWithComment2 = null;
        }
        if (Intrinsics.areEqual(storyId, awemeWithComment2.getStoryId())) {
            i2();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        String str;
        AwemeWithComment awemeWithComment = null;
        if (playerEvent != null) {
            str = playerEvent.LIZ;
        } else {
            str = null;
        }
        AwemeWithComment awemeWithComment2 = this.c;
        if (awemeWithComment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStory");
        } else {
            awemeWithComment = awemeWithComment2;
        }
        if (Intrinsics.areEqual(str, awemeWithComment.getStoryId())) {
            this.i = false;
            this.h.setVisibility(8);
            this.f.setVisibility(4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0kR9] */
    public C1323490kR6(VideoWrapperFragment fragment, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = view;
        this.b = fragment;
        C1323420kQz c1323420kQz = C1323430kR0.LIZ;
        Intrinsics.checkNotNullExpressionValue(c1323420kQz, "getInstance(...)");
        this.d = c1323420kQz;
        this.e = new Object() { // from class: X.0kR9
        };
        this.f = (AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4a0_res_0x7f0ac4d0);
        this.g = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0fb_res_0x7f0aac3b);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.thj);
        fragment.getLifecycle().addObserver(this);
        synchronized (c1323420kQz) {
            if (!((ArrayList) c1323420kQz.c).contains(this)) {
                ((ArrayList) c1323420kQz.c).add(this);
                c1323420kQz.d++;
            }
        }
        Set<InterfaceC1323550kRC> set = C1323540kRB.LIZ;
        C1323540kRB.LIZ.add(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4506));
    }
}
