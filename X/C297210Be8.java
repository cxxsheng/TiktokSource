package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Be8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297210Be8 extends FrameLayout {
    public Map<Integer, View> a;
    public String b;

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZIZ(String str) {
        DraweeController controller;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        DraweeView draweeView = (DraweeView) LIZ(R.id._08y_res_0x7f0ab0f6);
        if (draweeView != null) {
            controller = draweeView.getController();
        } else {
            controller = null;
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(str);
        pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Bvg
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                super.onFinalImageSet(id, obj, animatable);
                if (animatable instanceof AnimatedDrawable2) {
                    final C297210Be8 c297210Be8 = this.LIZ;
                    ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0Bvh
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            super.onAnimationFrame(drawable, i);
                            if (i == drawable.getFrameCount() - 1) {
                                ImageView imageView = (ImageView) c297210Be8.LIZ(R.id._08y_res_0x7f0ab0f6);
                                if (imageView != null) {
                                    imageView.setVisibility(8);
                                }
                                DraweeView draweeView2 = (DraweeView) c297210Be8.LIZ(R.id._08y_res_0x7f0ab0f6);
                                if (draweeView2 != null) {
                                    draweeView2.setController(null);
                                }
                            }
                        }
                    });
                }
            }
        });
        pipelineDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        DraweeView draweeView2 = (DraweeView) LIZ(R.id._08y_res_0x7f0ab0f6);
        if (draweeView2 != null) {
            draweeView2.setController(abstractDraweeControllerBuild);
        }
    }

    public final void LIZJ(String str) {
        if (!Intrinsics.areEqual(str, this.b)) {
            if (str != null && str.length() != 0) {
                this.b = str;
            } else {
                this.b = C0Q6W.LJJLIIIJ().LJII;
            }
        }
        if (LIZ(R.id._08y_res_0x7f0ab0f6).getVisibility() == 8) {
            ((ImageView) LIZ(R.id._08y_res_0x7f0ab0f6)).setVisibility(0);
            String effectUrl = this.b;
            Intrinsics.checkNotNullExpressionValue(effectUrl, "effectUrl");
            LIZIZ(effectUrl);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.w.w.LinkAudioView", "com_bytedance_android_live_liveinteract_widget_widget_LinkAudioView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C297210Be8(Context context, IBaseUser user) {
        List<String> urls;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        this.a = new LinkedHashMap();
        this.b = C0Q6W.LJJLIIIJ().LJII;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c3d, this);
        IImageModel avatarThumb = user.getAvatarThumb();
        String str = (avatarThumb == null || (urls = avatarThumb.getUrls()) == null || (str = urls.get(0)) == null) ? "" : str;
        IImageModel iImageModelGenBy = IImageModel.CC.genBy(str);
        TransmitHandler transmitHandler = ImageLoader.LIZ;
        C286290B3w c286290B3w = new C286290B3w(iImageModelGenBy);
        c286290B3w.LIZLLL = new IterativeBoxBlurPostProcessor(4, 20);
        c286290B3w.LIZ((HSImageView) LIZ(R.id._09a_res_0x7f0ab106));
        ImageLoader.LIZIZ((HSImageView) LIZ(R.id._0_l_res_0x7f0ab161), R.drawable.__res_0x7f086167);
        new C286290B3w(IImageModel.CC.genBy(str)).LIZ((HSImageView) LIZ(R.id._087_res_0x7f0ab0ff));
    }
}
