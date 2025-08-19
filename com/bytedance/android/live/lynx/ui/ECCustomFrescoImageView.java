package com.bytedance.android.live.lynx.ui;

import X.C0XNL;
import X.C837810Wn2;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.MotionEvent;
import com.bytedance.android.live.lynx.ui.ECCustomFrescoImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.GlobalImageLoadListener;
import com.lynx.tasm.ui.image.fresco.LoopCountModifyingBackend;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ECCustomFrescoImageView extends FrescoImageView {
    public static final C837810Wn2 Companion = new Object() { // from class: X.0Wn2
    };

    public void com_bytedance_android_live_lynx_ui_ECCustomFrescoImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_android_live_lynx_ui_ECCustomFrescoImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView, com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_android_live_lynx_ui_ECCustomFrescoImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_live_lynx_ui_ECCustomFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static void com_bytedance_android_live_lynx_ui_ECCustomFrescoImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(ECCustomFrescoImageView eCCustomFrescoImageView) {
        eCCustomFrescoImageView.com_bytedance_android_live_lynx_ui_ECCustomFrescoImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(eCCustomFrescoImageView);
    }

    public static boolean com_bytedance_android_live_lynx_ui_ECCustomFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ECCustomFrescoImageView eCCustomFrescoImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(eCCustomFrescoImageView.com_bytedance_android_live_lynx_ui_ECCustomFrescoImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, eCCustomFrescoImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.ECCustomFrescoImageView", "com_bytedance_android_live_lynx_ui_ECCustomFrescoImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCustomFrescoImageView(Context context, AbstractDraweeControllerBuilder<?, ?, ?, ?> abstractDraweeControllerBuilder, GlobalImageLoadListener globalImageLoadListener, Object obj) {
        super(context, abstractDraweeControllerBuilder, globalImageLoadListener, obj);
        Intrinsics.checkNotNullParameter(context, "context");
        setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zCc
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj2, Animatable animatable) {
                AnimatedImage image;
                ImageInfo imageInfo = (ImageInfo) obj2;
                if ((animatable instanceof AnimatedDrawable2) && (imageInfo instanceof CloseableAnimatedImage) && (image = ((CloseableAnimatedImage) imageInfo).getImage()) != null) {
                    ECCustomFrescoImageView eCCustomFrescoImageView = this.LIZ;
                    int loopCount = image.getLoopCount();
                    if (eCCustomFrescoImageView.getLoopCount() > 0) {
                        loopCount = eCCustomFrescoImageView.getLoopCount();
                    }
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    animatedDrawable2.setAnimationBackend(new LoopCountModifyingBackend(animatedDrawable2.getAnimationBackend(), loopCount));
                    ByteDanceFrescoUtils.fixSlowBug(animatedDrawable2);
                }
            }
        });
    }
}
