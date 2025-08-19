package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1651860syj;
import X.C1651970syu;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C2488609iL;
import X.InterfaceC1642330sjM;
import X.InterfaceC21102317bG;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.revenue.model.extension.main.IMainGiftRoom;
import com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeDSHeightAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDSNoticeState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVIDSNoticeViewModel extends AbstractC21113517d4<GiftPanelState, GiftDSNoticeState, GiftAction> implements C07VH {
    public final InterfaceC1642330sjM u;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public GiftMVIDSNoticeViewModel(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.u = roomDataService;
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(77);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        IMainRoomOthersData others;
        C2488609iL giftPanelTopperTray;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        GiftDSNoticeState giftDSNoticeState = new GiftDSNoticeState();
        IMainGiftRoom iMainGiftRoom = (IMainGiftRoom) this.u.k6().castToOrNull(IMainGiftRoom.class);
        if (iMainGiftRoom != null && (others = iMainGiftRoom.getOthers()) != null && (giftPanelTopperTray = others.getGiftPanelTopperTray()) != null) {
            InterfaceC21118517ds<GiftDSNoticeState, C2488609iL> giftDSNoticeInfo = giftDSNoticeState.getGiftDSNoticeInfo();
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(giftDSNoticeInfo, giftPanelTopperTray);
        }
        return giftDSNoticeState;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh interfaceC289520BGh) {
        GiftDSNoticeState state = (GiftDSNoticeState) mVIState;
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof ChangeDSHeightAction) {
            InterfaceC21118517ds<GiftDSNoticeState, Boolean> shouldShow = state.getShouldShow();
            c1651970syu.getClass();
            if (((Boolean) AbstractC1652570szs.LIZIZ(shouldShow)).booleanValue()) {
                C1651970syu.LJIIIZ(state.getDsHeight(), Integer.valueOf(((ChangeDSHeightAction) action).getHeight()));
            }
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action) {
        AbstractC21117617dj abstractC21117617dj;
        GiftListBusinessState.GiftSelected giftSelected;
        C1651860syj iconModel;
        IGift iGift;
        boolean z;
        boolean z2;
        IMainGiftRoom iMainGiftRoom;
        IMainRoomOthersData others;
        C2488609iL giftPanelTopperTray;
        String str;
        GiftDSNoticeState state = (GiftDSNoticeState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        boolean z3 = false;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZ(c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(115)), AFLambdaS402S0000000_43.get$arr$(116)).LIZ.invoke();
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
                    C21102117bE c21102117bE = C21102117bE.LIZ;
                    c21102117bE.getClass();
                    InterfaceC21102317bG businessState = ((GiftVerticalState) objLIZJ).toBusinessState((AbstractC1652270szO) c21102117bE);
                    if ((businessState instanceof GiftListBusinessState.GiftSelected) && (giftSelected = (GiftListBusinessState.GiftSelected) businessState) != null && (iconModel = giftSelected.getIconModel()) != null && (iGift = iconModel.LIZ) != null) {
                        String bannerScheme = iGift.getBannerScheme();
                        if (bannerScheme != null && bannerScheme.length() != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!((Boolean) AbstractC1652570szs.LIZIZ(state.getHasReceiverWidget())).booleanValue() && !z && (iMainGiftRoom = (IMainGiftRoom) this.u.k6().castToOrNull(IMainGiftRoom.class)) != null && (others = iMainGiftRoom.getOthers()) != null && (giftPanelTopperTray = others.getGiftPanelTopperTray()) != null && (str = giftPanelTopperTray.b) != null && str.length() != 0 && this.u.LJJJJZI()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        C1651970syu.LJIIIZ(state.getShouldShow(), Boolean.valueOf(z2));
                        if (!z2) {
                            C1651970syu.LJIIIZ(state.getDsHeight(), 0);
                        }
                        c21102717bK.LIZIZ();
                    } else {
                        return;
                    }
                }
            } finally {
            }
        }
        C21108117cC c21108117cCLIZ2 = c21102717bK.LIZ();
        interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ2.LIZ(c21108117cCLIZ2.LIZIZ(c21108117cCLIZ2.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(117)), AFLambdaS402S0000000_43.get$arr$(118)).LIZ.invoke();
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
                    GiftReceiverViewState.Mode mode = (GiftReceiverViewState.Mode) objLIZJ2;
                    InterfaceC21118517ds<GiftDSNoticeState, Boolean> hasReceiverWidget = state.getHasReceiverWidget();
                    GiftReceiverViewState.Mode mode2 = GiftReceiverViewState.Mode.IDLE;
                    if (mode != mode2) {
                        z3 = true;
                    }
                    C1651970syu.LJIIIZ(hasReceiverWidget, Boolean.valueOf(z3));
                    if (mode != mode2) {
                        C1651970syu.LJIIIZ(state.getShouldShow(), Boolean.FALSE);
                        C1651970syu.LJIIIZ(state.getDsHeight(), 0);
                    }
                    c21102717bK.LIZIZ();
                }
            } finally {
            }
        }
    }
}
