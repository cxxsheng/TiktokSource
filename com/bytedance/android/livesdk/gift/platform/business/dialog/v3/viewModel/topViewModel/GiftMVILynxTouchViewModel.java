package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC1652270szO;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C1644670sn8;
import X.C1647370srU;
import X.C1651190sxe;
import X.C1651860syj;
import X.C1651970syu;
import X.C1652290szQ;
import X.C1652520szn;
import X.C17PT;
import X.C20896016j5;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC1642330sjM;
import X.InterfaceC1644990sne;
import X.InterfaceC1702306eo;
import X.InterfaceC21102317bG;
import X.InterfaceC21107317c4;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftGroupCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.GiftBuffCardHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeMultiSendReceiver;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeReceiver;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftLynxGrowthTouchState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PayGradeChange;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.QueryUserHonorMap;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectGiftHonorData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTouchPositionsStr;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.updateLynxTopView;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVILynxTouchViewModel extends AbstractC21113517d4<GiftTopViewState, GiftLynxGrowthTouchState, GiftAction> implements InterfaceC21107317c4<GiftLynxGrowthTouchState, GiftAction>, InterfaceC1644990sne {
    public final C1647370srU u;
    public final InterfaceC1642330sjM v;
    public final C17PT w;
    public final GiftCardDataStore x;
    public final GiftGroupCardDataStore y;

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1702306eo<Set<InterfaceC1644990sne>> interfaceC1702306eoQl1;
        Set<InterfaceC1644990sne> value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoQl1 = giftContextLIZIZ.ql1()) != null && (value = interfaceC1702306eoQl1.getValue()) != null) {
            value.add(this);
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        InterfaceC1702306eo<Set<InterfaceC1644990sne>> interfaceC1702306eoQl1;
        Set<InterfaceC1644990sne> value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoQl1 = giftContextLIZIZ.ql1()) != null && (value = interfaceC1702306eoQl1.getValue()) != null) {
            value.remove(this);
        }
    }

    @Override // X.InterfaceC1644990sne
    public final void LIZIZ(C20896016j5 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LJJIIJZLJL(new updateLynxTopView());
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftLynxGrowthTouchState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(107);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJIL(C21102717bK<GiftLynxGrowthTouchState> c21102717bK, GiftLynxGrowthTouchState giftLynxGrowthTouchState) {
        C1651860syj iconModel;
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        boolean z = false;
        Object obj = 0;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZ(c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(156)), AFLambdaS402S0000000_43.get$arr$(157)).LIZ.invoke();
        if (interfaceC21117017dd != null) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj2 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj2 != null) {
                    obj = obj2;
                }
                if (i > ((Number) obj).intValue()) {
                    z = true;
                }
                C21102117bE c21102117bE = C21102117bE.LIZ;
                c21102117bE.getClass();
                InterfaceC21102317bG businessState = ((GiftVerticalState) objLIZJ).toBusinessState((AbstractC1652270szO) c21102117bE);
                if ((businessState instanceof GiftListBusinessState.GiftSelected) && (iconModel = ((GiftListBusinessState.GiftSelected) businessState).getIconModel()) != null) {
                    C1651970syu<STATE> c1651970syu = c21102717bK.LJI;
                    LJJIJL(c1651970syu, giftLynxGrowthTouchState, iconModel);
                }
                if (z) {
                    c21102717bK.LIZIZ();
                }
            } finally {
                c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
            }
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh interfaceC289520BGh) {
        GiftLynxGrowthTouchState state = (GiftLynxGrowthTouchState) mVIState;
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof UpdateTouchPositionsStr) {
            InterfaceC21118517ds<GiftLynxGrowthTouchState, String> touchPositionsStr = state.getTouchPositionsStr();
            String touchPositionsStr2 = ((UpdateTouchPositionsStr) action).getTouchPositionsStr();
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(touchPositionsStr, touchPositionsStr2);
            return;
        }
        if (action instanceof QueryUserHonorMap) {
            InterfaceC21118517ds<GiftLynxGrowthTouchState, Map<String, Object>> userHonorMap = state.getUserHonorMap();
            Map<String, Object> userHonorMap2 = ((QueryUserHonorMap) action).getUserHonorMap();
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(userHonorMap, userHonorMap2);
            return;
        }
        if (!(action instanceof PayGradeChange)) {
            return;
        }
        InterfaceC21118517ds<GiftLynxGrowthTouchState, PayGrade> payGrade = state.getPayGrade();
        PayGrade payGrade2 = ((PayGradeChange) action).getPayGrade();
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(payGrade, payGrade2);
    }

    public final void LJJIJL(C1651970syu<GiftLynxGrowthTouchState> c1651970syu, GiftLynxGrowthTouchState giftLynxGrowthTouchState, C1651860syj c1651860syj) {
        long size;
        Long l = c1651860syj.LJII;
        if (l != null) {
            size = l.longValue();
        } else {
            size = 0;
        }
        C1652290szQ c1652290szQLJII = GiftBuffCardHelper.Companion.LJII(this.x.LJIIJJI(), c1651860syj.LIZ);
        if (c1652290szQLJII != null) {
            size += c1652290szQLJII.LIZ.getBuffDiamondCount();
        }
        C1652520szn c1652520sznLJIIIIZZ = GiftBuffCardHelper.Companion.LJIIIIZZ(this.x.LJIIIIZZ(), c1651860syj.LIZ);
        if (c1652520sznLJIIIIZZ != null) {
            size += c1652520sznLJIIIIZZ.LIZ.getTotalDiamonds();
        }
        C1651190sxe c1651190sxeLJIIIIZZ = this.y.LJIIIIZZ();
        if (c1651190sxeLJIIIIZZ != null && c1651190sxeLJIIIIZZ.LIZ() > 0) {
            size *= c1651190sxeLJIIIIZZ.LIZ();
        }
        if (this.u.LJIIIIZZ()) {
            size *= this.u.LJII().size();
        }
        InterfaceC21118517ds<GiftLynxGrowthTouchState, SelectGiftHonorData> giftSelectData = giftLynxGrowthTouchState.getGiftSelectData();
        SelectGiftHonorData selectGiftHonorData = new SelectGiftHonorData("", size);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(giftSelectData, selectGiftHonorData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action) {
        AbstractC21117617dj abstractC21117617dj;
        C1651860syj iconModel;
        GiftLynxGrowthTouchState state = (GiftLynxGrowthTouchState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        Object obj = 0;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(158)).LIZ.invoke();
        if (interfaceC21117017dd != null) {
            abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj2 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (i > ((Number) obj2).intValue()) {
                    C1651970syu.LJIIIZ(state.getGiftSelectData(), new SelectGiftHonorData("", 0L));
                    c21102717bK.LIZIZ();
                }
            } finally {
            }
        }
        C21108117cC c21108117cCLIZ2 = c21102717bK.LIZ();
        interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ2.LIZ(c21108117cCLIZ2.LIZIZ(c21108117cCLIZ2.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(159)), AFLambdaS402S0000000_43.get$arr$(BalanceExecutionNormalLow.ID)).LIZ.invoke();
        if (interfaceC21117017dd != null) {
            abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ2 = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i2 = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj3 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj3 != null) {
                    obj = obj3;
                }
                if (i2 > ((Number) obj).intValue()) {
                    C21102117bE c21102117bE = C21102117bE.LIZ;
                    c21102117bE.getClass();
                    InterfaceC21102317bG businessState = ((GiftVerticalState) objLIZJ2).toBusinessState((AbstractC1652270szO) c21102117bE);
                    if ((businessState instanceof GiftListBusinessState.GiftSelected) && (iconModel = ((GiftListBusinessState.GiftSelected) businessState).getIconModel()) != null) {
                        C1651970syu<STATE> c1651970syu = c21102717bK.LJI;
                        LJJIJL(c1651970syu, state, iconModel);
                    }
                    c21102717bK.LIZIZ();
                }
            } finally {
            }
        }
        if (action instanceof ChangeReceiver) {
            LJJIJIL(c21102717bK, state);
        } else {
            if (!(action instanceof ChangeMultiSendReceiver)) {
                return;
            }
            LJJIJIL(c21102717bK, state);
        }
    }

    public GiftMVILynxTouchViewModel(C1647370srU giftAllMicService, InterfaceC1642330sjM roomService, C17PT userService, GiftCardDataStore giftCardDataStore, GiftGroupCardDataStore giftGroupCardDataStore) {
        Intrinsics.checkNotNullParameter(giftAllMicService, "giftAllMicService");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(userService, "userService");
        Intrinsics.checkNotNullParameter(giftCardDataStore, "giftCardDataStore");
        Intrinsics.checkNotNullParameter(giftGroupCardDataStore, "giftGroupCardDataStore");
        this.u = giftAllMicService;
        this.v = roomService;
        this.w = userService;
        this.x = giftCardDataStore;
        this.y = giftGroupCardDataStore;
        new CompositeDisposable();
    }
}
