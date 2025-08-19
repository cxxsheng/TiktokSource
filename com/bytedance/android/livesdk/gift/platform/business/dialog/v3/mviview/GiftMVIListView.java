package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.AbstractC21106917c0;
import X.C21108817cJ;
import X.C21108917cK;
import X.InterfaceC21107417c5;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVIListView extends AbstractC21106917c0<GiftPanelState, GiftListViewState, GiftAction> {
    public final ViewGroup LJIIJ;
    public final ViewGroup LJIIJJI;
    public final Function0<Boolean> LJIIL;
    public final Collection<InterfaceC21107417c5<GiftListViewState, ?, ?>> LJIILIIL;

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final Collection<InterfaceC21107417c5<GiftListViewState, ?, ?>> LJIILL() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(31);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    public GiftMVIListView(Context currentContext, ViewGroup containerView, ViewGroup parentView, Function0<Boolean> animationFun) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(animationFun, "animationFun");
        this.LJIIJ = containerView;
        this.LJIIJJI = parentView;
        this.LJIIL = animationFun;
        this.LJIILIIL = CollectionsKt__CollectionsJVMKt.listOf(new GiftMVIVerticalListView(currentContext, containerView, parentView, animationFun));
    }
}
