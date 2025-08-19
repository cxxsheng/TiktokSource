package X;

import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sticker.music.MusicMarqueeView;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Whx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834660Whx extends FrameLayout implements InterfaceC2264108nE {
    public final FrameLayout a;
    public final FrameLayout b;
    public final SmartImageView c;
    public final SmartImageView d;
    public final MusicMarqueeView e;
    public final TextView f;
    public final int g;
    public final ValueAnimator h;
    public long i;
    public final AUListenerS192S0100000_4 j;

    @Override // X.InterfaceC2264108nE
    public int getStyleType() {
        return 3;
    }

    @Override // X.InterfaceC2264108nE
    public final void pauseAnimation() {
        this.e.LIZ();
        this.h.pause();
    }

    @Override // X.InterfaceC2264108nE
    public final void resumeAnimation() {
        this.e.LIZIZ();
        this.h.resume();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mu.mus102", "com_ss_android_ugc_aweme_sticker_music_MusicInterestStickerViewV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C834660Whx(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1d7a, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.rq0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bwi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.m_n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.rtd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (MusicMarqueeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.rp2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = (int) DuxUnitExtensionKt.dp2px(210.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setDuration(8000L);
        this.h = valueAnimatorOfFloat;
        this.j = new AUListenerS192S0100000_4(this, 166);
    }

    @Override // X.InterfaceC2264108nE
    public void setMusic(C836090WkG model) {
        String str;
        List<String> urlList;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(model, "model");
        UrlModel urlModel = model.LIZJ;
        String str2 = null;
        if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null) {
            str = urlList2.get(0);
        } else {
            str = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
        lightenImageRequestBuilderLoad.into(this.d);
        lightenImageRequestBuilderLoad.display();
        SmartImageView draweeView = this.c;
        UrlModel urlModel2 = model.LIZJ;
        if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null) {
            str2 = urlList.get(0);
        }
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        if (str2 != null && str2.length() != 0) {
            try {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str2));
                imageRequestBuilderNewBuilderWithSource.setPostprocessor(new IterativeBoxBlurPostProcessor(2, 80));
                int i = this.g;
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i, i));
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView.getController());
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                pipelineDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                draweeView.setController(pipelineDraweeControllerBuilder.build());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mu.mus102", "bibluim", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.f.setText(model.LJ);
        final MusicMarqueeView musicMarqueeView = this.e;
        musicMarqueeView.setText(model.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(musicMarqueeView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Whu
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(musicMarqueeView.getViewTreeObserver(), this);
                if (musicMarqueeView.getMeasuredWidth() < musicMarqueeView.getCurTextLength()) {
                    musicMarqueeView.LIZJ();
                } else {
                    musicMarqueeView.LIZLLL();
                }
            }
        });
        this.e.LIZJ();
        if (!this.h.isRunning()) {
            this.h.addUpdateListener(this.j);
            if (this.h.isPaused()) {
                this.h.resume();
            } else {
                this.h.start();
            }
        }
    }
}
