package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.C1486800ogV;
import X.C15979067i;
import X.C1638080scV;
import X.C1646450sq0;
import X.C1646770sqW;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C21236417wt;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.GiftComboView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ComboState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftComboState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnComboSingleClickStart;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnGiftComboCountDownFinish;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboBottomAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVISearchComboView extends BaseGiftMVIViewChildNode<GiftSearchViewState, GiftComboState, GiftAction> {
    public ComboBottomAnimationView LJIIL;
    public final GiftComboView LJIILIIL;
    public final Lazy LJIILJJIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d3815;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        this.LJIIL = (ComboBottomAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.d8z);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        ViewGroup viewGroup;
        View viewLJIIZILJ = LJIIZILJ();
        if ((viewLJIIZILJ instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJIIZILJ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftSearchViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(35);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVISearchComboView(Context context, ViewGroup containerView) {
        ViewGroup viewGroup;
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        GiftComboView giftComboView = new GiftComboView(context, null, 6);
        View viewLJIIZILJ = LJIIZILJ();
        if ((viewLJIIZILJ instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJIIZILJ) != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(-35);
            layoutParams.bottomMargin = UtilityKotlinExtentionsKt.LJIIJ(-95);
            viewGroup.addView(giftComboView, layoutParams);
        }
        this.LJIILIIL = giftComboView;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS568S0200000_43(context, this, 25));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        int i;
        int iLJIIJ;
        int iLJIIJ2;
        ComboBottomAnimationView comboBottomAnimationView;
        GiftComboState state = (GiftComboState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftComboState, Integer> comboNum = state.getComboNum();
        Object objLIZ = c21111217ch.LIZJ.LIZ(comboNum);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(comboNum);
            int iIntValue = ((Number) objLIZ).intValue();
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && interfaceC1642330sjM.LJJJJZI() && (comboBottomAnimationView = this.LJIIL) != null) {
                comboBottomAnimationView.LIZIZ(iIntValue);
            }
            UtilityKotlinExtentionsKt.LJIL(this.LJIILIIL);
            this.LJIILIIL.setComboCount(iIntValue);
            this.LJIILIIL.LIZIZ(0, 0, new Runnable() { // from class: X.17vo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILJJIL(new OnGiftComboCountDownFinish(true));
                }
            });
        }
        InterfaceC21118517ds<GiftComboState, Integer> positionX = state.getPositionX();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(positionX);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(positionX);
            int iIntValue2 = ((Number) objLIZ2).intValue();
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LJIIIIZZ, iArr);
            int iLJIIJ3 = iArr[0] + UtilityKotlinExtentionsKt.LJIIJ(35);
            ViewGroup.LayoutParams layoutParams = this.LJIILIIL.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                if (C1646770sqW.LIZJ()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LJIIIIZZ, new int[2]);
                    ((FrameLayout.LayoutParams) layoutParams).leftMargin = ((int) ((iIntValue2 - r1[0]) / C1646450sq0.LJIILL().LIZJ())) - UtilityKotlinExtentionsKt.LJIIJ(35);
                } else {
                    ((FrameLayout.LayoutParams) layoutParams).leftMargin = iIntValue2 - iLJIIJ3;
                }
            }
        }
        InterfaceC21118517ds<GiftComboState, Integer> positionY = state.getPositionY();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(positionY);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(positionY);
            int iIntValue3 = ((Number) objLIZ3).intValue();
            if (C1638080scV.LJ()) {
                int[] iArr2 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LJIIIIZZ, iArr2);
                i = iArr2[1];
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(95);
            } else {
                int[] iArr3 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LJIIIIZZ, iArr3);
                i = iArr3[1];
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(75);
            }
            int i2 = i + iLJIIJ;
            ViewGroup.LayoutParams layoutParams2 = this.LJIILIIL.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                if (C1646770sqW.LIZJ()) {
                    if (C1638080scV.LJ()) {
                        iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(95);
                    } else {
                        iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(75);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LJIIIIZZ, new int[2]);
                    ((FrameLayout.LayoutParams) layoutParams2).topMargin = ((int) ((iIntValue3 - r1[1]) / C1646450sq0.LJIILL().LIZJ())) - iLJIIJ2;
                } else {
                    ((FrameLayout.LayoutParams) layoutParams2).topMargin = iIntValue3 - i2;
                }
            }
        }
        InterfaceC21118517ds<GiftComboState, Boolean> interfaceC21118517dsIsSingleTap = state.isSingleTap();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(interfaceC21118517dsIsSingleTap);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21118517dsIsSingleTap);
            if (((Boolean) objLIZ4).booleanValue()) {
                this.LJIILIIL.LJI();
            } else {
                this.LJIILIIL.LJFF();
            }
        }
        InterfaceC21118517ds<GiftComboState, ComboState> comboStatus = state.getComboStatus();
        Object objLIZ5 = c21111217ch.LIZJ.LIZ(comboStatus);
        if (objLIZ5 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(comboStatus);
            int i3 = C21236417wt.LIZ[((ComboState) objLIZ5).ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return;
                    } else {
                        this.LJIILIIL.setVisibility(0);
                        return;
                    }
                }
                this.LJIILIIL.setVisibility(0);
                LJIILJJIL(new OnComboSingleClickStart(true));
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(this.LJIILIIL);
            this.LJIILIIL.LIZLLL();
        }
    }
}
