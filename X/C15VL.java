package X;

import Y.ACListenerS43S0100000_6;
import Y.ATListenerS647S0100000_42;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15VL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15VL extends TransitionViewHolder implements C0DS2, IECPlayListener {
    public final String a;
    public final ECVideoPlayerView b;
    public ECVideoPlayerView c;
    public IECVideoPlayer d;
    public final TextView e;
    public final TextView f;
    public final SeekBar g;
    public final ImageView h;
    public final ImageView i;
    public final View j;
    public final ECStatusView k;
    public boolean l;

    @Override // X.C0DS2
    public final void onViewAttachedToWindow() {
        IECVideoPlayer iECVideoPlayer = this.d;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.play();
        }
    }

    @Override // X.C0DS2
    public final void onViewDetachedFromWindow() {
        IECVideoPlayer iECVideoPlayer = this.d;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.pause();
        }
    }

    @Override // X.C0DS2
    public final void LJJJ() {
        ECVideoPlayerView eCVideoPlayerView;
        ECLogService.INSTANCE.tag(this.a).d("detachOldPlayer");
        IECVideoPlayer iECVideoPlayer = this.d;
        if (iECVideoPlayer != null && (eCVideoPlayerView = this.c) != null) {
            eCVideoPlayerView.bindExternalPlayer(iECVideoPlayer);
        }
        IECVideoPlayer iECVideoPlayer2 = this.d;
        if (iECVideoPlayer2 != null) {
            iECVideoPlayer2.removePlayerListener(this);
        }
        this.d = null;
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onBuffering(boolean z) {
        IECPlayListener.DefaultImpls.onBuffering(this, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onDecoderBuffering(boolean z) {
        IECPlayListener.DefaultImpls.onDecoderBuffering(this, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPausePlay(String str) {
        IECPlayListener.DefaultImpls.onPausePlay(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        IECPlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onPlayFailed(Integer num) {
        IECPlayListener.DefaultImpls.onPlayFailed(this, num);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayPrepare(String str) {
        IECPlayListener.DefaultImpls.onPlayPrepare(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onPlayProgressChange(float f) {
        IECPlayListener.DefaultImpls.onPlayProgressChange(this, f);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayRelease(String str) {
        IECPlayListener.DefaultImpls.onPlayRelease(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayStop(String str) {
        IECPlayListener.DefaultImpls.onPlayStop(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrame(String str) {
        IECPlayListener.DefaultImpls.onRenderFirstFrame(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrameFromResume(String str) {
        IECPlayListener.DefaultImpls.onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onRenderReady(String str) {
        IECPlayListener.DefaultImpls.onRenderReady(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onResumePlay(String str) {
        IECPlayListener.DefaultImpls.onResumePlay(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onRetryOnError(Integer num) {
        IECPlayListener.DefaultImpls.onRetryOnError(this, num);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayCompleted(String str) {
        this.i.setVisibility(0);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayPause(String str) {
        this.i.setVisibility(0);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPreparePlay(String str) {
        this.k.showLoading();
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlaying(String str) {
        long duration;
        TextView textView = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" / ");
        IECVideoPlayer iECVideoPlayer = this.d;
        if (iECVideoPlayer != null) {
            duration = iECVideoPlayer.getDuration() / 1000;
        } else {
            duration = 0;
        }
        sb.append(C347140DcT.LIZJ(duration));
        textView.setText(StringBuilderCache.release(sb));
        this.i.setVisibility(8);
        this.k.reset();
    }

    @Override // X.C0DS2
    public final void d2(C15U7 galleryECVideoViewModel) {
        IECVideoPlayer iECVideoPlayerObtainPlayer;
        boolean z;
        Intrinsics.checkNotNullParameter(galleryECVideoViewModel, "galleryECVideoViewModel");
        LJJJ();
        this.c = galleryECVideoViewModel.LJ;
        ECLogService.INSTANCE.tag(this.a).d("attachPlayer");
        ECVideoPlayerView eCVideoPlayerView = this.c;
        if (eCVideoPlayerView != null) {
            iECVideoPlayerObtainPlayer = eCVideoPlayerView.obtainPlayer();
        } else {
            iECVideoPlayerObtainPlayer = null;
        }
        this.d = iECVideoPlayerObtainPlayer;
        if (iECVideoPlayerObtainPlayer != null) {
            this.b.bindExternalPlayer(iECVideoPlayerObtainPlayer);
        }
        IECVideoPlayer iECVideoPlayer = this.d;
        if (iECVideoPlayer != null) {
            iECVideoPlayer.registerPlayerListener(this);
        }
        ImageView imageView = this.h;
        IECVideoPlayer iECVideoPlayer2 = this.d;
        if (iECVideoPlayer2 != null && !iECVideoPlayer2.isMute()) {
            z = true;
        } else {
            z = false;
        }
        imageView.setSelected(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15VL(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECVideoViewContainerVHNew");
        sb.append(hashCode());
        this.a = StringBuilderCache.release(sb);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.had);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ECVideoPlayerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2om_res_0x7f0aba5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ol_res_0x7f0aba59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s9g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.g = seekBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mk__res_0x7f0a54ef);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g1z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rmz);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        ECStatusView eCStatusView = (ECStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mf2);
        this.k = eCStatusView;
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: X.15VJ
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar2) {
                IECVideoPlayer iECVideoPlayer;
                C15VL c15vl = this.a;
                c15vl.l = true;
                IECVideoPlayer iECVideoPlayer2 = c15vl.d;
                if (iECVideoPlayer2 != null && iECVideoPlayer2.isIdle() && (iECVideoPlayer = this.a.d) != null) {
                    iECVideoPlayer.play();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar2) {
                if (seekBar2 == null) {
                    return;
                }
                try {
                    IECVideoPlayer iECVideoPlayer = this.a.d;
                    if (iECVideoPlayer != null) {
                        iECVideoPlayer.seekTo((seekBar2.getProgress() * 100) / seekBar2.getMax());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.gallery2.ECVideoViewContainerVHNew$onSeekBarChangedListener$1", "ostotra8to", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                this.a.e.setText(C347140DcT.LIZIZ(seekBar2.getProgress() / 1000));
                this.a.l = false;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                if (z) {
                    this.a.g.setProgress(i);
                    this.a.e.setText(C347140DcT.LIZIZ(i / 1000));
                }
            }
        };
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eCStatusView.setEmptyViewAndErrorView(context, null, null);
        getTransitionLayout().addTransitionListener(new TransitionListener() { // from class: X.15VK
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i, float f) {
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i) {
                this.a.g.setVisibility(4);
                this.a.h.setVisibility(4);
                this.a.f.setVisibility(4);
                this.a.e.setVisibility(4);
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i) {
                this.a.g.setVisibility(0);
                this.a.h.setVisibility(0);
                this.a.f.setVisibility(0);
                this.a.e.setVisibility(0);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 313));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(seekBar, new ATListenerS647S0100000_42(this, 2));
        seekBar.setOnSeekBarChangeListener(onSeekBarChangeListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS43S0100000_6(this, 314));
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onBufferedTimeMs(String str, long j) {
        IECPlayListener.DefaultImpls.onBufferedTimeMs(this, str, j);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        IECPlayListener.DefaultImpls.onCompleteLoaded(this, str, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayCompleted(String str, int i) {
        IECPlayListener.DefaultImpls.onPlayCompleted(this, str, i);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onSeekEnd(String str, boolean z) {
        IECPlayListener.DefaultImpls.onSeekEnd(this, str, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onBuffering(String str, boolean z) {
        this.k.showLoading();
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        IECPlayListener.DefaultImpls.onDecoderBuffering(this, str, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayFailed(String str, Integer num) {
        IECPlayListener.DefaultImpls.onPlayFailed(this, str, num);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
        IECPlayListener.DefaultImpls.onPlayStop(this, str, jSONObject);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onRetryOnError(String str, Integer num) {
        IECPlayListener.DefaultImpls.onRetryOnError(this, str, num);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
        IECPlayListener.DefaultImpls.onBufferedPercent(this, str, j, i);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        IECPlayListener.DefaultImpls.onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onSeekStart(String str, int i, float f) {
        IECPlayListener.DefaultImpls.onSeekStart(this, str, i, f);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onVideoBitrateChanged(String str, String str2, int i) {
        IECPlayListener.DefaultImpls.onVideoBitrateChanged(this, str, str2, i);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
        IECPlayListener.DefaultImpls.onVideoSizeChanged(this, str, i, i2);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        if (!this.l) {
            this.g.setProgress((int) j);
            this.g.setMax((int) j2);
            this.e.setText(C347140DcT.LIZJ(j / 1000));
        }
    }
}
