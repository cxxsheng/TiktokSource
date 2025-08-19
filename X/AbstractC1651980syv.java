package X;

import X.C1603160riB;
import Y.ATListenerS640S0100000_34;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.model.IGiftTip;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftLabelTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.SweepGiftHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.BanSendGiftSelfTipsEffect;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnGiftAnimShakeFinish;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnGiftExposureAnimShow;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShakeGiftIcon;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowAISceneLabel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowGiftExposureAnim;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowSweepAnim;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.VisualStatus;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.util.GiftImageLoader;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0syv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1651980syv extends BaseMVIListItem<ItemListData, GiftAction> {
    public static final TransmitHandler LJJJLL;
    public final int LJIIJJI;
    public final int LJIIL;
    public final boolean LJIILIIL;
    public final float LJIILJJIL;
    public final float LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final Lazy LJIJ;
    public final float LJIJI;
    public final HSImageView LJIJJ;
    public final HSImageView LJIJJLI;
    public final HSImageView LJIL;
    public final TextView LJJ;
    public final HSImageView LJJI;
    public final HSImageView LJJIFFI;
    public final TextView LJJII;
    public final Lazy LJJIII;
    public final GiftLabelTextView LJJIIJ;
    public final View LJJIIJZLJL;
    public final GiftIconMaskView LJJIIZ;
    public final View LJJIIZI;
    public final HSImageView LJJIJ;
    public int LJJIJIIJI;
    public String LJJIJIIJIL;
    public Long LJJIJIL;
    public String LJJIJL;
    public ItemStatus LJJIJLIJ;
    public C1652180szF LJJIL;
    public C1603160riB LJJIZ;
    public SweepGiftHelper LJJJ;
    public int LJJJI;
    public int LJJJIL;
    public Boolean LJJJJ;
    public final C21236517wu LJJJJI;
    public boolean LJJJJIZL;
    public boolean LJJJJJ;
    public final C1644440sml LJJJJJL;
    public IImageModel LJJJJL;
    public String LJJJJLI;
    public IImageModel LJJJJLL;
    public final GiftContext LJJJJZ;
    public AnimatorSet LJJJJZI;
    public final C1652390sza LJJJLIIL;

    public abstract void LJIJJ(C21111217ch<ItemListData> c21111217ch, ItemListData itemListData);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x080d  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023f  */
    @Override // com.bytedance.android.anya.BaseMVIView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C21111217ch r29, com.bytedance.android.anya.MVIState r30) {
        /*
            Method dump skipped, instructions count: 2576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1651980syv.LIZIZ(X.17ch, com.bytedance.android.anya.MVIState):void");
    }

    public final C1652000syx LJIIZILJ() {
        return (C1652000syx) this.LJJIII.getValue();
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BasePanelViewHolderItem_<clinit>_uiHandler");
        LJJJLL = transmitHandler;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        LJJI();
        GiftIconMaskView giftIconMaskView = this.LJJIIZ;
        if (giftIconMaskView != null) {
            giftIconMaskView.setVisibility(8);
        }
        AnimatorSet animatorSet = this.LJJJJZI;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.LJJIJ.setController(null);
        this.LJJIJ.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.FunctionReference] */
    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        GiftContext giftContext;
        this.LJJIZ = new C1603160riB(this.LJJIIZ, this.LJJI);
        C1603160riB c1603160riB = this.LJJIZ;
        if (c1603160riB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGiftImageMaskHelper");
            c1603160riB = null;
        }
        this.LJJJ = new SweepGiftHelper(c1603160riB, this.LJJIIZ);
        LJJI();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LJIIIZ, new ATListenerS640S0100000_34(this, 0));
        if (((Number) this.LJII.invoke()).intValue() == 0 && (giftContext = this.LJJJJZ) != null) {
            C951570alE c951570alE = giftContext.P;
            KProperty<?>[] kPropertyArr = GiftContext.p2;
            if (!((Boolean) ((InterfaceC1162304Zu) c951570alE.LIZ(giftContext, kPropertyArr[48])).getValue()).booleanValue()) {
                GiftContext giftContext2 = this.LJJJJZ;
                ((InterfaceC1162304Zu) giftContext2.P.LIZ(giftContext2, kPropertyArr[48])).setValue(Boolean.TRUE);
                AsyncStackHandler.postAtFrontOfQueue(LJJJLL, new Runnable() { // from class: X.0sih
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJJJZ.ol1().setValue(Long.valueOf(System.currentTimeMillis()));
                        C21223317um.LJ("ttlive_gift_panel_metrics", "panel content first render done", null);
                    }
                });
            }
        }
    }

    public final void LJJI() {
        Animatable animatable;
        DraweeController controller;
        Animatable animatable2;
        AnimatedDrawable2 animatedDrawable2;
        DraweeController controller2;
        HSImageView hSImageView = this.LJJIFFI;
        if (hSImageView != null && (controller2 = hSImageView.getController()) != null) {
            animatable = controller2.getAnimatable();
        } else {
            animatable = null;
        }
        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
            animatedDrawable2.setAnimationListener(null);
        }
        HSImageView hSImageView2 = this.LJJIFFI;
        if (hSImageView2 != null && (controller = hSImageView2.getController()) != null && (animatable2 = controller.getAnimatable()) != null) {
            animatable2.stop();
        }
        HSImageView hSImageView3 = this.LJJIFFI;
        if (hSImageView3 != null) {
            hSImageView3.setController(null);
        }
        HSImageView hSImageView4 = this.LJJIFFI;
        if (hSImageView4 != null) {
            hSImageView4.setVisibility(8);
        }
        HSImageView hSImageView5 = this.LJJI;
        if (hSImageView5 != null) {
            hSImageView5.setVisibility(0);
        }
    }

    public final void LJJII() {
        AnimatorSet animatorSet = this.LJJJJZI;
        if (animatorSet != null && animatorSet.isRunning()) {
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJJIJ, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJJIJ, "scaleY", 0.0f, 1.0f);
        animatorSet2.setDuration(500L);
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(ObjectAnimator.ofFloat(this.LJJIJ, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(this.LJJIJ, "scaleY", 1.0f, 0.0f));
        animatorSet3.setDuration(500L);
        animatorSet3.setStartDelay(1200L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.LJJJJZI = animatorSet4;
        animatorSet4.playSequentially(animatorSet2, animatorSet3);
        AnimatorSet animatorSet5 = this.LJJJJZI;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }

    public void LJIJJLI(IImageModel iImageModel) {
        this.LJIJJLI.setVisibility(8);
    }

    public String LJIJ(C1651860syj dialogIconModel) {
        Intrinsics.checkNotNullParameter(dialogIconModel, "dialogIconModel");
        String str = dialogIconModel.LJIIJJI;
        if (str != null && str.length() > 0) {
            return str;
        }
        return dialogIconModel.LJIILL;
    }

    public final void LJJIFFI(IGiftTip iGiftTip) {
        Spannable spannableJW = ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(iGiftTip.getDisplayText(), "");
        if (TextUtils.isEmpty(spannableJW)) {
            this.LJJIIJ.setVisibility(8);
            this.LJIL.setVisibility(8);
        } else {
            this.LJJIIJ.setText(spannableJW);
            this.LJJIIJ.setVisibility(0);
        }
    }

    public final void LJJIIJ(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.LJJII.getText().toString());
        sb.append(" ");
        sb.append(this.LJJ.getText().toString());
        if (z) {
            sb.append(" 双击赠送");
        }
        LiveAccessibilityHelper.LIZJ(this.LJIIIZ, sb.toString(), z, true);
    }

    public final void LJJIIJZLJL(String str) {
        if (str != null && str.length() != 0) {
            this.LJJ.setVisibility(0);
            this.LJJ.setText(str);
            this.LJJ.setTextColor(C1652420szd.LIZ());
            this.LJJ.requestLayout();
            return;
        }
        this.LJJ.setVisibility(8);
    }

    public final void LJIJI(final ShowGiftExposureAnim model) {
        Context context;
        Resources resources;
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getAnim() == null) {
            return;
        }
        HSImageView hSImageView2 = this.LJJIFFI;
        if (hSImageView2 != null && hSImageView2.getVisibility() == 0) {
            return;
        }
        List<String> urls = model.getAnim().getUrls();
        String str = null;
        if (urls != null && urls.size() > 0) {
            str = (String) CollectionsKt___CollectionsKt.first((List) urls);
        }
        BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0szI
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str2, Throwable th) {
                super.onFailure(str2, th);
                HSImageView hSImageView3 = this.LIZ.LJJIFFI;
                if (hSImageView3 != null) {
                    hSImageView3.setController(null);
                }
                HSImageView hSImageView4 = this.LIZ.LJJIFFI;
                if (hSImageView4 != null) {
                    hSImageView4.setVisibility(8);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                AnimatedDrawable2 animatedDrawable2;
                if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                    final AbstractC1651980syv abstractC1651980syv = this.LIZ;
                    final ShowGiftExposureAnim showGiftExposureAnim = model;
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0szJ
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                            abstractC1651980syv.LJJI();
                            abstractC1651980syv.LJIILJJIL(new OnGiftExposureAnimShow(showGiftExposureAnim.getPagerPosition(), showGiftExposureAnim.getPosition()));
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                            HSImageView hSImageView3;
                            if (i > 1 && (hSImageView3 = abstractC1651980syv.LJJI) != null && hSImageView3.getVisibility() == 0) {
                                HSImageView hSImageView4 = abstractC1651980syv.LJJI;
                                if (hSImageView4 != null) {
                                    hSImageView4.setVisibility(4);
                                }
                                GiftIconMaskView giftIconMaskView = abstractC1651980syv.LJJIIZ;
                                if (giftIconMaskView != null) {
                                    giftIconMaskView.setVisibility(4);
                                }
                            }
                        }
                    });
                    FrescoHackExtKt.LIZIZ(animatedDrawable2);
                    animatedDrawable2.start();
                }
            }
        };
        HSImageView hSImageView3 = this.LJJIFFI;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(0);
        }
        HSImageView hSImageView4 = this.LJJIFFI;
        if (hSImageView4 != null && (context = hSImageView4.getContext()) != null && (resources = context.getResources()) != null && (hSImageView = this.LJJIFFI) != null) {
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(resources);
            genericDraweeHierarchyBuilder.setFadeDuration(0);
            hSImageView.setHierarchy(genericDraweeHierarchyBuilder.build());
        }
        HSImageView hSImageView5 = this.LJJIFFI;
        if (hSImageView5 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
            hSImageView5.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public boolean LIZLLL(final InterfaceC1479650oUy e) throws NumberFormatException {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(e, "e");
        int i = 0;
        if (e instanceof ShakeGiftIcon) {
            ShakeGiftIcon shakeGiftIcon = (ShakeGiftIcon) e;
            if ((shakeGiftIcon.getPosition() == LJIILL() && shakeGiftIcon.getPagerPosition() == this.LJIIJJI && shakeGiftIcon.getCounterPosition() == -1) || (this.LJIILIIL && shakeGiftIcon.getPosition() == LJIILL())) {
                LJJIII(shakeGiftIcon.getToastText(), new C040M() { // from class: X.0sze
                    public DelegateAnimatorListener _d_p;

                    @Override // X.C040M, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LJIILJJIL(new OnGiftAnimShakeFinish(((ShakeGiftIcon) e).getPagerPosition(), ((ShakeGiftIcon) e).getPosition(), ((ShakeGiftIcon) e).getCounterPosition(), ((ShakeGiftIcon) e).getTopicPagerPosition(), this.a.LJIILIIL));
                    }
                });
                return true;
            }
        } else {
            if (e instanceof BanSendGiftSelfTipsEffect) {
                C21198317qk.LIZ(R.string.__res_0x7f1190ed, 0);
                C1148650ft6.LIZ();
                return true;
            }
            if (e instanceof ShowSweepAnim) {
                ShowSweepAnim showSweepAnim = (ShowSweepAnim) e;
                if (showSweepAnim.getPosition() == LJIILL() && showSweepAnim.getPagerPosition() == this.LJIIJJI) {
                    SweepGiftHelper sweepGiftHelper = this.LJJJ;
                    if (sweepGiftHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSweepHelper");
                        sweepGiftHelper = null;
                    }
                    C1651860syj c1651860syj = sweepGiftHelper.LIZJ;
                    if (c1651860syj != null) {
                        String str = C1649330sue.LJIIJJI().get(String.valueOf(c1651860syj.LIZ.getId()));
                        if (str != null) {
                            i = Integer.parseInt(str);
                        }
                        HashMap<String, String> mapLJIIJJI = C1649330sue.LJIIJJI();
                        C1651860syj c1651860syj2 = sweepGiftHelper.LIZJ;
                        if (c1651860syj2 != null) {
                            lValueOf = Long.valueOf(c1651860syj2.LIZIZ);
                        } else {
                            lValueOf = null;
                        }
                        mapLJIIJJI.put(String.valueOf(lValueOf), String.valueOf(i + 1));
                        C1649330sue.LJIILLIIL.setValue(null, C1649330sue.LIZ[15], mapLJIIJJI);
                        c1651860syj.LIZ.setHasSweepLight(true);
                        sweepGiftHelper.LIZ(null);
                    }
                    return true;
                }
            } else if (e instanceof ShowGiftExposureAnim) {
                ShowGiftExposureAnim showGiftExposureAnim = (ShowGiftExposureAnim) e;
                if (showGiftExposureAnim.getPosition() == LJIILL() && showGiftExposureAnim.getPagerPosition() == this.LJIIJJI && showGiftExposureAnim.getCounterPosition() == -1 && this.LJIIL == showGiftExposureAnim.getTopicPagerPosition()) {
                    LJIJI(showGiftExposureAnim);
                    return true;
                }
            } else if (e instanceof ShowAISceneLabel) {
                ShowAISceneLabel showAISceneLabel = (ShowAISceneLabel) e;
                if (showAISceneLabel.getPosition() == LJIILL() && showAISceneLabel.getPagerPosition() == this.LJIIJJI) {
                    IImageModel showImage = showAISceneLabel.getShowImage();
                    if (showImage != null && this.LJIL.getVisibility() != 0 && this.LJJIIJ.getVisibility() != 0) {
                        GiftImageLoader giftImageLoader = GiftImageLoader.LIZ;
                        HSImageView hSImageView = this.LJJIJ;
                        int iLIZIZ = C1652420szd.LIZIZ(R.dimen.__res_0x7f070bf2);
                        int iLIZIZ2 = C1652420szd.LIZIZ(R.dimen.__res_0x7f070bf1);
                        ImageLoadListener imageLoadListener = new ImageLoadListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.BasePanelViewHolderItem$showAiSceneLabel$1
                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final /* synthetic */ void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                                ImageLoadListener.CC.$default$onFinalImageSet(this, str2, imageInfo, animatable);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                                ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                                ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final void onFailed(IImageModel iImageModel, Exception exc) {
                                ImageLoadListener.CC.$default$onFailed(this, iImageModel, exc);
                                this.LIZ.LJJIJ.setVisibility(8);
                            }

                            @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                            public final void onSuccess(IImageModel iImageModel, int i2, int i3, boolean z) {
                                AnimatorSet animatorSet;
                                this.LIZ.LJJIJ.setScaleX(0.0f);
                                this.LIZ.LJJIJ.setScaleY(0.0f);
                                this.LIZ.LJJIJ.setVisibility(0);
                                SweepGiftHelper sweepGiftHelper2 = this.LIZ.LJJJ;
                                SweepGiftHelper sweepGiftHelper3 = null;
                                if (sweepGiftHelper2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mSweepHelper");
                                    sweepGiftHelper2 = null;
                                }
                                C1603160riB c1603160riB = sweepGiftHelper2.LIZ;
                                AnimatorSet animatorSet2 = c1603160riB.LIZJ;
                                if ((animatorSet2 != null && animatorSet2.isRunning()) || ((animatorSet = c1603160riB.LIZLLL) != null && animatorSet.isRunning())) {
                                    this.LIZ.LJJII();
                                    return;
                                }
                                SweepGiftHelper sweepGiftHelper4 = this.LIZ.LJJJ;
                                if (sweepGiftHelper4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mSweepHelper");
                                } else {
                                    sweepGiftHelper3 = sweepGiftHelper4;
                                }
                                sweepGiftHelper3.LIZ(new ALambdaS865S0100000_34(this.LIZ, 3));
                            }
                        };
                        giftImageLoader.getClass();
                        GiftImageLoader.LIZ(hSImageView, showImage, null, 300, iLIZIZ, iLIZIZ2, null, imageLoadListener, false, true, "");
                    } else {
                        this.LJJIJ.setVisibility(8);
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public boolean LJJ(MotionEvent event, View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        return this.LJJJJI.LIZIZ(event, v);
    }

    public final void LJIL(int i, Boolean bool) {
        this.LJJJJ = bool;
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            VisualStatus visualStatus = VisualStatus.INSTANCE;
            if ((visualStatus.getLOCK() & i) != visualStatus.getLOCK() && (i & visualStatus.getLOCK_NORMAL()) != visualStatus.getLOCK_NORMAL()) {
                this.LJJIIZI.setVisibility(8);
                return;
            }
        }
        this.LJJIIZI.setVisibility(0);
    }

    public final void LJJIII(String toast, C040M animationListener) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        Intrinsics.checkNotNullParameter(animationListener, "animationListener");
        C21198317qk.LIZIZ(toast, 0);
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this.LJIIIZ, PropertyValuesHolder.ofKeyframe(View.TRANSLATION_X, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -this.LJIILLIIL), Keyframe.ofFloat(0.26f, this.LJIILLIIL), Keyframe.ofFloat(0.42f, -this.LJIILLIIL), Keyframe.ofFloat(0.58f, this.LJIILLIIL), Keyframe.ofFloat(0.74f, -this.LJIILLIIL), Keyframe.ofFloat(0.9f, this.LJIILLIIL), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(500L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        TimonTransmit.android_animation_Animator_addListener(duration, animationListener);
        duration.start();
    }

    public final void LJJIIZ(int i, int i2, View view) {
        if (((Boolean) this.LJIJ.getValue()).booleanValue()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public final String LJIILLIIL(Long l, String str, String str2) {
        boolean z;
        this.LJJIJL = str;
        this.LJJIJIIJIL = str2;
        this.LJJIJIL = l;
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                if (this.LJJIIZI.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return C1648170ssm.LIZ(l, z);
            }
            return str2;
        }
        return str;
    }

    public /* synthetic */ AbstractC1651980syv(ViewGroup viewGroup, View view, int i, int i2, int i3) {
        this(i, (i3 & 8) != 0 ? -1 : i2, false, view, viewGroup);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v56, types: [X.0sza] */
    public AbstractC1651980syv(int i, int i2, boolean z, View inflateView, ViewGroup parent) {
        super(inflateView, new ItemListData());
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(inflateView, "inflateView");
        this.LJIIJJI = i;
        this.LJIIL = i2;
        this.LJIILIIL = z;
        this.LJIILJJIL = 0.32f;
        this.LJIILL = 1.0f;
        this.LJIILLIIL = 20;
        this.LJIIZILJ = -1;
        this.LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(79));
        this.LJIJI = C1621630sBy.LIZIZ(13.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.ooz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIJJ = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.f5j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIJJLI = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.bfh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIL = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.f43);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.j0n);
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNull(hSImageView);
        LJJIIZ(UtilityKotlinExtentionsKt.LJIIJ(56), UtilityKotlinExtentionsKt.LJIIJ(56), hSImageView);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "apply(...)");
        this.LJJI = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.jz5);
        HSImageView hSImageView2 = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNull(hSImageView2);
        LJJIIZ(UtilityKotlinExtentionsKt.LJIIJ(56), UtilityKotlinExtentionsKt.LJIIJ(56), hSImageView2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "apply(...)");
        this.LJJIFFI = hSImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.j02);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJJII = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 69));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.j0s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJJIIJ = (GiftLabelTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.emv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJJIIJZLJL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.j0p);
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        Intrinsics.checkNotNull(giftIconMaskView);
        LJJIIZ(UtilityKotlinExtentionsKt.LJIIJ(56), UtilityKotlinExtentionsKt.LJIIJ(56), giftIconMaskView);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "apply(...)");
        this.LJJIIZ = giftIconMaskView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.j0z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.LJJIIZI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.j0o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.LJJIJ = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        this.LJJIJIIJI = VisualStatus.INSTANCE.getIDLE();
        this.LJJIJLIJ = ItemStatus.IDLE;
        this.LJJIL = new C1652180szF(0, null, 0, null, false, null, null, 0, 255);
        this.LJJJI = -1;
        this.LJJJIL = -1;
        LJIILL();
        this.LJJJJI = new C21236517wu(new ALambdaS863S0100000_32(this, 141), new ALambdaS863S0100000_32(this, 142), new ALambdaS863S0100000_32(this, 143), new ALambdaS863S0100000_32(this, 144));
        this.LJJJJJL = new C1644440sml(null, null, 7);
        this.LJJJJZ = C1644670sn8.LIZIZ();
        this.LJJJLIIL = new AnimatorListenerAdapter() { // from class: X.0sza
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                DraweeController controller;
                Animatable animatable;
                Intrinsics.checkNotNullParameter(animation, "animation");
                HSImageView hSImageViewLIZIZ = this.a.LJIIZILJ().LIZIZ();
                if (hSImageViewLIZIZ != null && (controller = hSImageViewLIZIZ.getController()) != null && (animatable = controller.getAnimatable()) != null) {
                    animatable.start();
                }
            }
        };
    }
}
