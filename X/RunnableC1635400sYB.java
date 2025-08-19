package X;

import Y.ACListenerS53S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.TrayPostEffect;
import com.bytedance.android.livesdk.gift.platform.business.anchor.AnchorTrayPostEffectService;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.scope.ScopeManager;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0sYB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1635400sYB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NormalGiftCombViewV2 a;

    public RunnableC1635400sYB(NormalGiftCombViewV2 normalGiftCombViewV2) {
        this.a = normalGiftCombViewV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objLJFF;
        boolean z;
        Integer numValueOf;
        TrayPostEffect trayPostEffect;
        Object objLJFF2;
        final IImageModel postEffectImg;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        Integer numValueOf2;
        Integer numValueOf3;
        boolean z2;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        final IText postEffectSubtitle = null;
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, AnchorTrayPostEffectService.class);
        } else {
            objLJFF = null;
        }
        AnchorTrayPostEffectService anchorTrayPostEffectService = (AnchorTrayPostEffectService) objLJFF;
        if (anchorTrayPostEffectService != null) {
            TrayPostEffect trayPostEffect2 = this.a.C;
            if (trayPostEffect2 != null && (numValueOf3 = Integer.valueOf(trayPostEffect2.getPostEffectSource())) != null) {
                if (C0QCD.LIZ().LIZIZ()) {
                    AnonymousClass0249 anonymousClass0249 = (AnonymousClass0249) ((Map) anchorTrayPostEffectService.c.getValue()).get(numValueOf3);
                    if (anonymousClass0249 != null) {
                        z2 = anonymousClass0249.LIZIZ;
                    } else {
                        z2 = false;
                    }
                    if (anchorTrayPostEffectService.b.get() || z2) {
                    }
                }
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        TrayPostEffect trayPostEffect3 = this.a.C;
        if (trayPostEffect3 != null) {
            numValueOf = Integer.valueOf(trayPostEffect3.getPostEffectSource());
        } else {
            numValueOf = null;
        }
        C1637990scM c1637990scM = C1637980scL.LIZ;
        if ((!CollectionsKt___CollectionsKt.contains((List) C1638650sdQ.LJIJJLI.getValue(null, C1638650sdQ.LIZ[20]), numValueOf)) && (trayPostEffect = this.a.C) != null && C0ADR.LIZ(trayPostEffect) && z) {
            GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ2 != null) {
                ScopeManager.LIZ.getClass();
                objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, AnchorTrayPostEffectService.class);
            } else {
                objLJFF2 = null;
            }
            AnchorTrayPostEffectService anchorTrayPostEffectService2 = (AnchorTrayPostEffectService) objLJFF2;
            if (anchorTrayPostEffectService2 != null) {
                TrayPostEffect trayPostEffect4 = this.a.C;
                if (trayPostEffect4 != null) {
                    numValueOf2 = Integer.valueOf(trayPostEffect4.getPostEffectSource());
                } else {
                    numValueOf2 = null;
                }
                anchorTrayPostEffectService2.LIZ(numValueOf2);
            }
            TrayPostEffect trayPostEffect5 = this.a.C;
            if (trayPostEffect5 != null && (postEffectImg = trayPostEffect5.getPostEffectImg()) != null && postEffectImg.isValid()) {
                NormalGiftCombViewV2 normalGiftCombViewV2 = this.a;
                View viewLJIILJJIL = normalGiftCombViewV2.LJIILJJIL(R.id.gqq);
                if (viewLJIILJJIL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL, new ACListenerS53S0100000_16(normalGiftCombViewV2, 16));
                }
                View viewLJIILJJIL2 = normalGiftCombViewV2.LJIILJJIL(R.id.j0h);
                if (viewLJIILJJIL2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL2, new ACListenerS53S0100000_16(normalGiftCombViewV2, 17));
                }
                NormalGiftMessage normalGiftMessage = normalGiftCombViewV2.h;
                if (normalGiftMessage != null && (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null) {
                    trayInfo.setTrayPostEffect(normalGiftCombViewV2.C);
                }
                C1635410sYC c1635410sYC = normalGiftCombViewV2.T;
                NormalGiftMessage normalGiftMessage2 = normalGiftCombViewV2.h;
                TrayPostEffect trayPostEffect6 = normalGiftCombViewV2.C;
                if (trayPostEffect6 != null) {
                    postEffectSubtitle = trayPostEffect6.getPostEffectSubtitle();
                }
                c1635410sYC.getClass();
                C1634940sXR c1634940sXR = c1635410sYC.LJIIJJI;
                if (c1634940sXR != null) {
                    c1634940sXR.LIZJ();
                }
                HSImageView hSImageView = c1635410sYC.LIZLLL;
                View view = c1635410sYC.LJFF;
                View view2 = c1635410sYC.LJII;
                View view3 = c1635410sYC.LJI;
                ViewGroup viewGroup = c1635410sYC.LIZIZ;
                final C1634940sXR c1634940sXR2 = new C1634940sXR(hSImageView, view, view2, view3, viewGroup, c1635410sYC.LJ, c1635410sYC.LJIIIIZZ, normalGiftMessage2);
                c1635410sYC.LJIIJJI = c1634940sXR2;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "scaleX", 1.0f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                animatorSet.setDuration(250L);
                c1634940sXR2.LJIIIZ = animatorSet;
                animatorSet.start();
                if (viewGroup != null) {
                    TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0s2Y
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r2v4, types: [T, android.animation.ObjectAnimator] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            final C1634940sXR c1634940sXR3 = c1634940sXR2;
                            IImageModel iImageModel = postEffectImg;
                            IText iText = postEffectSubtitle;
                            HSImageView hSImageView2 = c1634940sXR3.LIZ;
                            if (hSImageView2 != null) {
                                hSImageView2.setController(null);
                            }
                            HSImageView hSImageView3 = c1634940sXR3.LIZ;
                            if (hSImageView3 != null) {
                                hSImageView3.setVisibility(0);
                            }
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            if (iText != null) {
                                TextView textView = c1634940sXR3.LJFF;
                                if (textView != null) {
                                    textView.setText(((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(iText, "点击查看"));
                                }
                                TextView textView2 = c1634940sXR3.LJFF;
                                if (textView2 != null) {
                                    textView2.setVisibility(0);
                                }
                                TextView textView3 = c1634940sXR3.LJFF;
                                if (textView3 != null) {
                                    textView3.setAlpha(0.0f);
                                }
                                ?? OfFloat = ObjectAnimator.ofFloat(c1634940sXR3.LJFF, "alpha", 0.0f, 1.0f);
                                objectRef.element = OfFloat;
                                OfFloat.setDuration(500L);
                            }
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0s2a
                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFailure(String str, Throwable th) {
                                    c1634940sXR3.LIZIZ();
                                    booleanRef.element = true;
                                }

                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                                    AnimatedDrawable2 animatedDrawable2;
                                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                        Ref.BooleanRef booleanRef2 = booleanRef;
                                        C1634940sXR c1634940sXR4 = c1634940sXR3;
                                        Ref.ObjectRef<ObjectAnimator> objectRef2 = objectRef;
                                        Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                                        booleanRef2.element = true;
                                        c1634940sXR4.LJIIIIZZ = animatedDrawable2;
                                        FrescoHackExtKt.LIZIZ(animatedDrawable2);
                                        AnimatedDrawable2 animatedDrawable22 = c1634940sXR4.LJIIIIZZ;
                                        if (animatedDrawable22 != null) {
                                            C913230ZlO.LIZ(animatedDrawable22, new ALambdaS557S0200000_32(c1634940sXR4, booleanRef3, 30), AFLambdaS330S0000000_32.get$arr$(154));
                                        }
                                        AnimatedDrawable2 animatedDrawable23 = c1634940sXR4.LJIIIIZZ;
                                        if (animatedDrawable23 != null) {
                                            animatedDrawable23.start();
                                        }
                                        ObjectAnimator objectAnimator = objectRef2.element;
                                        if (objectAnimator != null) {
                                            objectAnimator.start();
                                        }
                                    }
                                }
                            };
                            ViewGroup viewGroup2 = c1634940sXR3.LJ;
                            if (viewGroup2 != null) {
                                TimonTransmit.android_view_View_postDelayed(viewGroup2, new Runnable() { // from class: X.0s2Z
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (!booleanRef.element) {
                                            c1634940sXR3.LIZIZ();
                                        }
                                    }
                                }, 5000L);
                            }
                            if (iImageModel.isValid()) {
                                HSImageView hSImageView4 = c1634940sXR3.LIZ;
                                if (hSImageView4 != null) {
                                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
                                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                                    pipelineDraweeControllerBuilder.setUri(iImageModel.getUrls().get(0));
                                    pipelineDraweeControllerBuilder.setAutoPlayAnimations(false);
                                    hSImageView4.setController(pipelineDraweeControllerBuilder.build());
                                    return;
                                }
                                return;
                            }
                            c1634940sXR3.LIZIZ();
                        }
                    }, 150L);
                }
            }
        } else {
            NormalGiftCombViewV2 normalGiftCombViewV22 = this.a;
            normalGiftCombViewV22.e = normalGiftCombViewV22.o.LIZJ(normalGiftCombViewV22, normalGiftCombViewV22.I);
            Animator animator = this.a.e;
            if (animator != null) {
                animator.start();
            }
        }
        InterfaceC1637740sbx interfaceC1637740sbx = this.a.p;
        if (interfaceC1637740sbx != null) {
            interfaceC1637740sbx.LIZIZ();
        }
    }
}
