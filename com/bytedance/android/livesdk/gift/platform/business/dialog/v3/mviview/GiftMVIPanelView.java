package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1628140sMT;
import X.C1641050shI;
import X.C1641980sin;
import X.C1646440spz;
import X.C1646760sqV;
import X.C1647850ssG;
import X.C1648180ssn;
import X.C17Q7;
import X.C21100817b1;
import X.C21111217ch;
import X.InterfaceC1479650oUy;
import X.InterfaceC15980067j;
import X.InterfaceC1639350seY;
import X.InterfaceC1643320skx;
import X.InterfaceC21107417c5;
import X.InterfaceC21118517ds;
import X.InterfaceC21118617dt;
import X.InterfaceC834920WiN;
import Y.ACListenerS43S0100000_6;
import Y.AUListenerS205S0100000_20;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIComposableView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.gift.tray.DialogStatus;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIPanelView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverSwitchHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDSNoticeState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDynamicPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftMinorsNoticeState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabChangeEffect;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopExchangeViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopPanelViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopVisibleChanged;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowGroupView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowOperation;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowTopicView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.GiftListEdgeTransparentView;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.widget.PublicScreenEdgeTransparentView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class GiftMVIPanelView extends BaseMVIComposableView<GiftPanelState, GiftAction> {
    public static final int LJJJJJ = C1621630sBy.LIZJ(490.0f);
    public static final int LJJJJJL = R.drawable.__res_0x7f0860cf;
    public final Context LJIIJ;
    public final ViewGroup LJIIJJI;
    public final DataCenter LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public final ViewGroup LJIILL;
    public final FrameLayout LJIILLIIL;
    public final FrameLayout LJIIZILJ;
    public final Lazy LJIJ;
    public final FrameLayout LJIJI;
    public final Lazy LJIJJ;
    public final ViewGroup LJIJJLI;
    public final FrameLayout LJIL;
    public final View LJJ;
    public final View LJJI;
    public final FrameLayout LJJIFFI;
    public final ViewGroup LJJII;
    public final FrameLayout LJJIII;
    public final FrameLayout LJJIIJ;
    public final View LJJIIJZLJL;
    public Animator LJJIIZ;
    public Animator LJJIIZI;
    public Animator LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public Animator LJJIJIL;
    public Animator LJJIJL;
    public Animator LJJIJLIJ;
    public Animator LJJIL;
    public final ViewGroup LJJIZ;
    public final ViewGroup LJJJ;
    public final ViewGroup LJJJI;
    public final Lazy LJJJIL;
    public final Lazy LJJJJ;
    public ViewGroup LJJJJI;
    public final Collection<InterfaceC21107417c5<GiftPanelState, ?, ?>> LJJJJIZL;

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final Collection<InterfaceC21107417c5<GiftPanelState, ?, ?>> LJIILL() {
        return this.LJJJJIZL;
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final void LJIILLIIL(C21111217ch c21111217ch, MVIState mVIState, Function1 dispatchDiff) {
        int height;
        FrameLayout frameLayout;
        int iLIZ;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        HSImageView hSImageView;
        IGiftPage iGiftPageLLZL;
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy;
        DraweeView draweeView2;
        GenericDraweeHierarchy genericDraweeHierarchy2;
        GiftPanelState state = (GiftPanelState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(dispatchDiff, "dispatchDiff");
        InterfaceC21118617dt<GiftPanelState, GiftReceiverViewState> receiverState = state.getReceiverState();
        C21111217ch c21111217chLIZ = c21111217ch.LIZ(receiverState);
        if (c21111217chLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(receiverState);
            InterfaceC21118517ds<GiftReceiverViewState, GiftReceiverViewState.Mode> mode = ((GiftReceiverViewState) c21111217chLIZ.LIZ).getMode();
            Object objLIZ = c21111217chLIZ.LIZJ.LIZ(mode);
            if (objLIZ != null) {
                c21111217chLIZ.LIZIZ.LIZ.invoke(mode);
                if (((Boolean) this.LJIIL.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
                    if (objLIZ == GiftReceiverViewState.Mode.IDLE) {
                        this.LJIIL.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG(this.LJJ.getHeight(), true));
                        View view = this.LJJ;
                        if ((view instanceof HSImageView) && (draweeView2 = (DraweeView) view) != null && (genericDraweeHierarchy2 = (GenericDraweeHierarchy) draweeView2.getHierarchy()) != null) {
                            genericDraweeHierarchy2.setRoundingParams(RoundingParams.fromCornersRadii(C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(8.0f), 0.0f, 0.0f));
                        }
                        this.LJJ.setBackgroundResource(R.drawable.__res_0x7f086213);
                        this.LJIILIIL = true;
                    } else {
                        this.LJIIL.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG(this.LJJ.getHeight() + this.LJIILL.getHeight(), true));
                        this.LJIILIIL = false;
                        View view2 = this.LJJ;
                        if ((view2 instanceof HSImageView) && (draweeView = (DraweeView) view2) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                            genericDraweeHierarchy.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, C1621630sBy.LIZJ(8.0f), 0.0f, 0.0f));
                        }
                        this.LJJ.setBackgroundResource(R.drawable.__res_0x7f086215);
                    }
                }
            }
        }
        InterfaceC21118617dt<GiftPanelState, GiftTabViewState> tabState = state.getTabState();
        C21111217ch c21111217chLIZ2 = c21111217ch.LIZ(tabState);
        if (c21111217chLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(tabState);
            InterfaceC21118517ds<GiftTabViewState, Integer> tabType = ((GiftTabViewState) c21111217chLIZ2.LIZ).getTabType();
            Object objLIZ2 = c21111217chLIZ2.LIZJ.LIZ(tabType);
            if (objLIZ2 != null) {
                c21111217chLIZ2.LIZIZ.LIZ.invoke(tabType);
                int iIntValue = ((Number) objLIZ2).intValue();
                if (!C1646760sqV.LJ()) {
                    View view3 = this.LJJ;
                    if ((view3 instanceof HSImageView) && (hSImageView = (HSImageView) view3) != null && (iGiftPageLLZL = ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).LLZL(iIntValue)) != null) {
                        if (!GiftUtilsKt.LJIIJ(iGiftPageLLZL)) {
                            ImageLoader.LIZIZ(hSImageView, R.color.__res_0x7f062338);
                        } else {
                            ImageLoader.LIZJ(hSImageView, iGiftPageLLZL.getBackgroundImage());
                        }
                    }
                }
            }
        }
        InterfaceC21118617dt<GiftPanelState, GiftTopExchangeViewState> topExchangeState = state.getTopExchangeState();
        C21111217ch c21111217chLIZ3 = c21111217ch.LIZ(topExchangeState);
        if (c21111217chLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(topExchangeState);
            InterfaceC21118517ds<GiftTopExchangeViewState, Integer> giftPanelType = ((GiftTopExchangeViewState) c21111217chLIZ3.LIZ).getGiftPanelType();
            Object objLIZ3 = c21111217chLIZ3.LIZJ.LIZ(giftPanelType);
            if (objLIZ3 != null) {
                c21111217chLIZ3.LIZIZ.LIZ.invoke(giftPanelType);
                ((Number) objLIZ3).intValue();
                if (C17Q7.LIZIZ(this.LJIIJ) && this.LJJ.getHeight() != 0) {
                    this.LJIIL.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG(this.LJJ.getHeight() + C1621630sBy.LIZJ(50.0f), true));
                }
            }
        }
        InterfaceC21118617dt<GiftPanelState, GiftMinorsNoticeState> noticeState = state.getNoticeState();
        C21111217ch c21111217chLIZ4 = c21111217ch.LIZ(noticeState);
        if (c21111217chLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(noticeState);
            InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> shouldShow = ((GiftMinorsNoticeState) c21111217chLIZ4.LIZ).getShouldShow();
            Object objLIZ4 = c21111217chLIZ4.LIZJ.LIZ(shouldShow);
            if (objLIZ4 != null) {
                c21111217chLIZ4.LIZIZ.LIZ.invoke(shouldShow);
                boolean zBooleanValue = ((Boolean) objLIZ4).booleanValue();
                if (this.LJIILIIL) {
                    this.LJIILJJIL = zBooleanValue;
                    if (this.LJJ.getHeight() != 0) {
                        int height2 = this.LJJ.getHeight() + ((this.LJIJI.getVisibility() == 0 && zBooleanValue) ? C1621630sBy.LIZJ(28.0f) : 0);
                        if (C17Q7.LIZIZ(this.LJIIJ)) {
                            height2 += C1621630sBy.LIZJ(48.0f);
                        }
                        this.LJIIL.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG(height2, true));
                    }
                }
            }
        }
        InterfaceC21118617dt<GiftPanelState, GiftDSNoticeState> dsNoticeState = state.getDsNoticeState();
        C21111217ch c21111217chLIZ5 = c21111217ch.LIZ(dsNoticeState);
        if (c21111217chLIZ5 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(dsNoticeState);
            InterfaceC21118517ds<GiftDSNoticeState, Integer> dsHeight = ((GiftDSNoticeState) c21111217chLIZ5.LIZ).getDsHeight();
            Object objLIZ5 = c21111217chLIZ5.LIZJ.LIZ(dsHeight);
            if (objLIZ5 != null) {
                c21111217chLIZ5.LIZIZ.LIZ.invoke(dsHeight);
                int iIntValue2 = ((Number) objLIZ5).intValue();
                if (this.LJIILIIL) {
                    this.LJIILJJIL = iIntValue2 != 0;
                    int height3 = this.LJJ.getHeight() + C1621630sBy.LIZJ(iIntValue2);
                    if (this.LJJ.getHeight() != 0) {
                        InterfaceC15980067j.LJJLIL.getClass();
                        InterfaceC1639350seY interfaceC1639350seY = (InterfaceC1639350seY) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1639350seY.class);
                        if (interfaceC1639350seY != null) {
                            interfaceC1639350seY.W10(DialogStatus.DIALOG_OPEN, height3);
                        }
                    }
                }
            }
        }
        InterfaceC21118617dt<GiftPanelState, GiftTopPanelViewState> giftTopPanelState = state.getGiftTopPanelState();
        C21111217ch c21111217chLIZ6 = c21111217ch.LIZ(giftTopPanelState);
        if (c21111217chLIZ6 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftTopPanelState);
            InterfaceC21118517ds<GiftTopPanelViewState, Integer> componentHeight = ((GiftTopPanelViewState) c21111217chLIZ6.LIZ).getComponentHeight();
            Object objLIZ6 = c21111217chLIZ6.LIZJ.LIZ(componentHeight);
            if (objLIZ6 != null) {
                c21111217chLIZ6.LIZIZ.LIZ.invoke(componentHeight);
                int iIntValue3 = ((Number) objLIZ6).intValue();
                if (this.LJIILIIL && C1646760sqV.LIZLLL()) {
                    this.LJIILJJIL = iIntValue3 != 0;
                    int height4 = this.LJJ.getHeight() + C1621630sBy.LIZJ(iIntValue3);
                    if (this.LJJ.getHeight() != 0) {
                        InterfaceC15980067j.LJJLIL.getClass();
                        InterfaceC1639350seY interfaceC1639350seY2 = (InterfaceC1639350seY) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1639350seY.class);
                        if (interfaceC1639350seY2 != null) {
                            interfaceC1639350seY2.W10(DialogStatus.DIALOG_OPEN, height4);
                        }
                    }
                }
            }
        }
        InterfaceC21118617dt<GiftPanelState, GiftDynamicPanelState> giftDynamicPanelState = state.getGiftDynamicPanelState();
        C21111217ch c21111217chLIZ7 = c21111217ch.LIZ(giftDynamicPanelState);
        if (c21111217chLIZ7 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftDynamicPanelState);
            InterfaceC21118517ds<GiftDynamicPanelState, Boolean> needHideOperation = ((GiftDynamicPanelState) c21111217chLIZ7.LIZ).getNeedHideOperation();
            Object objLIZ7 = c21111217chLIZ7.LIZJ.LIZ(needHideOperation);
            if (objLIZ7 != null) {
                c21111217chLIZ7.LIZIZ.LIZ.invoke(needHideOperation);
                if (((Boolean) objLIZ7).booleanValue()) {
                    ViewGroup viewGroup = this.LJJJJI;
                    if (viewGroup != null) {
                        UtilityKotlinExtentionsKt.LJIJI(viewGroup);
                    }
                } else {
                    ViewGroup viewGroup2 = this.LJJJJI;
                    if (viewGroup2 != null) {
                        UtilityKotlinExtentionsKt.LJIL(viewGroup2);
                    }
                }
            }
        }
        InterfaceC21118617dt<GiftPanelState, GiftSearchViewState> searchViewState = state.getSearchViewState();
        C21111217ch c21111217chLIZ8 = c21111217ch.LIZ(searchViewState);
        if (c21111217chLIZ8 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(searchViewState);
            InterfaceC21118517ds<GiftSearchViewState, Boolean> show = ((GiftSearchViewState) c21111217chLIZ8.LIZ).getShow();
            Object objLIZ8 = c21111217chLIZ8.LIZJ.LIZ(show);
            if (objLIZ8 != null) {
                c21111217chLIZ8.LIZIZ.LIZ.invoke(show);
                boolean zBooleanValue2 = ((Boolean) objLIZ8).booleanValue();
                if (C1646760sqV.LIZIZ()) {
                    C1647850ssG c1647850ssG = (C1647850ssG) this.LJIIL.get("cmd_gift_dialog_switch");
                    if (c1647850ssG == null || (height = c1647850ssG.LIZ) <= 0) {
                        height = this.LJJ.getHeight();
                    }
                    boolean z = !zBooleanValue2 ? (frameLayout = this.LJJIIJ) == null || frameLayout.getVisibility() != 0 : (frameLayout4 = this.LJJIIJ) != null && frameLayout4.getVisibility() == 0;
                    if (zBooleanValue2) {
                        iLIZ = height + ((int) C1641050shI.LIZ(97));
                        if (C1646760sqV.LIZIZ() && ((frameLayout3 = this.LJJIIJ) == null || frameLayout3.getVisibility() != 0)) {
                            if (C1646760sqV.LIZLLL()) {
                                if (C1646760sqV.LIZ()) {
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    this.LJJIJIL = animatorSet;
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C1641050shI.LIZ(383), C1641050shI.LIZ(480));
                                    if (valueAnimatorOfFloat != null) {
                                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 9));
                                    } else {
                                        valueAnimatorOfFloat = null;
                                    }
                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJIJI(), "alpha", 1.0f, 0.0f);
                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJIJJLI, "alpha", 1.0f, 0.0f);
                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJJJI, "alpha", 1.0f, 0.0f);
                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LJJIIJ, "alpha", 0.0f, 1.0f);
                                    animatorSet.setDuration(300L);
                                    animatorSet.setInterpolator(new C1628140sMT());
                                    animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.17bt
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationRepeat(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            FrameLayout frameLayout5 = this.a.LJJIIJ;
                                            if (frameLayout5 != null) {
                                                frameLayout5.setVisibility(0);
                                            }
                                            View view4 = this.a.LJJIIJZLJL;
                                            if (view4 != null) {
                                                view4.setVisibility(0);
                                            }
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            ViewGroup viewGroupLJIJI = this.a.LJIJI();
                                            if (viewGroupLJIJI != null) {
                                                viewGroupLJIJI.setVisibility(8);
                                            }
                                            ViewGroup viewGroup3 = this.a.LJIJJLI;
                                            if (viewGroup3 != null) {
                                                viewGroup3.setVisibility(4);
                                            }
                                            ViewGroup viewGroup4 = this.a.LJJJI;
                                            if (viewGroup4 != null) {
                                                viewGroup4.setVisibility(8);
                                            }
                                            ViewGroup viewGroup5 = this.a.LJJJI;
                                            if (viewGroup5 != null) {
                                                viewGroup5.setAlpha(1.0f);
                                            }
                                            this.a.LJJJI.setTranslationY(0.0f);
                                        }
                                    });
                                    animatorSet.start();
                                } else {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    this.LJJIJIL = animatorSet2;
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(C1641050shI.LIZ(383), C1641050shI.LIZ(480));
                                    if (valueAnimatorOfFloat2 != null) {
                                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS213S0100000_29(this, 16));
                                    } else {
                                        valueAnimatorOfFloat2 = null;
                                    }
                                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.LJJIII, "alpha", 1.0f, 0.0f);
                                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(LJIJJ(), "alpha", 1.0f, 0.0f);
                                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(LJIJI(), "alpha", 1.0f, 0.0f);
                                    ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.LJIJJLI, "alpha", 1.0f, 0.0f);
                                    ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.LJJII, "alpha", 1.0f, 0.0f);
                                    ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.LJJIIJ, "alpha", 0.0f, 1.0f);
                                    animatorSet2.setDuration(300L);
                                    animatorSet2.setInterpolator(new C1628140sMT());
                                    animatorSet2.playTogether(valueAnimatorOfFloat2, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat10);
                                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.17bl
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationRepeat(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            FrameLayout frameLayout5 = this.a.LJJIIJ;
                                            if (frameLayout5 != null) {
                                                frameLayout5.setVisibility(0);
                                            }
                                            View view4 = this.a.LJJIIJZLJL;
                                            if (view4 != null) {
                                                view4.setVisibility(0);
                                            }
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator p0) {
                                            ConstraintLayout.LayoutParams layoutParams;
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            FrameLayout frameLayout5 = this.a.LJJIII;
                                            if (frameLayout5 != null) {
                                                frameLayout5.setVisibility(8);
                                            }
                                            ViewGroup viewGroupLJIJJ = this.a.LJIJJ();
                                            if (viewGroupLJIJJ != null) {
                                                viewGroupLJIJJ.setVisibility(8);
                                            }
                                            ViewGroup viewGroupLJIJI = this.a.LJIJI();
                                            if (viewGroupLJIJI != null) {
                                                viewGroupLJIJI.setVisibility(8);
                                            }
                                            ViewGroup viewGroup3 = this.a.LJIJJLI;
                                            if (viewGroup3 != null) {
                                                viewGroup3.setVisibility(8);
                                            }
                                            ViewGroup viewGroup4 = this.a.LJJII;
                                            if (viewGroup4 != null) {
                                                viewGroup4.setVisibility(8);
                                            }
                                            ViewGroup viewGroupLJIJJ2 = this.a.LJIJJ();
                                            if (viewGroupLJIJJ2 != null) {
                                                viewGroupLJIJJ2.setAlpha(1.0f);
                                            }
                                            ViewGroup viewGroupLJIJJ3 = this.a.LJIJJ();
                                            if (viewGroupLJIJJ3 != null) {
                                                viewGroupLJIJJ3.setTranslationY(0.0f);
                                            }
                                            ViewGroup viewGroupLJIJJ4 = this.a.LJIJJ();
                                            ViewGroup.LayoutParams layoutParams2 = null;
                                            if (viewGroupLJIJJ4 != null) {
                                                layoutParams2 = viewGroupLJIJJ4.getLayoutParams();
                                            }
                                            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                                                GiftMVIPanelView giftMVIPanelView = this.a;
                                                layoutParams.topToBottom = -1;
                                                layoutParams.topToTop = giftMVIPanelView.LJJ.getId();
                                                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) C1641050shI.LIZ(52);
                                                ViewGroup viewGroupLJIJJ5 = giftMVIPanelView.LJIJJ();
                                                if (viewGroupLJIJJ5 != null) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJIJJ5, layoutParams);
                                                }
                                                ViewGroup viewGroupLJIJJ6 = giftMVIPanelView.LJIJJ();
                                                if (viewGroupLJIJJ6 != null) {
                                                    viewGroupLJIJJ6.requestLayout();
                                                }
                                            }
                                            this.a.LJJIJIIJI = false;
                                        }
                                    });
                                    animatorSet2.start();
                                }
                            } else if (C1646760sqV.LIZ()) {
                                AnimatorSet animatorSet3 = new AnimatorSet();
                                this.LJJIJIL = animatorSet3;
                                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(C1641050shI.LIZ(383), C1641050shI.LIZ(480));
                                if (valueAnimatorOfFloat3 != null) {
                                    valueAnimatorOfFloat3.addUpdateListener(new AUListenerS213S0100000_29(this, 11));
                                } else {
                                    valueAnimatorOfFloat3 = null;
                                }
                                ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(LJIJI(), "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(this.LJIJJLI, "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(this.LJIL, "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(LJIJ(), "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat15 = ObjectAnimator.ofFloat(this.LJJJI, "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat16 = !C1646440spz.LJIIJ().LJ() ? ObjectAnimator.ofFloat(this.LJJIFFI, "alpha", 1.0f, 0.0f) : null;
                                ObjectAnimator objectAnimatorOfFloat17 = ObjectAnimator.ofFloat(this.LJJIIJ, "alpha", 0.0f, 1.0f);
                                animatorSet3.setDuration(300L);
                                animatorSet3.setInterpolator(new C1628140sMT());
                                if (!C1646440spz.LJIIJ().LJ()) {
                                    animatorSet3.playTogether(valueAnimatorOfFloat3, objectAnimatorOfFloat11, objectAnimatorOfFloat12, objectAnimatorOfFloat13, objectAnimatorOfFloat14, objectAnimatorOfFloat15, objectAnimatorOfFloat16, objectAnimatorOfFloat17);
                                } else {
                                    animatorSet3.playTogether(valueAnimatorOfFloat3, objectAnimatorOfFloat11, objectAnimatorOfFloat12, objectAnimatorOfFloat13, objectAnimatorOfFloat14, objectAnimatorOfFloat15, objectAnimatorOfFloat17);
                                }
                                TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.17bp
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        FrameLayout frameLayout5 = this.a.LJJIIJ;
                                        if (frameLayout5 != null) {
                                            frameLayout5.setVisibility(0);
                                        }
                                        View view4 = this.a.LJJIIJZLJL;
                                        if (view4 != null) {
                                            view4.setVisibility(0);
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator p0) {
                                        FrameLayout frameLayout5;
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        ViewGroup viewGroupLJIJI = this.a.LJIJI();
                                        if (viewGroupLJIJI != null) {
                                            viewGroupLJIJI.setVisibility(8);
                                        }
                                        ViewGroup viewGroup3 = this.a.LJIJJLI;
                                        if (viewGroup3 != null) {
                                            viewGroup3.setVisibility(4);
                                        }
                                        FrameLayout frameLayout6 = this.a.LJIL;
                                        if (frameLayout6 != null) {
                                            frameLayout6.setVisibility(8);
                                        }
                                        ViewGroup viewGroupLJIJ = this.a.LJIJ();
                                        if (viewGroupLJIJ != null) {
                                            viewGroupLJIJ.setVisibility(8);
                                        }
                                        ViewGroup viewGroup4 = this.a.LJJJI;
                                        if (viewGroup4 != null) {
                                            viewGroup4.setVisibility(8);
                                        }
                                        if (!C1646440spz.LJIIJ().LJ() && (frameLayout5 = this.a.LJJIFFI) != null) {
                                            frameLayout5.setVisibility(8);
                                        }
                                        ViewGroup viewGroup5 = this.a.LJJJI;
                                        if (viewGroup5 != null) {
                                            viewGroup5.setAlpha(1.0f);
                                        }
                                        ViewGroup viewGroup6 = this.a.LJJJI;
                                        if (viewGroup6 != null) {
                                            viewGroup6.setTranslationY(C1641050shI.LIZ(52));
                                        }
                                        this.a.LJJIJIIJIL = false;
                                    }
                                });
                                animatorSet3.start();
                            } else {
                                AnimatorSet animatorSet4 = new AnimatorSet();
                                this.LJJIJIL = animatorSet4;
                                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(C1641050shI.LIZ(383), C1641050shI.LIZ(480));
                                if (valueAnimatorOfFloat4 != null) {
                                    valueAnimatorOfFloat4.addUpdateListener(new AUListenerS213S0100000_29(this, 10));
                                } else {
                                    valueAnimatorOfFloat4 = null;
                                }
                                ObjectAnimator objectAnimatorOfFloat18 = ObjectAnimator.ofFloat(this.LJJIII, "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat19 = ObjectAnimator.ofFloat(LJIJI(), "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat20 = ObjectAnimator.ofFloat(this.LJIJJLI, "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat21 = ObjectAnimator.ofFloat(this.LJIL, "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat22 = ObjectAnimator.ofFloat(LJIJJ(), "alpha", 1.0f, 0.0f);
                                ObjectAnimator objectAnimatorOfFloat23 = ObjectAnimator.ofFloat(this.LJJIIJ, "alpha", 0.0f, 1.0f);
                                animatorSet4.setDuration(300L);
                                animatorSet4.setInterpolator(new C1628140sMT());
                                animatorSet4.playTogether(valueAnimatorOfFloat4, objectAnimatorOfFloat18, objectAnimatorOfFloat19, objectAnimatorOfFloat20, objectAnimatorOfFloat21, objectAnimatorOfFloat22, objectAnimatorOfFloat23);
                                TimonTransmit.android_animation_Animator_addListener(animatorSet4, new Animator.AnimatorListener() { // from class: X.17bn
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        FrameLayout frameLayout5 = this.a.LJJIIJ;
                                        if (frameLayout5 != null) {
                                            frameLayout5.setVisibility(0);
                                        }
                                        View view4 = this.a.LJJIIJZLJL;
                                        if (view4 != null) {
                                            view4.setVisibility(0);
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator p0) {
                                        ViewGroup.MarginLayoutParams marginLayoutParams;
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        FrameLayout frameLayout5 = this.a.LJJIII;
                                        if (frameLayout5 != null) {
                                            frameLayout5.setVisibility(8);
                                        }
                                        ViewGroup viewGroupLJIJI = this.a.LJIJI();
                                        if (viewGroupLJIJI != null) {
                                            viewGroupLJIJI.setVisibility(8);
                                        }
                                        ViewGroup viewGroup3 = this.a.LJIJJLI;
                                        if (viewGroup3 != null) {
                                            viewGroup3.setVisibility(8);
                                        }
                                        FrameLayout frameLayout6 = this.a.LJIL;
                                        if (frameLayout6 != null) {
                                            frameLayout6.setVisibility(8);
                                        }
                                        ViewGroup viewGroupLJIJJ = this.a.LJIJJ();
                                        if (viewGroupLJIJJ != null) {
                                            viewGroupLJIJJ.setVisibility(8);
                                        }
                                        ViewGroup viewGroupLJIJJ2 = this.a.LJIJJ();
                                        if (viewGroupLJIJJ2 != null) {
                                            viewGroupLJIJJ2.setAlpha(1.0f);
                                        }
                                        ViewGroup viewGroupLJIJJ3 = this.a.LJIJJ();
                                        ViewGroup.LayoutParams layoutParams = null;
                                        if (viewGroupLJIJJ3 != null) {
                                            layoutParams = viewGroupLJIJJ3.getLayoutParams();
                                        }
                                        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                            GiftMVIPanelView giftMVIPanelView = this.a;
                                            marginLayoutParams.topMargin = (int) C1641050shI.LIZ(52);
                                            ViewGroup viewGroupLJIJJ4 = giftMVIPanelView.LJIJJ();
                                            if (viewGroupLJIJJ4 != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJIJJ4, marginLayoutParams);
                                            }
                                            ViewGroup viewGroupLJIJJ5 = giftMVIPanelView.LJIJJ();
                                            if (viewGroupLJIJJ5 != null) {
                                                viewGroupLJIJJ5.requestLayout();
                                            }
                                        }
                                        this.a.LJJIJIIJI = false;
                                    }
                                });
                                animatorSet4.start();
                            }
                        }
                    } else {
                        iLIZ = height - ((int) C1641050shI.LIZ(97));
                        if (C1646760sqV.LIZIZ() && (frameLayout2 = this.LJJIIJ) != null && frameLayout2.getVisibility() == 0) {
                            if (C1646760sqV.LIZLLL()) {
                                if (C1646760sqV.LIZ()) {
                                    AnimatorSet animatorSet5 = new AnimatorSet();
                                    this.LJJIJL = animatorSet5;
                                    ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(C1641050shI.LIZ(480), C1641050shI.LIZ(383));
                                    if (valueAnimatorOfFloat5 != null) {
                                        valueAnimatorOfFloat5.addUpdateListener(new AUListenerS213S0100000_29(this, 13));
                                    } else {
                                        valueAnimatorOfFloat5 = null;
                                    }
                                    ObjectAnimator objectAnimatorOfFloat24 = ObjectAnimator.ofFloat(LJIJI(), "alpha", 0.0f, 1.0f);
                                    ObjectAnimator objectAnimatorOfFloat25 = ObjectAnimator.ofFloat(this.LJIJJLI, "alpha", 0.0f, 1.0f);
                                    ObjectAnimator objectAnimatorOfFloat26 = ObjectAnimator.ofFloat(this.LJJJI, "alpha", 0.0f, 1.0f);
                                    ObjectAnimator objectAnimatorOfFloat27 = ObjectAnimator.ofFloat(this.LJJIIJ, "alpha", 1.0f, 0.0f);
                                    animatorSet5.setDuration(300L);
                                    animatorSet5.setInterpolator(new C1628140sMT());
                                    animatorSet5.playTogether(valueAnimatorOfFloat5, objectAnimatorOfFloat24, objectAnimatorOfFloat25, objectAnimatorOfFloat26, objectAnimatorOfFloat27);
                                    TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.17bs
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationRepeat(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            FrameLayout frameLayout5 = this.a.LJJIIJ;
                                            if (frameLayout5 != null) {
                                                frameLayout5.setVisibility(8);
                                            }
                                            View view4 = this.a.LJJIIJZLJL;
                                            if (view4 != null) {
                                                view4.setVisibility(8);
                                            }
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator p0) {
                                            float fLIZ;
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            ViewGroup viewGroupLJIJI = this.a.LJIJI();
                                            if (viewGroupLJIJI != null) {
                                                viewGroupLJIJI.setVisibility(0);
                                            }
                                            ViewGroup viewGroup3 = this.a.LJIJJLI;
                                            if (viewGroup3 != null) {
                                                viewGroup3.setVisibility(0);
                                            }
                                            ViewGroup viewGroup4 = this.a.LJJJI;
                                            if (viewGroup4 != null) {
                                                viewGroup4.setVisibility(0);
                                            }
                                            GiftMVIPanelView giftMVIPanelView = this.a;
                                            ViewGroup viewGroup5 = giftMVIPanelView.LJJJI;
                                            if (viewGroup5 != null) {
                                                if (giftMVIPanelView.LJJIII.getVisibility() == 0) {
                                                    fLIZ = C1641050shI.LIZ(36);
                                                } else {
                                                    fLIZ = C1641050shI.LIZ(0);
                                                }
                                                viewGroup5.setTranslationY(fLIZ);
                                            }
                                        }
                                    });
                                    animatorSet5.start();
                                } else {
                                    AnimatorSet animatorSet6 = new AnimatorSet();
                                    this.LJJIJL = animatorSet6;
                                    ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(C1641050shI.LIZ(480), C1641050shI.LIZ(383));
                                    if (valueAnimatorOfFloat6 != null) {
                                        valueAnimatorOfFloat6.addUpdateListener(new AUListenerS213S0100000_29(this, 12));
                                    } else {
                                        valueAnimatorOfFloat6 = null;
                                    }
                                    ObjectAnimator objectAnimatorOfFloat28 = ObjectAnimator.ofFloat(this.LJJIII, "alpha", 0.0f, 1.0f);
                                    ObjectAnimator objectAnimatorOfFloat29 = ObjectAnimator.ofFloat(LJIJJ(), "alpha", 0.0f, 1.0f);
                                    ObjectAnimator objectAnimatorOfFloat30 = ObjectAnimator.ofFloat(LJIJI(), "alpha", 0.0f, 1.0f);
                                    ObjectAnimator objectAnimatorOfFloat31 = ObjectAnimator.ofFloat(this.LJIJJLI, "alpha", 0.0f, 1.0f);
                                    ObjectAnimator objectAnimatorOfFloat32 = ObjectAnimator.ofFloat(this.LJJII, "alpha", 0.0f, 1.0f);
                                    ObjectAnimator objectAnimatorOfFloat33 = ObjectAnimator.ofFloat(this.LJJIIJ, "alpha", 1.0f, 0.0f);
                                    animatorSet6.setDuration(300L);
                                    animatorSet6.setInterpolator(new C1628140sMT());
                                    animatorSet6.playTogether(valueAnimatorOfFloat6, objectAnimatorOfFloat28, objectAnimatorOfFloat29, objectAnimatorOfFloat30, objectAnimatorOfFloat31, objectAnimatorOfFloat32, objectAnimatorOfFloat33);
                                    TimonTransmit.android_animation_Animator_addListener(animatorSet6, new Animator.AnimatorListener() { // from class: X.17bm
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationRepeat(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator p0) {
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            FrameLayout frameLayout5 = this.a.LJJIIJ;
                                            if (frameLayout5 != null) {
                                                frameLayout5.setVisibility(8);
                                            }
                                            View view4 = this.a.LJJIIJZLJL;
                                            if (view4 != null) {
                                                view4.setVisibility(8);
                                            }
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator p0) {
                                            ConstraintLayout.LayoutParams layoutParams;
                                            Intrinsics.checkNotNullParameter(p0, "p0");
                                            FrameLayout frameLayout5 = this.a.LJJIII;
                                            if (frameLayout5 != null) {
                                                frameLayout5.setVisibility(0);
                                            }
                                            ViewGroup viewGroupLJIJJ = this.a.LJIJJ();
                                            if (viewGroupLJIJJ != null) {
                                                viewGroupLJIJJ.setVisibility(0);
                                            }
                                            ViewGroup viewGroupLJIJI = this.a.LJIJI();
                                            if (viewGroupLJIJI != null) {
                                                viewGroupLJIJI.setVisibility(0);
                                            }
                                            ViewGroup viewGroup3 = this.a.LJIJJLI;
                                            if (viewGroup3 != null) {
                                                viewGroup3.setVisibility(0);
                                            }
                                            ViewGroup viewGroup4 = this.a.LJJII;
                                            if (viewGroup4 != null) {
                                                viewGroup4.setVisibility(0);
                                            }
                                            ViewGroup viewGroupLJIJJ2 = this.a.LJIJJ();
                                            if (viewGroupLJIJJ2 != null) {
                                                viewGroupLJIJJ2.setAlpha(0.0f);
                                            }
                                            ViewGroup viewGroupLJIJJ3 = this.a.LJIJJ();
                                            if (viewGroupLJIJJ3 != null) {
                                                viewGroupLJIJJ3.setTranslationY(C1641050shI.LIZ(36));
                                            }
                                            ViewGroup viewGroupLJIJJ4 = this.a.LJIJJ();
                                            ViewGroup.LayoutParams layoutParams2 = null;
                                            if (viewGroupLJIJJ4 != null) {
                                                layoutParams2 = viewGroupLJIJJ4.getLayoutParams();
                                            }
                                            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                                                GiftMVIPanelView giftMVIPanelView = this.a;
                                                layoutParams.topToBottom = giftMVIPanelView.LJIJJLI.getId();
                                                layoutParams.topToTop = -1;
                                                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                                                ViewGroup viewGroupLJIJJ5 = giftMVIPanelView.LJIJJ();
                                                if (viewGroupLJIJJ5 != null) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJIJJ5, layoutParams);
                                                }
                                                ViewGroup viewGroupLJIJJ6 = giftMVIPanelView.LJIJJ();
                                                if (viewGroupLJIJJ6 != null) {
                                                    viewGroupLJIJJ6.requestLayout();
                                                }
                                            }
                                        }
                                    });
                                    animatorSet6.start();
                                }
                            } else if (C1646760sqV.LIZ()) {
                                AnimatorSet animatorSet7 = new AnimatorSet();
                                this.LJJIJIL = animatorSet7;
                                ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(C1641050shI.LIZ(480), C1641050shI.LIZ(383));
                                if (valueAnimatorOfFloat7 != null) {
                                    valueAnimatorOfFloat7.addUpdateListener(new AUListenerS213S0100000_29(this, 15));
                                } else {
                                    valueAnimatorOfFloat7 = null;
                                }
                                ObjectAnimator objectAnimatorOfFloat34 = ObjectAnimator.ofFloat(LJIJI(), "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat35 = ObjectAnimator.ofFloat(this.LJIJJLI, "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat36 = ObjectAnimator.ofFloat(this.LJIL, "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat37 = ObjectAnimator.ofFloat(LJIJ(), "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat38 = ObjectAnimator.ofFloat(this.LJJJI, "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat39 = !C1646440spz.LJIIJ().LJ() ? ObjectAnimator.ofFloat(this.LJJIFFI, "alpha", 0.0f, 1.0f) : null;
                                ObjectAnimator objectAnimatorOfFloat40 = ObjectAnimator.ofFloat(this.LJJIIJ, "alpha", 1.0f, 0.0f);
                                animatorSet7.setDuration(300L);
                                animatorSet7.setInterpolator(new C1628140sMT());
                                if (!C1646440spz.LJIIJ().LJ()) {
                                    animatorSet7.playTogether(valueAnimatorOfFloat7, objectAnimatorOfFloat34, objectAnimatorOfFloat35, objectAnimatorOfFloat36, objectAnimatorOfFloat37, objectAnimatorOfFloat38, objectAnimatorOfFloat39, objectAnimatorOfFloat40);
                                } else {
                                    animatorSet7.playTogether(valueAnimatorOfFloat7, objectAnimatorOfFloat34, objectAnimatorOfFloat35, objectAnimatorOfFloat36, objectAnimatorOfFloat37, objectAnimatorOfFloat38, objectAnimatorOfFloat40);
                                }
                                TimonTransmit.android_animation_Animator_addListener(animatorSet7, new Animator.AnimatorListener() { // from class: X.17bq
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        FrameLayout frameLayout5 = this.a.LJJIIJ;
                                        if (frameLayout5 != null) {
                                            frameLayout5.setVisibility(8);
                                        }
                                        View view4 = this.a.LJJIIJZLJL;
                                        if (view4 != null) {
                                            view4.setVisibility(8);
                                        }
                                        ViewGroup viewGroup3 = this.a.LJJJI;
                                        if (viewGroup3 != null) {
                                            viewGroup3.setTranslationY(0.0f);
                                        }
                                        ViewGroup viewGroup4 = this.a.LJJJ;
                                        if (viewGroup4 != null) {
                                            viewGroup4.setTranslationY(0.0f);
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator p0) {
                                        FrameLayout frameLayout5;
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        ViewGroup viewGroupLJIJI = this.a.LJIJI();
                                        if (viewGroupLJIJI != null) {
                                            viewGroupLJIJI.setVisibility(0);
                                        }
                                        ViewGroup viewGroup3 = this.a.LJIJJLI;
                                        if (viewGroup3 != null) {
                                            viewGroup3.setVisibility(0);
                                        }
                                        FrameLayout frameLayout6 = this.a.LJIL;
                                        if (frameLayout6 != null) {
                                            frameLayout6.setVisibility(0);
                                        }
                                        ViewGroup viewGroupLJIJ = this.a.LJIJ();
                                        if (viewGroupLJIJ != null) {
                                            viewGroupLJIJ.setVisibility(0);
                                        }
                                        ViewGroup viewGroup4 = this.a.LJJJI;
                                        if (viewGroup4 != null) {
                                            viewGroup4.setVisibility(0);
                                        }
                                        if (!C1646440spz.LJIIJ().LJ() && (frameLayout5 = this.a.LJJIFFI) != null) {
                                            frameLayout5.setVisibility(0);
                                        }
                                    }
                                });
                                animatorSet7.start();
                            } else {
                                AnimatorSet animatorSet8 = new AnimatorSet();
                                this.LJJIJL = animatorSet8;
                                ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(C1641050shI.LIZ(480), C1641050shI.LIZ(383));
                                if (valueAnimatorOfFloat8 != null) {
                                    valueAnimatorOfFloat8.addUpdateListener(new AUListenerS213S0100000_29(this, 14));
                                } else {
                                    valueAnimatorOfFloat8 = null;
                                }
                                ObjectAnimator objectAnimatorOfFloat41 = ObjectAnimator.ofFloat(this.LJJIII, "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat42 = ObjectAnimator.ofFloat(LJIJI(), "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat43 = ObjectAnimator.ofFloat(this.LJIJJLI, "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat44 = ObjectAnimator.ofFloat(this.LJIL, "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat45 = ObjectAnimator.ofFloat(LJIJJ(), "alpha", 0.0f, 1.0f);
                                ObjectAnimator objectAnimatorOfFloat46 = ObjectAnimator.ofFloat(this.LJJIIJ, "alpha", 1.0f, 0.0f);
                                animatorSet8.setDuration(300L);
                                animatorSet8.setInterpolator(new C1628140sMT());
                                animatorSet8.playTogether(valueAnimatorOfFloat8, objectAnimatorOfFloat41, objectAnimatorOfFloat42, objectAnimatorOfFloat43, objectAnimatorOfFloat44, objectAnimatorOfFloat45, objectAnimatorOfFloat46);
                                TimonTransmit.android_animation_Animator_addListener(animatorSet8, new Animator.AnimatorListener() { // from class: X.17bo
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        FrameLayout frameLayout5 = this.a.LJJIIJ;
                                        if (frameLayout5 != null) {
                                            frameLayout5.setVisibility(8);
                                        }
                                        View view4 = this.a.LJJIIJZLJL;
                                        if (view4 != null) {
                                            view4.setVisibility(8);
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator p0) {
                                        ViewGroup.MarginLayoutParams marginLayoutParams;
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        FrameLayout frameLayout5 = this.a.LJJIII;
                                        if (frameLayout5 != null) {
                                            frameLayout5.setVisibility(0);
                                        }
                                        ViewGroup viewGroupLJIJI = this.a.LJIJI();
                                        if (viewGroupLJIJI != null) {
                                            viewGroupLJIJI.setVisibility(0);
                                        }
                                        ViewGroup viewGroup3 = this.a.LJIJJLI;
                                        if (viewGroup3 != null) {
                                            viewGroup3.setVisibility(0);
                                        }
                                        FrameLayout frameLayout6 = this.a.LJIL;
                                        if (frameLayout6 != null) {
                                            frameLayout6.setVisibility(0);
                                        }
                                        ViewGroup viewGroupLJIJJ = this.a.LJIJJ();
                                        if (viewGroupLJIJJ != null) {
                                            viewGroupLJIJJ.setVisibility(0);
                                        }
                                        ViewGroup viewGroupLJIJJ2 = this.a.LJIJJ();
                                        if (viewGroupLJIJJ2 != null) {
                                            viewGroupLJIJJ2.setAlpha(0.0f);
                                        }
                                        FrameLayout frameLayout7 = this.a.LJIIZILJ;
                                        if (frameLayout7 != null) {
                                            frameLayout7.setTranslationY(0.0f);
                                        }
                                        ViewGroup viewGroupLJIJJ3 = this.a.LJIJJ();
                                        ViewGroup.LayoutParams layoutParams = null;
                                        if (viewGroupLJIJJ3 != null) {
                                            layoutParams = viewGroupLJIJJ3.getLayoutParams();
                                        }
                                        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                            GiftMVIPanelView giftMVIPanelView = this.a;
                                            marginLayoutParams.topMargin = 0;
                                            ViewGroup viewGroupLJIJJ4 = giftMVIPanelView.LJIJJ();
                                            if (viewGroupLJIJJ4 != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJIJJ4, marginLayoutParams);
                                            }
                                            ViewGroup viewGroupLJIJJ5 = giftMVIPanelView.LJIJJ();
                                            if (viewGroupLJIJJ5 != null) {
                                                viewGroupLJIJJ5.requestLayout();
                                            }
                                        }
                                    }
                                });
                                animatorSet8.start();
                            }
                        }
                    }
                    if (z) {
                        this.LJIIL.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG(iLIZ, true));
                    }
                }
            }
        }
        dispatchDiff.invoke(c21111217ch);
    }

    public final ViewGroup LJIJ() {
        Object value = this.LJJJJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup LJIJI() {
        Object value = this.LJIJJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup LJIJJ() {
        return (ViewGroup) this.LJIJ.getValue();
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3;
        AnimatorSet animatorSet4;
        Animator animator = this.LJJIIZ;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.LJJIIZI;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.LJJIJ;
        if (animator3 != null) {
            animator3.cancel();
        }
        Animator animator4 = this.LJJIJIL;
        if (animator4 != null) {
            animator4.cancel();
        }
        Animator animator5 = this.LJJIJL;
        if (animator5 != null) {
            animator5.cancel();
        }
        Animator animator6 = this.LJJIJLIJ;
        if (animator6 != null) {
            animator6.cancel();
        }
        Animator animator7 = this.LJJIL;
        if (animator7 != null) {
            animator7.cancel();
        }
        Animator animator8 = this.LJJIJIL;
        if ((animator8 instanceof AnimatorSet) && (animatorSet4 = (AnimatorSet) animator8) != null) {
            LJIJJLI(animatorSet4);
        }
        Animator animator9 = this.LJJIJL;
        if ((animator9 instanceof AnimatorSet) && (animatorSet3 = (AnimatorSet) animator9) != null) {
            LJIJJLI(animatorSet3);
        }
        Animator animator10 = this.LJJIJLIJ;
        if ((animator10 instanceof AnimatorSet) && (animatorSet2 = (AnimatorSet) animator10) != null) {
            LJIJJLI(animatorSet2);
        }
        Animator animator11 = this.LJJIL;
        if ((animator11 instanceof AnimatorSet) && (animatorSet = (AnimatorSet) animator11) != null) {
            LJIJJLI(animatorSet);
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() throws Resources.NotFoundException {
        String string;
        PublicScreenEdgeTransparentView publicScreenEdgeTransparentView;
        GiftListEdgeTransparentView giftListEdgeTransparentView;
        final GiftListEdgeTransparentView giftListEdgeTransparentView2;
        if (GiftReceiverSwitchHelper.LIZ()) {
            C21100817b1.LIZ(this.LJIILL, C1621630sBy.LIZJ(48.0f));
        }
        if (C1646760sqV.LIZ()) {
            this.LJJII.setVisibility(8);
            if (C1641980sin.LJIIJ()) {
                this.LJIILLIIL.setVisibility(8);
            }
            if (C1646760sqV.LIZLLL()) {
                this.LJJIZ.setVisibility(0);
            } else {
                Object value = this.LJJJIL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((View) value).setVisibility(0);
                LJIJ().setVisibility(0);
            }
            this.LJJJJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIJJI, R.id.h2y);
        }
        Intrinsics.checkNotNull((Boolean) this.LJIIL.get("data_is_portrait", (String) Boolean.TRUE));
        if (!r0.booleanValue()) {
            this.LJJI.setVisibility(0);
            this.LJJ.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f062338));
            Object parent = this.LJJI.getParent();
            if (parent instanceof ViewGroup) {
                View view = (View) parent;
                view.setBackground(C1621630sBy.LJIIJJI(LJJJJJL));
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (!C1648180ssn.LIZ()) {
                    layoutParams.width = LJJJJJ;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILLIIL, new ACListenerS43S0100000_6(this, 245));
        FrameLayout frameLayout = this.LJIILLIIL;
        Resources resources = this.LJIIJ.getResources();
        if (resources != null) {
            string = resources.getString(R.string.__res_0x7f119966);
        } else {
            string = null;
        }
        LiveAccessibilityHelper.LIZIZ(frameLayout, string, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.LJJ.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.17br
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int height;
                int height2 = this.a.LJJ.getHeight();
                GiftMVIPanelView giftMVIPanelView = this.a;
                if (giftMVIPanelView.LJIILIIL) {
                    if (giftMVIPanelView.LJIILJJIL) {
                        height = C1621630sBy.LIZJ(28.0f);
                    } else {
                        height = 0;
                    }
                } else {
                    height = giftMVIPanelView.LJIILL.getHeight();
                }
                this.a.LJIIL.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG(height2 + height, true));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.LJJ.getViewTreeObserver(), this);
            }
        });
        if (C1646760sqV.LIZLLL()) {
            ViewGroup viewGroupLJIJI = LJIJI();
            if (viewGroupLJIJI instanceof GiftListEdgeTransparentView) {
                giftListEdgeTransparentView = (GiftListEdgeTransparentView) viewGroupLJIJI;
            } else {
                giftListEdgeTransparentView = null;
            }
            if (giftListEdgeTransparentView != null) {
                giftListEdgeTransparentView.j = new int[]{-1, -1, 0};
                giftListEdgeTransparentView.k = new float[]{0.0f, 0.2f, 1.0f};
                giftListEdgeTransparentView.l = C1621630sBy.LIZJ(60.0f);
                giftListEdgeTransparentView.invalidate();
                Paint paint = giftListEdgeTransparentView.i;
                if (paint != null) {
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, giftListEdgeTransparentView.l, giftListEdgeTransparentView.j, giftListEdgeTransparentView.k, Shader.TileMode.CLAMP));
                }
                giftListEdgeTransparentView.invalidate();
            }
            ViewGroup viewGroupLJIJI2 = LJIJI();
            if ((viewGroupLJIJI2 instanceof GiftListEdgeTransparentView) && (giftListEdgeTransparentView2 = (GiftListEdgeTransparentView) viewGroupLJIJI2) != null) {
                giftListEdgeTransparentView2.setTouchInterceptor(new InterfaceC834920WiN() { // from class: X.0WiM
                    @Override // X.InterfaceC834920WiN
                    public final boolean LIZIZ(MotionEvent ev) {
                        Intrinsics.checkNotNullParameter(ev, "ev");
                        if (ev.getAction() == 0 && ev.getY() < giftListEdgeTransparentView2.getTopDrawSize()) {
                            return true;
                        }
                        return false;
                    }
                });
                giftListEdgeTransparentView2.e = new int[]{-1, 0};
                giftListEdgeTransparentView2.f = new float[]{1.0f, 1.0f};
                float fLIZJ = C1621630sBy.LIZJ(58.0f);
                giftListEdgeTransparentView2.g = 0.0f;
                giftListEdgeTransparentView2.h = fLIZJ;
                giftListEdgeTransparentView2.invalidate();
                giftListEdgeTransparentView2.LIZ();
                giftListEdgeTransparentView2.invalidate();
                return;
            }
            return;
        }
        ViewGroup viewGroupLJIJI3 = LJIJI();
        if (!(viewGroupLJIJI3 instanceof PublicScreenEdgeTransparentView) || (publicScreenEdgeTransparentView = (PublicScreenEdgeTransparentView) viewGroupLJIJI3) == null) {
            return;
        }
        publicScreenEdgeTransparentView.i = new int[]{-1, -1, 0};
        publicScreenEdgeTransparentView.j = new float[]{0.0f, 0.2f, 1.0f};
        publicScreenEdgeTransparentView.LIZJ(C1621630sBy.LIZJ(60.0f), 0.0f, 2);
        publicScreenEdgeTransparentView.LIZLLL();
        publicScreenEdgeTransparentView.invalidate();
    }

    public static void LJIJJLI(AnimatorSet animatorSet) {
        Intrinsics.checkNotNullParameter(animatorSet, "<this>");
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        if (childAnimations != null) {
            Iterator<Animator> it = childAnimations.iterator();
            while (it.hasNext()) {
                Animator next = it.next();
                if (next != null) {
                    next.removeAllListeners();
                }
                if (next instanceof ValueAnimator) {
                    ((ValueAnimator) next).removeAllUpdateListeners();
                }
            }
        }
    }

    public final void LJIL(boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        AnimatorSet animatorSet = new AnimatorSet();
        this.LJJIIZ = animatorSet;
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJIJI(), "translationY", 0.0f, C1641050shI.LIZ(36));
            objectAnimatorOfFloat.setDuration(250L);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJIJI(), "translationY", C1641050shI.LIZ(36), 0.0f);
            objectAnimatorOfFloat.setDuration(350L);
        }
        if (C1646760sqV.LIZLLL()) {
            if (z) {
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJJJI, "translationY", 0.0f, C1641050shI.LIZ(36));
                objectAnimatorOfFloat2.setDuration(250L);
            } else {
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJJJI, "translationY", C1641050shI.LIZ(36), 0.0f);
                objectAnimatorOfFloat2.setDuration(350L);
            }
            animatorSet.play(objectAnimatorOfFloat2);
        }
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final boolean LJIIZILJ(InterfaceC1479650oUy e, Function1<? super InterfaceC1479650oUy, Boolean> dispatchEffect) {
        HSImageView hSImageView;
        IGiftPage iGiftPageLLZL;
        Animator animator;
        Animator animator2;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(dispatchEffect, "dispatchEffect");
        if (e instanceof ShowTopicView) {
            if (C1646760sqV.LJFF()) {
                ShowTopicView showTopicView = (ShowTopicView) e;
                if (showTopicView.getVisible() && this.LJJIII.getVisibility() != 0) {
                    this.LJJIII.setAlpha(0.0f);
                    this.LJJIII.setVisibility(0);
                    if (C1646760sqV.LIZ()) {
                        LJIL(true);
                    } else {
                        AnimatorSet animatorSet = new AnimatorSet();
                        this.LJJIIZ = animatorSet;
                        if (C1646760sqV.LIZLLL()) {
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJIJJ(), "translationY", 0.0f, C1641050shI.LIZ(36));
                            objectAnimatorOfFloat.setDuration(250L);
                            animatorSet.play(objectAnimatorOfFloat);
                        }
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(LJIJI(), "translationY", 0.0f, C1641050shI.LIZ(36));
                        objectAnimatorOfFloat2.setDuration(250L);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJJIII, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat3.setDuration(250L);
                        animatorSet.play(objectAnimatorOfFloat2);
                        animatorSet.play(objectAnimatorOfFloat3);
                        animatorSet.start();
                    }
                } else if (!showTopicView.getVisible() && this.LJJIII.getVisibility() == 0) {
                    if (C1646760sqV.LIZ()) {
                        this.LJJIII.setVisibility(8);
                        LJIL(false);
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.LJJIIZ = animatorSet2;
                        if (C1646760sqV.LIZLLL()) {
                            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(LJIJJ(), "translationY", C1641050shI.LIZ(36), 0.0f);
                            objectAnimatorOfFloat4.setDuration(250L);
                            animatorSet2.play(objectAnimatorOfFloat4);
                        }
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(LJIJI(), "translationY", C1641050shI.LIZ(36), 0.0f);
                        objectAnimatorOfFloat5.setDuration(300L);
                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.LJJIII, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat6.setDuration(300L);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat6, new Animator.AnimatorListener() { // from class: X.17bv
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                this.a.LJJIII.setVisibility(8);
                            }
                        });
                        animatorSet2.play(objectAnimatorOfFloat5);
                        animatorSet2.play(objectAnimatorOfFloat6);
                        animatorSet2.start();
                    }
                }
            }
        } else if (e instanceof GiftTopVisibleChanged) {
            if (C1646760sqV.LIZLLL() || ((GiftTopVisibleChanged) e).isSearch()) {
                GiftTopVisibleChanged giftTopVisibleChanged = (GiftTopVisibleChanged) e;
                if (giftTopVisibleChanged.getVisible() && !this.LJJIJIIJI) {
                    boolean zIsSearch = giftTopVisibleChanged.isSearch();
                    this.LJJIJIIJI = true;
                    Animator animator3 = this.LJJIJ;
                    if (animator3 != null && animator3.isRunning() && (animator2 = this.LJJIJ) != null) {
                        animator2.cancel();
                    }
                    if (zIsSearch) {
                        ViewGroup viewGroupLJIJJ = LJIJJ();
                        if (viewGroupLJIJJ != null) {
                            viewGroupLJIJJ.setVisibility(0);
                        }
                        FrameLayout frameLayout = this.LJIIZILJ;
                        if (frameLayout != null) {
                            frameLayout.setTranslationY(C1641050shI.LIZ(-58));
                        }
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.LJJIIZI = animatorSet3;
                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.LJIIZILJ, "translationY", C1641050shI.LIZ(-58), 0.0f);
                    objectAnimatorOfFloat7.setDuration(350L);
                    objectAnimatorOfFloat7.setInterpolator(new C1628140sMT());
                    objectAnimatorOfFloat7.addUpdateListener(new AUListenerS205S0100000_20(this, 11));
                    if (C1646760sqV.LIZLLL()) {
                        this.LJJJI.setVisibility(0);
                        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.LJJJ, "translationY", C1641050shI.LIZ(-59), 0.0f);
                        objectAnimatorOfFloat8.setDuration(350L);
                        animatorSet3.play(objectAnimatorOfFloat8);
                    }
                    animatorSet3.playTogether(objectAnimatorOfFloat7);
                    animatorSet3.start();
                } else if (!giftTopVisibleChanged.getVisible() && this.LJJIJIIJI) {
                    this.LJJIJIIJI = false;
                    Animator animator4 = this.LJJIIZI;
                    if (animator4 != null && animator4.isRunning() && (animator = this.LJJIIZI) != null) {
                        animator.cancel();
                    }
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.LJJIJ = animatorSet4;
                    ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.LJIIZILJ, "translationY", 0.0f, C1641050shI.LIZ(-58));
                    objectAnimatorOfFloat9.setDuration(350L);
                    objectAnimatorOfFloat9.setInterpolator(new C1628140sMT());
                    objectAnimatorOfFloat9.addUpdateListener(new AUListenerS205S0100000_20(this, 10));
                    if (C1646760sqV.LIZLLL()) {
                        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.LJJJ, "translationY", 0.0f, C1641050shI.LIZ(-59));
                        objectAnimatorOfFloat10.setDuration(350L);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat10, new Animator.AnimatorListener() { // from class: X.17bu
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator p0) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                this.a.LJJJI.setVisibility(8);
                            }
                        });
                        animatorSet4.play(objectAnimatorOfFloat10);
                    }
                    animatorSet4.playTogether(objectAnimatorOfFloat9);
                    animatorSet4.start();
                }
            }
        } else if (e instanceof ShowGroupView) {
            if (!C1646760sqV.LIZLLL() && C1646760sqV.LIZ()) {
                ShowGroupView showGroupView = (ShowGroupView) e;
                if (showGroupView.isSearch()) {
                    if (showGroupView.getVisible() && !this.LJJIJIIJIL) {
                        this.LJJIJIIJIL = true;
                        ViewGroup viewGroup = this.LJJJI;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(0);
                        }
                        ViewGroup viewGroup2 = this.LJJJ;
                        if (viewGroup2 != null) {
                            viewGroup2.setTranslationY(C1641050shI.LIZ(-49));
                        }
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        this.LJJIJLIJ = animatorSet5;
                        animatorSet5.playTogether(ObjectAnimator.ofFloat(this.LJJJ, "translationY", C1641050shI.LIZ(-49), 0.0f));
                        animatorSet5.setDuration(350L);
                        animatorSet5.setInterpolator(new C1628140sMT());
                        animatorSet5.start();
                    } else if (!showGroupView.getVisible() && this.LJJIJIIJIL) {
                        this.LJJIJIIJIL = false;
                        AnimatorSet animatorSet6 = new AnimatorSet();
                        this.LJJIL = animatorSet6;
                        animatorSet6.playTogether(ObjectAnimator.ofFloat(this.LJJJ, "translationY", 0.0f, C1641050shI.LIZ(-49)));
                        animatorSet6.setDuration(350L);
                        animatorSet6.setInterpolator(new C1628140sMT());
                        animatorSet6.start();
                    }
                }
            }
        } else if (e instanceof ShowOperation) {
            if (((ShowOperation) e).getVisible()) {
                ViewGroup viewGroup3 = this.LJJJJI;
                if (viewGroup3 != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewGroup3);
                }
            } else {
                ViewGroup viewGroup4 = this.LJJJJI;
                if (viewGroup4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewGroup4);
                }
            }
        } else if (e instanceof GiftTabChangeEffect) {
            View view = this.LJJ;
            if ((view instanceof HSImageView) && (hSImageView = (HSImageView) view) != null && (iGiftPageLLZL = ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).LLZL(((GiftTabChangeEffect) e).getTabType())) != null) {
                if (GiftUtilsKt.LJIIJ(iGiftPageLLZL)) {
                    ImageLoader.LIZJ(hSImageView, iGiftPageLLZL.getBackgroundImage());
                } else {
                    ImageLoader.LIZIZ(hSImageView, R.color.__res_0x7f062338);
                }
            }
        }
        return super.LJIIZILJ(e, dispatchEffect);
    }

    public GiftMVIPanelView(Context context, ViewGroup parentView, DataCenter dataCenter) {
        List listMutableListOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJIIJ = context;
        this.LJIIJJI = parentView;
        this.LJIIL = dataCenter;
        this.LJIILIIL = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.xpc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIILL = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.v8x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIILLIIL = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.v7d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIZILJ = frameLayout2;
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 65));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.jgf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        FrameLayout frameLayout3 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJIJI = frameLayout3;
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 64));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.u3y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIJJLI = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.vj6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        FrameLayout frameLayout4 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJIL = frameLayout4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.j1q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.jzt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._0x8_res_0x7f0aaf46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        FrameLayout frameLayout5 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.LJJIFFI = frameLayout5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._0sd_res_0x7f0aae5c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        ViewGroup viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.LJJII = viewGroup3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._02l_res_0x7f0aaff9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        FrameLayout frameLayout6 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.LJJIII = frameLayout6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.x2z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        FrameLayout frameLayout7 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        this.LJJIIJ = frameLayout7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.w9m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.LJJIIJZLJL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        this.LJJIJIIJI = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.gqw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        ViewGroup viewGroup4 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        this.LJJIZ = viewGroup4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.j_d_res_0x7f0a4585);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        ViewGroup viewGroup5 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        this.LJJJ = viewGroup5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.j_e_res_0x7f0a4586);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.LJJJI = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 58));
        this.LJJJIL = lazy;
        this.LJJJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 57));
        if (C1646760sqV.LIZLLL()) {
            if (C1646760sqV.LIZ()) {
                if (C1641980sin.LJIIJ()) {
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new GiftMVIListView(context, LJIJI(), parentView, new ALambdaS874S0100000_43(this, 59)), new GiftMVIDynamicPanel(context, viewGroup4));
                    if (C1646760sqV.LIZLLL()) {
                        listMutableListOf.add(new GiftMVIGroupView(context, viewGroup5, dataCenter));
                    }
                    if (C1646760sqV.LIZIZ()) {
                        listMutableListOf.add(new GiftMVISearchView(context, frameLayout7, parentView));
                    }
                    if (!C1646760sqV.LJ()) {
                        listMutableListOf.add(new GiftMVITabView(context, viewGroup2, dataCenter));
                    }
                    if (!C1646760sqV.LJ()) {
                        listMutableListOf.add(new GiftMVIReceiverView(context, viewGroup));
                    }
                } else {
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new GiftMVIReceiverView(context, viewGroup), new GiftMVIListView(context, LJIJI(), parentView, new ALambdaS874S0100000_43(this, 60)), new GiftMVIDynamicPanel(context, viewGroup4), new GiftMVITopPanel(context, frameLayout));
                    if (C1646760sqV.LIZLLL()) {
                        listMutableListOf.add(new GiftMVIGroupView(context, viewGroup5, dataCenter));
                    }
                    if (!C1646760sqV.LJ()) {
                        listMutableListOf.add(new GiftMVITabView(context, viewGroup2, dataCenter));
                    }
                }
            } else {
                listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new GiftMVIReceiverView(context, viewGroup), new GiftMVIListView(context, LJIJI(), parentView, new ALambdaS874S0100000_43(this, 61)), new GiftMVITabView(context, viewGroup2, dataCenter), new GiftMVITopView(context, frameLayout2, LJIJJ(), dataCenter), new GiftMVIUserInfoView(context, viewGroup3), new GiftMVITopPanel(context, frameLayout), new GiftMVITopicView(context, frameLayout6));
                if (C1646760sqV.LIZIZ()) {
                    listMutableListOf.add(new GiftMVISearchView(context, frameLayout7, parentView));
                }
            }
        } else if (C1646760sqV.LIZ()) {
            Object value = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new GiftMVIReceiverView(context, viewGroup), new GiftMVIListView(context, LJIJI(), parentView, new ALambdaS874S0100000_43(this, 62)), new GiftMVIRechargeView(context, frameLayout4, dataCenter), new GiftMVITabView(context, viewGroup2, dataCenter), new GiftMVIDynamicPanel(context, (ViewGroup) value), new GiftMVIDetailView(context, LJIJ(), dataCenter), new GiftMVIGroupView(context, viewGroup5, dataCenter));
            if (!C1646440spz.LJIIJ().LJ()) {
                listMutableListOf.add(new GiftMVITopExchangeView(context, frameLayout5, dataCenter));
            }
            if (C1646760sqV.LIZIZ()) {
                listMutableListOf.add(new GiftMVISearchView(context, frameLayout7, parentView));
            }
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new GiftMVIReceiverView(context, viewGroup), new GiftMVIListView(context, LJIJI(), parentView, new ALambdaS874S0100000_43(this, 63)), new GiftMVITabView(context, viewGroup2, dataCenter), new GiftMVIRechargeView(context, frameLayout4, dataCenter), new GiftMVITopView(context, frameLayout2, LJIJJ(), dataCenter), new GiftMVIMinorsNoticeView(context, frameLayout3, dataCenter), new GiftMVIDSNoticeView(context, frameLayout), new GiftMVITopExchangeView(context, frameLayout5, dataCenter), new GiftMVITopicView(context, frameLayout6));
            if (C1646760sqV.LIZIZ()) {
                listMutableListOf.add(new GiftMVISearchView(context, frameLayout7, parentView));
            }
        }
        this.LJJJJIZL = listMutableListOf;
    }
}
