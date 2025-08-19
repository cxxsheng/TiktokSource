package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC21113517d4;
import X.C1635900sYz;
import X.C1644670sn8;
import X.C1645770sou;
import X.C1647600srr;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC1162204Zt;
import X.InterfaceC1614080rzn;
import X.InterfaceC21107317c4;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickDefaultView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickFanClubView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopEmptyState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RenewFansClub;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIEmptyTopViewModel extends AbstractC21113517d4<GiftTopViewState, GiftTopEmptyState, GiftAction> implements InterfaceC21107317c4<GiftTopEmptyState, GiftAction> {
    public final DataCenter u;
    public final C1647600srr v;
    public final C1645770sou w;
    public final GiftInRoomService x;
    public final CompositeDisposable y;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.y.clear();
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftTopEmptyState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(104);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState state, InterfaceC289520BGh action) {
        String idString;
        String idString2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof ClickDefaultView) {
            this.x.LIZ(1001);
            return;
        }
        String str = "0";
        int iCp = 0;
        if (action instanceof ClickFanClubView) {
            C1645770sou c1645770sou = this.w;
            IBaseUserBase iBaseUserBase = (IBaseUserBase) this.u.get("data_user_in_room", (String) null);
            if (iBaseUserBase == null || (idString2 = iBaseUserBase.getIdString()) == null) {
                idString2 = "0";
            }
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162204ZtKl1 = giftContextLIZIZ.Kl1()) != null && interfaceC1162204ZtKl1.getValue().booleanValue()) {
                str = ProfileManager.VERSION;
            }
            InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
            if (interfaceC1614080rznLIZJ != null) {
                iCp = interfaceC1614080rznLIZJ.Cp();
            }
            c1645770sou.LJJIJIIJI(iCp, idString2, str);
            C1647600srr.LIZJ(this.v, 0L, null, 3);
            return;
        }
        if (!(action instanceof RenewFansClub)) {
            return;
        }
        C1645770sou c1645770sou2 = this.w;
        IBaseUserBase iBaseUserBase2 = (IBaseUserBase) this.u.get("data_user_in_room", (String) null);
        if (iBaseUserBase2 != null && (idString = iBaseUserBase2.getIdString()) != null) {
            str = idString;
        }
        InterfaceC1614080rzn interfaceC1614080rznLIZJ2 = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ2 != null) {
            iCp = interfaceC1614080rznLIZJ2.Cp();
        }
        c1645770sou2.LJJIJIIJIL(iCp, str);
    }

    public GiftMVIEmptyTopViewModel(DataCenter dataCenter, C1647600srr openDialogService, C1645770sou giftPanelLogService, GiftInRoomService giftInRoomService) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(openDialogService, "openDialogService");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftInRoomService, "giftInRoomService");
        this.u = dataCenter;
        this.v = openDialogService;
        this.w = giftPanelLogService;
        this.x = giftInRoomService;
        this.y = new CompositeDisposable();
    }
}
