package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC21113517d4;
import X.C1645770sou;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.InterfaceC21107317c4;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.GiftGroupInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopGroupContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowGroupData;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIGroupCardViewModel extends AbstractC21113517d4<GiftTopViewState, GiftTopGroupContainerViewState, GiftAction> implements InterfaceC21107317c4<GiftTopGroupContainerViewState, GiftAction> {
    public final GiftDialogStateDataStore u;
    public final GiftExtraRepo v;
    public final Set<BaseMVIDataStore<?>> w;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.w;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftTopGroupContainerViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(105);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftTopGroupContainerViewState state = (GiftTopGroupContainerViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.v.LJIJ(), new ALambdaS608S0200000_32(this, state, 36));
        c21109317cO.LIZLLL(this.u.LJIIIZ(), this.u.LJIILJJIL(), new ALambdaS642S0200000_32(this, state, 18));
    }

    public static void LJJIJIL(C1651970syu c1651970syu, GiftTopGroupContainerViewState giftTopGroupContainerViewState, IGift iGift) {
        if (iGift == null) {
            return;
        }
        List<GiftGroupInfo> giftGroupList = iGift.getGiftGroupList();
        if (giftGroupList != null && !giftGroupList.isEmpty()) {
            InterfaceC21118517ds<GiftTopGroupContainerViewState, ShowGroupData> showData = giftTopGroupContainerViewState.getShowData();
            ShowGroupData showGroupData = new ShowGroupData(true, giftGroupList, iGift.getId());
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(showData, showGroupData);
            return;
        }
        InterfaceC21118517ds<GiftTopGroupContainerViewState, ShowGroupData> showData2 = giftTopGroupContainerViewState.getShowData();
        ShowGroupData showGroupData2 = new ShowGroupData(false, null, 0L);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(showData2, showGroupData2);
    }

    public GiftMVIGroupCardViewModel(LocateGiftInfo locateGiftInfo, C1645770sou logService, GiftDialogStateDataStore giftDialogStateDataStore, GiftExtraRepo giftExtraRepo) {
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        this.u = giftDialogStateDataStore;
        this.v = giftExtraRepo;
        this.w = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{giftDialogStateDataStore, giftExtraRepo});
    }
}
