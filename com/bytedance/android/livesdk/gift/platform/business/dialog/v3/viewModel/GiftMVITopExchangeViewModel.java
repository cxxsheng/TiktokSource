package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC21113517d4;
import X.C07VH;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopExchangeAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopExchangeViewState;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVITopExchangeViewModel extends AbstractC21113517d4<GiftPanelState, GiftTopExchangeViewState, GiftAction> implements C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public GiftMVITopExchangeViewModel() {
        new CompositeDisposable();
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftTopExchangeViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(87);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh interfaceC289520BGh) {
        GiftTopExchangeViewState state = (GiftTopExchangeViewState) mVIState;
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof GiftTopExchangeAction) {
            InterfaceC21118517ds<GiftTopExchangeViewState, Boolean> hideCashExchange = state.getHideCashExchange();
            GiftTopExchangeAction giftTopExchangeAction = (GiftTopExchangeAction) action;
            Boolean boolValueOf = Boolean.valueOf(giftTopExchangeAction.getHideCashExchange());
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(hideCashExchange, boolValueOf);
            C1651970syu.LJIIIZ(state.getHideCombineExchange(), Boolean.valueOf(giftTopExchangeAction.getHideCombineExchange()));
            C1651970syu.LJIIIZ(state.getGiftPanelType(), Integer.valueOf(giftTopExchangeAction.getGiftPanelType()));
        }
    }
}
