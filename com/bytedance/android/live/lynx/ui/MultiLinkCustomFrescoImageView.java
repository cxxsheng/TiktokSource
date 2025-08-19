package com.bytedance.android.live.lynx.ui;

import X.C0XNL;
import X.C1889550zA6;
import X.C837820Wn3;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.MotionEvent;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.GlobalImageLoadListener;
import com.lynx.tasm.ui.image.fresco.LoopCountModifyingBackend;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MultiLinkCustomFrescoImageView extends FrescoImageView {
    public static final C837820Wn3 Companion = new Object() { // from class: X.0Wn3
    };

    public void com_bytedance_android_live_lynx_ui_MultiLinkCustomFrescoImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_android_live_lynx_ui_MultiLinkCustomFrescoImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView, com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_android_live_lynx_ui_MultiLinkCustomFrescoImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_live_lynx_ui_MultiLinkCustomFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static void com_bytedance_android_live_lynx_ui_MultiLinkCustomFrescoImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(MultiLinkCustomFrescoImageView multiLinkCustomFrescoImageView) {
        multiLinkCustomFrescoImageView.com_bytedance_android_live_lynx_ui_MultiLinkCustomFrescoImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(multiLinkCustomFrescoImageView);
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        if (draweeController != null && new SettingKey<Boolean>() { // from class: X.0808
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            PipelineDraweeController pipelineDraweeController = (PipelineDraweeController) draweeController;
            String string = pipelineDraweeController.getImageRequest().getSourceUri().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1889550zA6.LIZ(getContext(), pipelineDraweeController, string, true);
        }
        super.setController(draweeController);
    }

    public static boolean com_bytedance_android_live_lynx_ui_MultiLinkCustomFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MultiLinkCustomFrescoImageView multiLinkCustomFrescoImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(multiLinkCustomFrescoImageView.com_bytedance_android_live_lynx_ui_MultiLinkCustomFrescoImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, multiLinkCustomFrescoImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.MultiLinkCustomFrescoImageView", "com_bytedance_android_live_lynx_ui_MultiLinkCustomFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkCustomFrescoImageView(Context context, AbstractDraweeControllerBuilder<?, ?, ?, ?> abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj, LynxBaseUI lynxBaseUI) {
        super(context, abstractDraweeControllerBuilder, globalImageLoadListener, obj, lynxBaseUI);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxBaseUI, "lynxBaseUI");
        setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0kaS
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj2, Animatable animatable) {
                if ((animatable instanceof AnimatedDrawable2) && (obj2 instanceof CloseableAnimatedImage) && new SettingKey<Boolean>() { // from class: X.080A
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    final AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
                    if (animationBackend != null) {
                        final int loopCount = animatedDrawable2.getLoopCount();
                        animatedDrawable2.setAnimationBackend(new LoopCountModifyingBackend(animationBackend, loopCount) { // from class: X.0kaV
                            @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationBackend
                            public final boolean hasCacheFrame(int i) {
                                return true;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(animationBackend, loopCount);
                                Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
                            }
                        });
                    }
                    animatedDrawable2.setPrivateFrameSchedulerFactory(new InterfaceC1877650yqu() { // from class: X.0zCS
                        @Override // X.InterfaceC1877650yqu
                        public final InterfaceC1890990zCQ LIZ(AnimationBackend animationBackend2, Object obj3, int i, ImageFormat imageFormat) {
                            return new C1891000zCR(animationBackend2, i);
                        }
                    });
                }
            }
        });
    }
}
