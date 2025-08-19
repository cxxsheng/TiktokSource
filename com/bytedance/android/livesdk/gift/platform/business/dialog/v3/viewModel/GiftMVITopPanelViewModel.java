package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC21113517d4;
import X.C07VH;
import X.C1646760sqV;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.InterfaceC21118217dp;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopPanelDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopPanelViewState;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVITopPanelViewModel extends AbstractC21113517d4<GiftPanelState, GiftTopPanelViewState, GiftAction> implements C07VH {
    public final GiftTopPanelDataStore u;
    public final Set<BaseMVIDataStore<?>> v;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.v;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftTopPanelViewState();
    }

    public GiftMVITopPanelViewModel(GiftTopPanelDataStore giftTopPanelDataStore) {
        Intrinsics.checkNotNullParameter(giftTopPanelDataStore, "giftTopPanelDataStore");
        this.u = giftTopPanelDataStore;
        this.v = SetsKt__SetsJVMKt.setOf(giftTopPanelDataStore);
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(88);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftTopPanelViewState state = (GiftTopPanelViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        if (C1646760sqV.LIZLLL()) {
            GiftTopPanelDataStore giftTopPanelDataStore = this.u;
            c21109317cO.LJ((InterfaceC21118217dp) giftTopPanelDataStore.f.getValue(giftTopPanelDataStore, GiftTopPanelDataStore.i[0]), new ALambdaS980S0100000_43(state, 59));
        }
    }
}
