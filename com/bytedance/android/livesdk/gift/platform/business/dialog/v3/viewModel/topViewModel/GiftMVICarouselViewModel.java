package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC21113517d4;
import X.C1645770sou;
import X.C1646760sqV;
import X.C1649330sue;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.InterfaceC21107317c4;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopCarouselViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowCarouselData;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVICarouselViewModel extends AbstractC21113517d4<GiftTopViewState, GiftTopCarouselViewState, GiftAction> implements InterfaceC21107317c4<GiftTopCarouselViewState, GiftAction> {
    public final GiftDialogStateDataStore u;
    public final GiftExtraRepo v;
    public final Set<BaseMVIDataStore<?>> w;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.w;
    }

    @Override // X.C07VH
    public final void onStart() {
        if (C1646760sqV.LIZLLL()) {
            C1649330sue.LJII();
            C1649330sue.LIZIZ();
            C1649330sue.LJI();
            C1649330sue.LJFF();
            C1649330sue.LIZJ();
            C1649330sue.LIZLLL();
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftTopCarouselViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(99);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftTopCarouselViewState state = (GiftTopCarouselViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.v.LJIJ(), new ALambdaS608S0200000_32(this, state, 33));
        c21109317cO.LIZLLL(this.u.LJIIIZ(), this.u.LJIILJJIL(), new ALambdaS642S0200000_32(this, state, 14));
    }

    public final void LJJIJIL(C1651970syu c1651970syu, GiftTopCarouselViewState giftTopCarouselViewState, IGift iGift) {
        List<IGiftBuffInfo> giftBuffInfos;
        if (iGift == null) {
            return;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = this.v.LJIIJ(iGift.getId());
        if ((!iGift.getGiftGroupList().isEmpty()) && giftExtraInfoLJIIJ != null && (((giftBuffInfos = giftExtraInfoLJIIJ.getGiftBuffInfos()) != null && !giftBuffInfos.isEmpty()) || giftExtraInfoLJIIJ.getDiyGiftToolbarInfo() != null)) {
            InterfaceC21118517ds<GiftTopCarouselViewState, ShowCarouselData> showData = giftTopCarouselViewState.getShowData();
            ShowCarouselData showCarouselData = new ShowCarouselData(true, giftExtraInfoLJIIJ);
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(showData, showCarouselData);
            return;
        }
        InterfaceC21118517ds<GiftTopCarouselViewState, ShowCarouselData> showData2 = giftTopCarouselViewState.getShowData();
        ShowCarouselData showCarouselData2 = new ShowCarouselData(false, null);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(showData2, showCarouselData2);
    }

    public GiftMVICarouselViewModel(LocateGiftInfo locateGiftInfo, C1645770sou logService, GiftDialogStateDataStore giftDialogStateDataStore, GiftExtraRepo giftExtraRepo) {
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        this.u = giftDialogStateDataStore;
        this.v = giftExtraRepo;
        this.w = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{giftDialogStateDataStore, giftExtraRepo});
    }
}
