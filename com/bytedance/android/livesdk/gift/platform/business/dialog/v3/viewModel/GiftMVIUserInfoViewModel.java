package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC1652270szO;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1646760sqV;
import X.C1647370srU;
import X.C1651190sxe;
import X.C1651860syj;
import X.C1651960syt;
import X.C1651970syu;
import X.C1652290szQ;
import X.C1652520szn;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.InterfaceC21102317bG;
import X.InterfaceC21117017dd;
import X.InterfaceC21118217dp;
import X.InterfaceC21118517ds;
import X.InterfaceC21148917im;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftGroupCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.GiftBuffCardHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftUserInfoViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectGiftHonorData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIUserInfoViewModel extends AbstractC21113517d4<GiftPanelState, GiftUserInfoViewState, GiftAction> implements C07VH {
    public final C1647370srU u;
    public final C1651960syt v;
    public final GiftCardDataStore w;
    public final GiftGroupCardDataStore x;
    public final Set<BaseMVIDataStore<?>> y;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.y;
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(91);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        long availableDiamonds;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        GiftUserInfoViewState giftUserInfoViewState = new GiftUserInfoViewState();
        InterfaceC21118517ds<GiftUserInfoViewState, Long> availableDiamonds2 = giftUserInfoViewState.getAvailableDiamonds();
        this.v.getClass();
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
            availableDiamonds = interfaceC21148917imRechargeCenter.getAvailableDiamonds();
        } else {
            availableDiamonds = 0;
        }
        Long lValueOf = Long.valueOf(availableDiamonds);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(availableDiamonds2, lValueOf);
        InterfaceC21118517ds<GiftUserInfoViewState, PayGrade> payGrade = giftUserInfoViewState.getPayGrade();
        C1651960syt c1651960syt = this.v;
        C1651970syu.LJIIIZ(payGrade, c1651960syt.f.getValue(c1651960syt, C1651960syt.h[1]));
        return giftUserInfoViewState;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftUserInfoViewState state = (GiftUserInfoViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        if (C1646760sqV.LIZLLL()) {
            C1651960syt c1651960syt = this.v;
            c21109317cO.LJ((InterfaceC21118217dp) c1651960syt.e.getValue(c1651960syt, C1651960syt.h[0]), new ALambdaS969S0100000_32(state, 40));
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action) {
        AbstractC21117617dj abstractC21117617dj;
        C1651860syj iconModel;
        long size;
        GiftUserInfoViewState state = (GiftUserInfoViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (C1646760sqV.LIZLLL()) {
            C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
            InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(136)).LIZ.invoke();
            if (interfaceC21117017dd != null) {
                abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
                try {
                    Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                    int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                    Object obj = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                    if (obj == null) {
                        obj = 0;
                    }
                    if (i > ((Number) obj).intValue()) {
                        C1651970syu.LJIIIZ(state.getGiftSelectData(), new SelectGiftHonorData("", 0L));
                        c21102717bK.LIZIZ();
                    }
                } finally {
                }
            }
            C21108117cC c21108117cCLIZ2 = c21102717bK.LIZ();
            interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ2.LIZ(c21108117cCLIZ2.LIZIZ(c21108117cCLIZ2.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(137)), AFLambdaS402S0000000_43.get$arr$(138)).LIZ.invoke();
            if (interfaceC21117017dd != null) {
                abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
                try {
                    Object objLIZJ2 = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                    int i2 = ((AbstractC21117617dj) interfaceC21117017dd).c;
                    Object obj2 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                    if (obj2 == null) {
                        obj2 = 0;
                    }
                    if (i2 > ((Number) obj2).intValue()) {
                        C21102117bE c21102117bE = C21102117bE.LIZ;
                        c21102117bE.getClass();
                        InterfaceC21102317bG businessState = ((GiftVerticalState) objLIZJ2).toBusinessState((AbstractC1652270szO) c21102117bE);
                        if ((businessState instanceof GiftListBusinessState.GiftSelected) && (iconModel = ((GiftListBusinessState.GiftSelected) businessState).getIconModel()) != null) {
                            Long l = iconModel.LJII;
                            if (l != null) {
                                size = l.longValue();
                            } else {
                                size = 0;
                            }
                            C1652290szQ c1652290szQLJII = GiftBuffCardHelper.Companion.LJII(this.w.LJIIJJI(), iconModel.LIZ);
                            if (c1652290szQLJII != null) {
                                size += c1652290szQLJII.LIZ.getBuffDiamondCount();
                            }
                            C1652520szn c1652520sznLJIIIIZZ = GiftBuffCardHelper.Companion.LJIIIIZZ(this.w.LJIIIIZZ(), iconModel.LIZ);
                            if (c1652520sznLJIIIIZZ != null) {
                                size += c1652520sznLJIIIIZZ.LIZ.getTotalDiamonds();
                            }
                            C1651190sxe c1651190sxeLJIIIIZZ = this.x.LJIIIIZZ();
                            if (c1651190sxeLJIIIIZZ != null && c1651190sxeLJIIIIZZ.LIZ() > 0) {
                                size *= c1651190sxeLJIIIIZZ.LIZ();
                            }
                            if (this.u.LJIIIIZZ()) {
                                size *= this.u.LJII().size();
                            }
                            C1651970syu.LJIIIZ(state.getGiftSelectData(), new SelectGiftHonorData("", size));
                        }
                        c21102717bK.LIZIZ();
                    }
                } finally {
                }
            }
        }
    }

    public GiftMVIUserInfoViewModel(C1647370srU giftAllMicService, C1651960syt userInfoDataStore, GiftCardDataStore giftCardDataStore, GiftGroupCardDataStore giftGroupCardDataStore) {
        Intrinsics.checkNotNullParameter(giftAllMicService, "giftAllMicService");
        Intrinsics.checkNotNullParameter(userInfoDataStore, "userInfoDataStore");
        Intrinsics.checkNotNullParameter(giftCardDataStore, "giftCardDataStore");
        Intrinsics.checkNotNullParameter(giftGroupCardDataStore, "giftGroupCardDataStore");
        this.u = giftAllMicService;
        this.v = userInfoDataStore;
        this.w = giftCardDataStore;
        this.x = giftGroupCardDataStore;
        this.y = SetsKt__SetsJVMKt.setOf(userInfoDataStore);
    }
}
