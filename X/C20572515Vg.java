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
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.shopping.commentfeed.widget.VideoPlaySeekBar;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.VideoPatchLayout;
import com.ss.android.videoshop.settings.PlaySettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20572515Vg extends C20573915Vu implements SeekBar.OnSeekBarChangeListener {
    public static final int o = C357840Dtj.LIZIZ(78);
    public final C15VY b;
    public final View c;
    public final VideoPatchLayout d;
    public final SimpleDraweeView e;
    public final ImageView f;
    public final VideoPlaySeekBar g;
    public final TextView h;
    public final ECStatusView i;
    public PromotionVideoInfo j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4189m;
    public final PlaySettings n;

    @Override // X.C20573915Vu
    public final void detachFromWindow() {
        this.d.release();
    }

    @Override // X.C20573915Vu
    public final void attachToWindow() {
        if (!this.d.isPlaying() && NetworkUtils.isWifi(this.a.getContext())) {
            this.d.play();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        C15VY c15vy = this.b;
        if (c15vy != null) {
            c15vy.LIZ();
        }
        if (this.k) {
            TextView tvVideoPlayDuration = this.h;
            Intrinsics.checkNotNullExpressionValue(tvVideoPlayDuration, "tvVideoPlayDuration");
            tvVideoPlayDuration.setVisibility(8);
            Drawable progressDrawable = this.g.getProgressDrawable();
            Intrinsics.checkNotNull(progressDrawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.progress);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.background);
            this.g.setThumbOffset(2);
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
        VideoPatchLayout videoPatchLayout;
        C15VY c15vy = this.b;
        if (c15vy != null) {
            c15vy.LIZIZ();
        }
        this.d.play();
        int progress = 0;
        if (this.k) {
            TextView tvVideoPlayDuration = this.h;
            Intrinsics.checkNotNullExpressionValue(tvVideoPlayDuration, "tvVideoPlayDuration");
            tvVideoPlayDuration.setVisibility(8);
            Drawable progressDrawable = this.g.getProgressDrawable();
            Intrinsics.checkNotNull(progressDrawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.progress);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.background);
            this.g.setThumbOffset(0);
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
        if (seekBar != null) {
            progress = seekBar.getProgress();
        }
        float f = (progress * 1.0f) / 100;
        if (this.j != null && (videoPatchLayout = this.d) != null) {
            videoPatchLayout.seekTo((long) (f * r0.getDuration()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20572515Vg(View view, C15VY c15vy) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = c15vy;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gt0);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        VideoPatchLayout videoPatchLayout = (VideoPatchLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gtx);
        this.d = videoPatchLayout;
        this.e = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gtg);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gty);
        this.f = imageView;
        VideoPlaySeekBar videoPlaySeekBar = (VideoPlaySeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gt1);
        this.g = videoPlaySeekBar;
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gts);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.gtv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (ECStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.l = -1;
        this.f4189m = true;
        PlaySettings.Builder builder = new PlaySettings.Builder();
        builder.textureLayout(2);
        builder.loop(true);
        this.n = builder.build();
        AbstractViewOnClickListenerC324150CgU abstractViewOnClickListenerC324150CgU = new AbstractViewOnClickListenerC324150CgU() { // from class: X.15Vm
            {
                super(null, null, 3);
            }

            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (this.g.d.isPlaying()) {
                    ImageView imageView2 = this.g.f;
                    Intrinsics.checkNotNullExpressionValue(imageView2, "access$getVideoPlayBtn$p(...)");
                    imageView2.setVisibility(0);
                    this.g.d.pause();
                    return;
                }
                this.g.d.play();
            }
        };
        videoPlaySeekBar.setOnSeekBarChangeListener(this);
        videoPatchLayout.registerVideoPlayListener(new IVideoPlayListener.Stub() { // from class: X.15Vh
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.i.setVisibility(0);
                this.a.i.showLoading();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.i.reset();
                this.a.i.setVisibility(8);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.g.setProgress(100);
                C20572515Vg c20572515Vg = this.a;
                C15VY c15vy2 = c20572515Vg.b;
                if (c15vy2 != null) {
                    c15vy2.onPlayCompleted(c20572515Vg.l);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                if (i > 0) {
                    ImageView imageView2 = this.a.f;
                    Intrinsics.checkNotNullExpressionValue(imageView2, "access$getVideoPlayBtn$p(...)");
                    imageView2.setVisibility(8);
                    SimpleDraweeView simpleDraweeView = this.a.e;
                    Intrinsics.checkNotNullExpressionValue(simpleDraweeView, "access$getSvVideoCover$p(...)");
                    simpleDraweeView.setVisibility(8);
                    C20572515Vg c20572515Vg = this.a;
                    float f = 100;
                    float f2 = ((i * 1.0f) / i2) * f;
                    c20572515Vg.g.setProgress((int) f2);
                    C15VY c15vy2 = c20572515Vg.b;
                    if (c15vy2 != null) {
                        c15vy2.LIZJ(f2 / f, c20572515Vg.l);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, abstractViewOnClickListenerC324150CgU);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, abstractViewOnClickListenerC324150CgU);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (this.j != null) {
            long duration = (long) (((i * 1.0f) / 100) * r1.getDuration());
            if (z) {
                if (!this.k) {
                    TextView tvVideoPlayDuration = this.h;
                    Intrinsics.checkNotNullExpressionValue(tvVideoPlayDuration, "tvVideoPlayDuration");
                    tvVideoPlayDuration.setVisibility(8);
                    return;
                }
                TextView tvVideoPlayDuration2 = this.h;
                Intrinsics.checkNotNullExpressionValue(tvVideoPlayDuration2, "tvVideoPlayDuration");
                tvVideoPlayDuration2.setVisibility(0);
                PromotionVideoInfo promotionVideoInfo = this.j;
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
                this.h.setText(spannableStringBuilder);
            }
        }
    }
}
