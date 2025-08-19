package X;

import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0zDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891900zDt extends AbstractC1895190zJC {
    public final GiftTrayInfo LIZJ;
    public final InterfaceC1891990zE2 LIZLLL;
    public final C1891950zDy LJ;
    public HSImageView LJFF;
    public boolean LJI;
    public final int LJII;

    @Override // X.InterfaceC1895210zJE
    public final void stop() {
        Animatable animatable;
        Animatable animatable2;
        HSImageView hSImageView = this.LJFF;
        if (hSImageView != null) {
            DraweeController controller = hSImageView.getController();
            if (controller != null && (animatable2 = controller.getAnimatable()) != null) {
                animatable2.stop();
            }
            DraweeController controller2 = hSImageView.getController();
            if (controller2 != null) {
                animatable = controller2.getAnimatable();
            } else {
                animatable = null;
            }
            LIZIZ(hSImageView, animatable);
        }
    }

    @Override // X.InterfaceC1895210zJE
    public final void start() {
        IImageModel trayDynamicImg;
        Animatable animatable;
        Animatable animatable2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SenderSeatTasklet.");
        GiftTrayInfo giftTrayInfo = this.LIZJ;
        IImageModel trayDynamicImg2 = null;
        if (giftTrayInfo != null) {
            trayDynamicImg = giftTrayInfo.getTrayDynamicImg();
        } else {
            trayDynamicImg = null;
        }
        sb.append(trayDynamicImg);
        ALogger.i("InteractAnimation.SenderSeatTasklet", StringBuilderCache.release(sb));
        C1891950zDy c1891950zDy = this.LJ;
        c1891950zDy.getClass();
        HashMap<String, HSImageView> map = C1354060lEP.LIZ;
        final HSImageView hSImageViewLIZ = map.get(c1891950zDy.LIZ);
        if (hSImageViewLIZ != null) {
            DraweeController controller = hSImageViewLIZ.getController();
            if (controller != null && (animatable2 = controller.getAnimatable()) != null) {
                animatable2.stop();
            }
        } else {
            hSImageViewLIZ = c1891950zDy.LIZIZ.LIZ();
            map.put(c1891950zDy.LIZ, hSImageViewLIZ);
        }
        this.LJFF = hSImageViewLIZ;
        FrameLayout frameLayoutI4 = this.LIZLLL.I4();
        if (hSImageViewLIZ.getParent() == null) {
            frameLayoutI4.addView(hSImageViewLIZ);
        }
        int iLIZ = 0;
        boolean z = true;
        if (hSImageViewLIZ.getController() == null) {
            GiftTrayInfo giftTrayInfo2 = this.LIZJ;
            if (giftTrayInfo2 != null) {
                trayDynamicImg2 = giftTrayInfo2.getTrayDynamicImg();
            }
            ImageRequest[] imageRequestArrLIZIZ = LiveImageUtils.LIZIZ(1, trayDynamicImg2);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZIZ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0z0Q
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    super.onFailure(str, th);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable3) {
                    super.onFinalImageSet(str, obj, animatable3);
                    if (animatable3 instanceof AnimatedDrawable2) {
                        C1891900zDt c1891900zDt = this.LIZ;
                        HSImageView hSImageView = hSImageViewLIZ;
                        AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable3;
                        c1891900zDt.getClass();
                        animatedDrawable2.setAnimationListener(new C1883560z0R(c1891900zDt, hSImageView));
                        FrescoHackExtKt.LIZIZ(animatedDrawable2);
                        animatedDrawable2.start();
                    }
                }
            });
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
            hSImageViewLIZ.setController(abstractDraweeControllerBuild);
        } else {
            DraweeController controller2 = hSImageViewLIZ.getController();
            if (controller2 != null && (animatable = controller2.getAnimatable()) != null) {
                AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                animatedDrawable2.setAnimationListener(new C1883560z0R(this, hSImageViewLIZ));
                FrescoHackExtKt.setDropFramesFrameScheduler(animatedDrawable2);
                animatedDrawable2.start();
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZLLL.I4(), new int[2]);
        ViewGroup.LayoutParams layoutParams = hSImageViewLIZ.getLayoutParams();
        layoutParams.width = (int) C1621630sBy.LIZIZ(50.0f);
        layoutParams.height = (int) C1621630sBy.LIZIZ(50.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageViewLIZ, layoutParams);
        PointF pointF = this.LIZ.LIZLLL.LIZ;
        if (pointF != null) {
            hSImageViewLIZ.setX((pointF.x - r4[0]) - (hSImageViewLIZ.getLayoutParams().width / 2));
            hSImageViewLIZ.setY((pointF.y - r4[1]) - (hSImageViewLIZ.getLayoutParams().height / 2));
            String str = this.LIZ.LIZLLL.LIZIZ.get(0);
            C1637900scD c1637900scD = this.LIZ.LIZIZ.LJIIL;
            EPointF ePointFUd = this.LIZLLL.Ud(str);
            if (ePointFUd == null || pointF.x <= ((PointF) ePointFUd).x) {
                z = false;
            }
            float fLIZ = 0.0f;
            if (z) {
                hSImageViewLIZ.setScaleX(-1.0f);
                if (c1637900scD != null) {
                    iLIZ = c1637900scD.LIZ();
                }
                int i = -iLIZ;
                int i2 = this.LJII;
                if (ePointFUd != null) {
                    PointF pointF2 = new PointF();
                    double radians = Math.toRadians(i);
                    float f = i2 / 2.0f;
                    if (i % 90 == 0) {
                        if (i < 0) {
                            pointF2.x = pointF.x;
                            pointF2.y = pointF.y - (i2 / 2);
                        } else if (i == 0) {
                            pointF2.x = pointF.x - f;
                            pointF2.y = pointF.y;
                        } else {
                            pointF2.x = pointF.x;
                            pointF2.y = pointF.y + (i2 / 2);
                        }
                    } else {
                        pointF2.x = pointF.x - f;
                        pointF2.y = (float) (pointF.y + ((Math.tan(radians) * i2) / 2.0f));
                    }
                    fLIZ = C1638190scg.LIZ(pointF, pointF2, ePointFUd);
                }
                hSImageViewLIZ.setRotation(fLIZ);
                return;
            }
            hSImageViewLIZ.setScaleX(1.0f);
            if (c1637900scD != null) {
                iLIZ = c1637900scD.LIZ();
            }
            int i3 = -iLIZ;
            int i4 = this.LJII;
            if (ePointFUd != null) {
                double radians2 = Math.toRadians(i3);
                float f2 = i4 / 2.0f;
                PointF pointF3 = new PointF();
                if (i3 % 90 == 0) {
                    if (i3 < 0) {
                        pointF3.x = pointF.x;
                        pointF3.y = pointF.y - (i4 / 2);
                    } else if (i3 == 0) {
                        pointF3.x = pointF.x + f2;
                        pointF3.y = pointF.y;
                    } else {
                        pointF3.x = pointF.x;
                        pointF3.y = pointF.y + (i4 / 2);
                    }
                } else {
                    pointF3.x = pointF.x + f2;
                    pointF3.y = (float) (pointF.y + (Math.tan(radians2) * f2));
                }
                fLIZ = C1638190scg.LIZ(pointF, pointF3, ePointFUd);
            }
            hSImageViewLIZ.setRotation(fLIZ);
        }
    }

    public final void LIZIZ(final HSImageView hSImageView, Animatable animatable) {
        int iHashCode;
        Boolean boolValueOf;
        Animatable animatable2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnimationStop.Tasklet:");
        sb.append(hashCode());
        sb.append(",drawable:");
        if (animatable != null) {
            iHashCode = animatable.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(",running:");
        if (animatable != null) {
            boolValueOf = Boolean.valueOf(animatable.isRunning());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.d("InteractAnimation.SenderSeatTasklet", StringBuilderCache.release(sb));
        if (this.LJI) {
            return;
        }
        DraweeController controller = hSImageView.getController();
        if (controller == null || (animatable2 = controller.getAnimatable()) == null || !animatable2.isRunning()) {
            hSImageView.setController(null);
            final FrameLayout frameLayoutI4 = this.LIZLLL.I4();
            TimonTransmit.android_view_View_post(frameLayoutI4, new Runnable() { // from class: X.0zDw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutI4, hSImageView);
                    C1891950zDy c1891950zDy = this.LJ;
                    c1891950zDy.getClass();
                    C1354060lEP.LIZ.remove(c1891950zDy.LIZ);
                }
            });
        }
        this.LJI = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1891900zDt(C671890QGy revenueData, IInteractEmojiAnim animationData, GiftTrayInfo giftTrayInfo, InterfaceC1891990zE2 mSeatInfoProvider, C1891980zE1 mAnimationViewProvider) {
        super(revenueData, animationData);
        Intrinsics.checkNotNullParameter(revenueData, "revenueData");
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        Intrinsics.checkNotNullParameter(mSeatInfoProvider, "mSeatInfoProvider");
        Intrinsics.checkNotNullParameter(mAnimationViewProvider, "mAnimationViewProvider");
        this.LIZJ = giftTrayInfo;
        this.LIZLLL = mSeatInfoProvider;
        String senderUid = revenueData.LIZIZ.getSenderUid();
        this.LJ = new C1891950zDy(senderUid == null ? "" : senderUid, mAnimationViewProvider);
        this.LJII = (int) C1621630sBy.LIZIZ(50.0f);
    }
}
