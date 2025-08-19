package X;

import android.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.android.shopping.commentfeed.widget.VideoPlaySeekBar;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15Vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20572415Vf extends C20573915Vu implements SeekBar.OnSeekBarChangeListener {
    public static final int o = C357840Dtj.LIZIZ(78);
    public final C15VY b;
    public final String c;
    public final View d;
    public final ECVideoPlayerView e;
    public final SimpleDraweeView f;
    public final ImageView g;
    public final VideoPlaySeekBar h;
    public final TextView i;
    public final ECStatusView j;
    public PromotionVideoInfo k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f4188m;
    public boolean n;

    @Override // X.C20573915Vu
    public final void detachFromWindow() {
        ECALogService.INSTANCE.logINFO(this.c, "detachFromWindow");
        stop();
    }

    @Override // X.C20573915Vu
    public final void h2() {
        stop();
        this.e.release();
    }

    public final void play() {
        if (!this.e.isPlaying()) {
            this.e.play();
            ImageView videoPlayBtn = this.g;
            Intrinsics.checkNotNullExpressionValue(videoPlayBtn, "videoPlayBtn");
            videoPlayBtn.setVisibility(8);
        }
    }

    public final void stop() {
        this.e.stop();
        ImageView videoPlayBtn = this.g;
        Intrinsics.checkNotNullExpressionValue(videoPlayBtn, "videoPlayBtn");
        videoPlayBtn.setVisibility(0);
    }

    @Override // X.C20573915Vu
    public final void attachToWindow() {
        ECALogService.INSTANCE.logINFO(this.c, "attachToWindow");
        if (!this.e.isPlaying() && NetworkUtils.isWifi(this.a.getContext())) {
            play();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        C15VY c15vy = this.b;
        if (c15vy != null) {
            c15vy.LIZ();
        }
        if (this.l) {
            TextView tvVideoPlayDuration = this.i;
            Intrinsics.checkNotNullExpressionValue(tvVideoPlayDuration, "tvVideoPlayDuration");
            tvVideoPlayDuration.setVisibility(8);
            Drawable progressDrawable = this.h.getProgressDrawable();
            Intrinsics.checkNotNull(progressDrawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.progress);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.background);
            this.h.setThumbOffset(2);
            if (drawableFindDrawableByLayerId != null) {
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                drawableFindDrawableByLayerId.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context), com.ss.android.ugc.aweme.R.color.__res_0x7f06088f), PorterDuff.Mode.SRC);
            }
            if (drawableFindDrawableByLayerId2 != null) {
                Context context2 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                drawableFindDrawableByLayerId2.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context2), com.ss.android.ugc.aweme.R.color.__res_0x7f06193e), PorterDuff.Mode.SRC);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        ECVideoPlayerView eCVideoPlayerView;
        C15VY c15vy = this.b;
        if (c15vy != null) {
            c15vy.LIZIZ();
        }
        ECVideoPlayerView eCVideoPlayerView2 = this.e;
        if (eCVideoPlayerView2 != null && eCVideoPlayerView2.isPaused()) {
            play();
        }
        if (this.l) {
            TextView tvVideoPlayDuration = this.i;
            Intrinsics.checkNotNullExpressionValue(tvVideoPlayDuration, "tvVideoPlayDuration");
            tvVideoPlayDuration.setVisibility(8);
            Drawable progressDrawable = this.h.getProgressDrawable();
            Intrinsics.checkNotNull(progressDrawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.progress);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.background);
            this.h.setThumbOffset(0);
            if (drawableFindDrawableByLayerId != null) {
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                drawableFindDrawableByLayerId.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context), com.ss.android.ugc.aweme.R.color.__res_0x7f06083a), PorterDuff.Mode.SRC);
            }
            if (drawableFindDrawableByLayerId2 != null) {
                Context context2 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                drawableFindDrawableByLayerId2.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context2), com.ss.android.ugc.aweme.R.color.__res_0x7f061926), PorterDuff.Mode.SRC);
            }
        }
        if (seekBar == null) {
            return;
        }
        try {
            float progress = (seekBar.getProgress() * 100) / seekBar.getMax();
            if (this.k != null && (eCVideoPlayerView = this.e) != null) {
                eCVideoPlayerView.seekTo(progress);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.com49.vie.com100", "ostotra8to", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void i2(ECUrlModel eCUrlModel, String str) {
        ECStatusView eCStatusView = this.j;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eCStatusView.setEmptyViewAndErrorView(context, null, null);
        if (eCUrlModel != null) {
            SimpleDraweeView svVideoCover = this.f;
            Intrinsics.checkNotNullExpressionValue(svVideoCover, "svVideoCover");
            ImageHelper.LIZIZ(svVideoCover, eCUrlModel, null, null, null, null, null);
        } else {
            if (str == null) {
                return;
            }
            SimpleDraweeView svVideoCover2 = this.f;
            Intrinsics.checkNotNullExpressionValue(svVideoCover2, "svVideoCover");
            ImageHelper.LJ(svVideoCover2, str, null, null, null, 120);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20572415Vf(View view, C15VY c15vy) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = c15vy;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentVideoVHNew[");
        sb.append(hashCode());
        sb.append(']');
        this.c = StringBuilderCache.release(sb);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gt0);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ECVideoPlayerView eCVideoPlayerView = (ECVideoPlayerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gtz);
        this.e = eCVideoPlayerView;
        this.f = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gtg);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gty);
        this.g = imageView;
        VideoPlaySeekBar videoPlaySeekBar = (VideoPlaySeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gt1);
        this.h = videoPlaySeekBar;
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gts);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gtv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (ECStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f4188m = -1;
        this.n = true;
        AbstractViewOnClickListenerC324150CgU abstractViewOnClickListenerC324150CgU = new AbstractViewOnClickListenerC324150CgU() { // from class: X.15Vl
            {
                super(null, null, 3);
            }

            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (this.g.e.isPlaying()) {
                    C20572415Vf c20572415Vf = this.g;
                    c20572415Vf.e.pause();
                    ImageView videoPlayBtn = c20572415Vf.g;
                    Intrinsics.checkNotNullExpressionValue(videoPlayBtn, "videoPlayBtn");
                    videoPlayBtn.setVisibility(0);
                    return;
                }
                this.g.play();
            }
        };
        videoPlaySeekBar.setOnSeekBarChangeListener(this);
        eCVideoPlayerView.registerPlayerListener(new IECPlayListener() { // from class: X.15VV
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
            public final void onPlayPause(String str) {
                IECPlayListener.DefaultImpls.onPlayPause(this, str);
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
            public final void onPlaying(String str) {
                IECPlayListener.DefaultImpls.onPlaying(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPreparePlay(String str) {
                IECPlayListener.DefaultImpls.onPreparePlay(this, str);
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
                ECALogService.INSTANCE.logINFO(this.a.c, "onPlayCompleted");
                this.a.h.setProgress(100);
                C20572415Vf c20572415Vf = this.a;
                C15VY c15vy2 = c20572415Vf.b;
                if (c15vy2 != null) {
                    c15vy2.onPlayCompleted(c20572415Vf.f4188m);
                }
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onRenderFirstFrame(String str) {
                ECALogService.INSTANCE.logINFO(this.a.c, "onRenderFirstFrame");
                SimpleDraweeView simpleDraweeView = this.a.f;
                Intrinsics.checkNotNullExpressionValue(simpleDraweeView, "access$getSvVideoCover$p(...)");
                simpleDraweeView.setVisibility(8);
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
            public final void onBuffering(String str, boolean z) {
                C20572415Vf c20572415Vf = this.a;
                if (z) {
                    c20572415Vf.j.showLoading();
                    c20572415Vf.j.setVisibility(0);
                } else {
                    c20572415Vf.j.reset();
                    c20572415Vf.j.setVisibility(8);
                }
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onDecoderBuffering(String str, boolean z) {
                C20572415Vf c20572415Vf = this.a;
                if (z) {
                    c20572415Vf.j.showLoading();
                    c20572415Vf.j.setVisibility(0);
                } else {
                    c20572415Vf.j.reset();
                    c20572415Vf.j.setVisibility(8);
                }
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
                if (j > 0) {
                    SimpleDraweeView simpleDraweeView = this.a.f;
                    Intrinsics.checkNotNullExpressionValue(simpleDraweeView, "access$getSvVideoCover$p(...)");
                    simpleDraweeView.setVisibility(8);
                    C20572415Vf c20572415Vf = this.a;
                    c20572415Vf.getClass();
                    float f = 100;
                    float f2 = ((j * 1.0f) / j2) * f;
                    try {
                        c20572415Vf.h.setProgress((int) j);
                        c20572415Vf.h.setMax((int) j2);
                        C15VY c15vy2 = c20572415Vf.b;
                        if (c15vy2 != null) {
                            c15vy2.LIZJ(f2 / f, c20572415Vf.f4188m);
                        }
                        ECALogService eCALogService = ECALogService.INSTANCE;
                        String str2 = c20572415Vf.c;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updatePlayProgress from player, current: ");
                        sb2.append(j);
                        sb2.append(", duration: ");
                        sb2.append(j2);
                        sb2.append(", progress: ");
                        sb2.append(f2);
                        eCALogService.logDebug(str2, StringBuilderCache.release(sb2));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.com49.vie.com100", "uplpro2", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, abstractViewOnClickListenerC324150CgU);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, abstractViewOnClickListenerC324150CgU);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (this.k != null) {
            long duration = (long) (((i * 1.0f) / 100) * r1.getDuration());
            if (z) {
                if (!this.l) {
                    TextView tvVideoPlayDuration = this.i;
                    Intrinsics.checkNotNullExpressionValue(tvVideoPlayDuration, "tvVideoPlayDuration");
                    tvVideoPlayDuration.setVisibility(8);
                    return;
                }
                TextView tvVideoPlayDuration2 = this.i;
                Intrinsics.checkNotNullExpressionValue(tvVideoPlayDuration2, "tvVideoPlayDuration");
                tvVideoPlayDuration2.setVisibility(0);
                PromotionVideoInfo promotionVideoInfo = this.k;
                if (promotionVideoInfo == null) {
                    return;
                }
                Long lValueOf = Long.valueOf(promotionVideoInfo.getDuration());
                if (lValueOf.longValue() <= 0) {
                    return;
                }
                long jLongValue = lValueOf.longValue();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                StringBuilder sb = StringBuilderCache.get();
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                sb.append(C05QC.LIZ(duration, context));
                sb.append(" / ");
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                Context context2 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context2), com.ss.android.ugc.aweme.R.color.__res_0x7f06199a)), 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                Context context3 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                SpannableString spannableString2 = new SpannableString(C05QC.LIZ(jLongValue, context3));
                Context context4 = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context4), com.ss.android.ugc.aweme.R.color.__res_0x7f061962)), 0, spannableString2.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString2);
                this.i.setText(spannableStringBuilder);
            }
        }
    }
}
