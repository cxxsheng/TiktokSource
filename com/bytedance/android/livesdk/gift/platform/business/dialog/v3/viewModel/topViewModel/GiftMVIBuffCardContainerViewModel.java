package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC21113517d4;
import X.C1643770slg;
import X.C1645770sou;
import X.C1646450sq0;
import X.C1647370srU;
import X.C1649250suW;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.InterfaceC21107317c4;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopBuffContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIBuffCardContainerViewModel extends AbstractC21113517d4<GiftTopViewState, GiftTopBuffContainerViewState, GiftAction> implements InterfaceC21107317c4<GiftTopBuffContainerViewState, GiftAction> {
    public final C1649250suW A;
    public final Set<BaseMVIDataStore<?>> B;
    public final LocateGiftInfo u;
    public final GiftDialogStateDataStore v;
    public final GiftExtraRepo w;
    public final GiftListSortDataStore x;
    public final C1643770slg y;
    public final C1647370srU z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.B;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftTopBuffContainerViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(96);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftTopBuffContainerViewState state = (GiftTopBuffContainerViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        if (C1646450sq0.LJII().LIZJ()) {
            c21109317cO.LJ(this.w.LJIJ(), new ALambdaS608S0200000_32(this, state, 30));
            c21109317cO.LIZLLL(this.v.LJIIIZ(), this.v.LJIILJJIL(), new ALambdaS642S0200000_32(this, state, 11));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopBuffContainerViewState> r25, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopBuffContainerViewState r26, com.bytedance.android.livesdk.gift.model.IGift r27, int r28) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBuffCardContainerViewModel.LJJIJIL(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopBuffContainerViewState, com.bytedance.android.livesdk.gift.model.IGift, int):void");
    }

    public GiftMVIBuffCardContainerViewModel(LocateGiftInfo locateGiftInfo, C1645770sou logService, GiftDialogStateDataStore giftDialogStateDataStore, GiftExtraRepo giftExtraRepo, GiftListSortDataStore listSortDataStore, C1643770slg listService, C1647370srU allMicService, C1649250suW receiverService) {
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(listSortDataStore, "listSortDataStore");
        Intrinsics.checkNotNullParameter(listService, "listService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        this.u = locateGiftInfo;
        this.v = giftDialogStateDataStore;
        this.w = giftExtraRepo;
        this.x = listSortDataStore;
        this.y = listService;
        this.z = allMicService;
        this.A = receiverService;
        this.B = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{giftDialogStateDataStore, giftExtraRepo});
    }
}
