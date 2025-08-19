package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.AbstractC21106917c0;
import X.C21107917cA;
import X.C21108017cB;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC1479650oUy;
import X.InterfaceC21107417c5;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftViewPager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadResType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeViewPagerPosition;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeViewPagerPositionEffect;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ViewPagerPositionChanged;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS1027S0100000_43;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVIVerticalListView extends AbstractC21106917c0<GiftListViewState, GiftVerticalState, GiftAction> {
    public final Context LJIIJ;
    public final Function0<Boolean> LJIIJJI;
    public final Lazy LJIIL;
    public final GiftViewPager LJIILIIL;
    public final View LJIILJJIL;
    public final View LJIILL;
    public final Collection<InterfaceC21107417c5<GiftVerticalState, ?, ?>> LJIILLIIL;

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final Collection<InterfaceC21107417c5<GiftVerticalState, ?, ?>> LJIILL() {
        return this.LJIILLIIL;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        this.LJIILJJIL.setVisibility(8);
        this.LJIILL.setVisibility(8);
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftListViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(46);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJJI(C21108017cB<GiftVerticalState, GiftAction> c21108017cB) {
        Intrinsics.checkNotNullParameter(c21108017cB, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(47);
        ALambdaS1027S0100000_43 aLambdaS1027S0100000_43 = new ALambdaS1027S0100000_43(this, 12);
        GiftViewPager giftViewPager = this.LJIILIIL;
        ALambdaS927S0100000_43 aLambdaS927S0100000_43 = new ALambdaS927S0100000_43(this, 325);
        ((ArrayList) c21108017cB.LIZ).add(new C21107917cA(aFLambdaS458S0000000_43, aLambdaS1027S0100000_43, giftViewPager, aLambdaS927S0100000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final boolean LJIIZILJ(InterfaceC1479650oUy e, Function1<? super InterfaceC1479650oUy, Boolean> dispatchEffect) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(dispatchEffect, "dispatchEffect");
        if (e instanceof ChangeViewPagerPositionEffect) {
            ChangeViewPagerPositionEffect changeViewPagerPositionEffect = (ChangeViewPagerPositionEffect) e;
            this.LJIILIIL.setCurrentItem(changeViewPagerPositionEffect.getPagerPosition());
            LJIILJJIL(new ViewPagerPositionChanged(changeViewPagerPositionEffect.getPagerPosition()));
            return true;
        }
        dispatchEffect.invoke(e);
        return false;
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final void LJIILLIIL(C21111217ch c21111217ch, MVIState mVIState, Function1 dispatchDiff) throws Resources.NotFoundException {
        GiftVerticalState state = (GiftVerticalState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(dispatchDiff, "dispatchDiff");
        InterfaceC21118517ds<GiftVerticalState, Integer> currentPagePosition = state.getCurrentPagePosition();
        Object objLIZ = c21111217ch.LIZJ.LIZ(currentPagePosition);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(currentPagePosition);
            this.LJIILIIL.setCurrentItem(((Number) objLIZ).intValue());
        }
        dispatchDiff.invoke(c21111217ch);
    }

    public GiftMVIVerticalListView(Context context, ViewGroup containerView, ViewGroup parentView, Function0<Boolean> animationFun) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(animationFun, "animationFun");
        this.LJIIJ = context;
        this.LJIIJJI = animationFun;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS568S0200000_43(this, containerView, 26));
        this.LJIIL = lazy;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) value, R.id.j2d);
        GiftViewPager giftViewPager = (GiftViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNull(giftViewPager);
        giftViewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.17c6
            public boolean a;

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                if (this.a) {
                    this.b.LJIILJJIL(new ChangeViewPagerPosition(i));
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    if (i == 1) {
                        this.a = true;
                        int currentItem = this.b.LJIILIIL.getCurrentItem();
                        if (currentItem <= 1) {
                            HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map = GiftPreloadManager.LIZ;
                            GiftPreloadManager.LIZIZ(new C1649990svi(currentItem + 1, true));
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.a = false;
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.LJIILIIL = giftViewPager;
        Object value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) value2, R.id.mask_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Object value3 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) value3, R.id.qj__res_0x7f0a6df4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIILL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIILLIIL = CollectionsKt__CollectionsJVMKt.listOf(new GiftMVIComboView(context, parentView));
    }
}
