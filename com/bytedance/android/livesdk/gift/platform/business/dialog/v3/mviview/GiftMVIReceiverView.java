package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.AbstractC21106917c0;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C21234017wV;
import X.InterfaceC21107417c5;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.ReceiverViewScope;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverViewState;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVIReceiverView extends AbstractC21106917c0<GiftPanelState, GiftReceiverViewState, GiftAction> {
    public final Context LJIIJ;
    public final ViewGroup LJIIJJI;
    public final ReceiverViewScope LJIIL;
    public final Map<GiftReceiverViewState.Mode, BaseGiftMVIViewChildNode<GiftReceiverViewState, ?, ?>> LJIILIIL;
    public final Collection<InterfaceC21107417c5<GiftReceiverViewState, ?, ?>> LJIILJJIL;

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final Collection<InterfaceC21107417c5<GiftReceiverViewState, ?, ?>> LJIILL() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        ReceiverViewScope receiverViewScope = this.LJIIL;
        if (C21234017wV.LIZIZ(receiverViewScope) && receiverViewScope != null) {
            C21234017wV.LIZJ(receiverViewScope);
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(33);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    public GiftMVIReceiverView(Context currentContext, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIIJ = currentContext;
        this.LJIIJJI = containerView;
        ScopeManager.LIZ.getClass();
        ReceiverViewScope.__ScopeImpl __scopeimpl = new ReceiverViewScope.__ScopeImpl(ScopeManager.LJ);
        __scopeimpl.setContext(currentContext);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        this.LJIIL = __scopeimpl;
        this.LJIILIIL = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        ScopeManager.LJI(__scopeimpl, new ALambdaS516S0200000_43(this, (GiftMVIReceiverView) arrayList, (List<InterfaceC21107417c5<GiftReceiverViewState, ?, ?>>) 76));
        this.LJIILJJIL = arrayList;
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final void LJIILLIIL(C21111217ch c21111217ch, MVIState mVIState, Function1 dispatchDiff) {
        GiftReceiverViewState state = (GiftReceiverViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(dispatchDiff, "dispatchDiff");
        InterfaceC21118517ds<GiftReceiverViewState, GiftReceiverViewState.Mode> mode = state.getMode();
        Object objLIZ = c21111217ch.LIZJ.LIZ(mode);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(mode);
            for (Map.Entry entry : ((LinkedHashMap) this.LJIILIIL).entrySet()) {
                if (entry.getKey() == objLIZ) {
                    ((BaseGiftMVIViewChildNode) entry.getValue()).LJIILL(0);
                } else {
                    ((BaseGiftMVIViewChildNode) entry.getValue()).LJIILL(8);
                }
            }
        }
        dispatchDiff.invoke(c21111217ch);
    }
}
