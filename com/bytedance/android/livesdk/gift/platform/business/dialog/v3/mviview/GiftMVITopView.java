package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.AbstractC21106917c0;
import X.C1621630sBy;
import X.C1641050shI;
import X.C1646760sqV;
import X.C21100817b1;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21234017wV;
import X.InterfaceC21107417c5;
import Y.ACListenerS43S0100000_6;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.TopViewScope;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVITopView extends AbstractC21106917c0<GiftPanelState, GiftTopViewState, GiftAction> {
    public final Context LJIIJ;
    public final ViewGroup LJIIJJI;
    public final ViewGroup LJIIL;
    public final DataCenter LJIILIIL;
    public final TopViewScope LJIILJJIL;
    public boolean LJIILL;
    public View LJIILLIIL;
    public View LJIIZILJ;
    public View LJIJ;
    public AnimatorSet LJIJI;
    public AnimatorSet LJIJJ;
    public ViewGroup LJIJJLI;
    public final Set<GiftTopViewState.Mode> LJIL;
    public View LJJ;
    public final Lazy LJJI;
    public final Map<GiftTopViewState.Mode, Pair<ViewGroup, BaseGiftMVIViewChildNode<GiftTopViewState, ?, ?>>> LJJIFFI;

    public final View LJIJ() {
        return (View) this.LJJI.getValue();
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final Collection<InterfaceC21107417c5<GiftTopViewState, ?, ?>> LJIILL() {
        ArrayList arrayList = new ArrayList();
        ScopeManager scopeManager = ScopeManager.LIZ;
        TopViewScope topViewScope = this.LJIILJJIL;
        ALambdaS516S0200000_43 aLambdaS516S0200000_43 = new ALambdaS516S0200000_43(this, (GiftMVITopView) arrayList, (List<InterfaceC21107417c5<GiftTopViewState, ?, ?>>) 77);
        scopeManager.getClass();
        ScopeManager.LJI(topViewScope, aLambdaS516S0200000_43);
        return arrayList;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        ArrayList<Animator> childAnimations;
        AnimatorSet animatorSet = this.LJIJJ;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.LJIJJ;
            if (animatorSet2 != null) {
                animatorSet2.end();
            }
            AnimatorSet animatorSet3 = this.LJIJJ;
            if (animatorSet3 != null && (childAnimations = animatorSet3.getChildAnimations()) != null) {
                Iterator<Animator> it = childAnimations.iterator();
                while (it.hasNext()) {
                    Animator next = it.next();
                    if (next instanceof ValueAnimator) {
                        next.removeAllListeners();
                    }
                }
            }
        }
        TopViewScope topViewScope = this.LJIILJJIL;
        if (C21234017wV.LIZIZ(topViewScope) && topViewScope != null) {
            C21234017wV.LIZJ(topViewScope);
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        LJIJ().setVisibility(0);
        this.LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.dw__res_0x7f0a1d7c);
        this.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id.dw_);
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJ(), R.id._0yc_res_0x7f0aaf4e);
        this.LJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIJJI, R.id._0yd_res_0x7f0aaf4f);
        if (C1646760sqV.LIZLLL()) {
            View viewLJIJ = LJIJ();
            if (viewLJIJ != null) {
                C21100817b1.LIZ(viewLJIJ, C1641050shI.LIZIZ(58));
            }
            View view = this.LJJ;
            if (view != null) {
                view.setVisibility(0);
            }
        }
        DataCenter dataCenter = this.LJIILIIL;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = (Boolean) dataCenter.get("data_is_portrait", (String) bool);
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            View view2 = this.LJIILLIIL;
            if (view2 != null) {
                view2.setBackground(null);
            }
            View view3 = this.LJIILLIIL;
            if (view3 != null) {
                view3.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f062338));
            }
            View view4 = this.LJIIZILJ;
            if (view4 != null) {
                view4.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086219));
            }
        }
        Boolean bool3 = (Boolean) this.LJIILIIL.get("data_is_portrait", (String) bool);
        if (bool3 != null) {
            zBooleanValue2 = bool3.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (zBooleanValue2) {
            View view5 = this.LJIIZILJ;
            if (view5 != null) {
                view5.setVisibility(8);
            }
        } else {
            View view6 = this.LJIIZILJ;
            if (view6 != null) {
                view6.setVisibility(0);
            }
        }
        View view7 = this.LJIILLIIL;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS43S0100000_6(this, 265));
        }
        View view8 = this.LJIILLIIL;
        if (view8 != null) {
            view8.setVisibility(8);
        }
        View view9 = this.LJIJ;
        if (view9 != null) {
            view9.setVisibility(8);
        }
        LiveAccessibilityHelper.LIZ(this.LJIILLIIL, C1621630sBy.LJJIII(R.string.__res_0x7f118dad));
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(43);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x027a  */
    @Override // com.bytedance.android.anya.BaseMVIComposableView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(X.C21111217ch r21, com.bytedance.android.anya.MVIState r22, kotlin.jvm.functions.Function1 r23) {
        /*
            Method dump skipped, instructions count: 1166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITopView.LJIILLIIL(X.17ch, com.bytedance.android.anya.MVIState, kotlin.jvm.functions.Function1):void");
    }

    public GiftMVITopView(Context currentContext, ViewGroup containerView, ViewGroup viewGroup, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJIIJ = currentContext;
        this.LJIIJJI = containerView;
        this.LJIIL = viewGroup;
        this.LJIILIIL = dataCenter;
        ScopeManager.LIZ.getClass();
        TopViewScope.__ScopeImpl __scopeimpl = new TopViewScope.__ScopeImpl(ScopeManager.LJ);
        __scopeimpl.setContext(currentContext);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        this.LJIILJJIL = __scopeimpl;
        this.LJIL = new LinkedHashSet();
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 67));
        this.LJJIFFI = new LinkedHashMap();
    }
}
