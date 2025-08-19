package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC21113517d4;
import X.C07VH;
import X.C1646760sqV;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopicDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeReceiver;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopicState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.StartScrollGiftRecycler;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVITopicViewModel extends AbstractC21113517d4<GiftPanelState, GiftTopicState, GiftAction> implements C07VH {
    public final GiftTopicDataStore u;
    public final GiftDialogStateDataStore v;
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
        return new GiftTopicState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(90);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    public GiftMVITopicViewModel(GiftTopicDataStore dataStore, GiftDialogStateDataStore dialogStateDataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        Intrinsics.checkNotNullParameter(dialogStateDataStore, "dialogStateDataStore");
        this.u = dataStore;
        this.v = dialogStateDataStore;
        this.w = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{dataStore, dialogStateDataStore});
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftTopicState state = (GiftTopicState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        if (C1646760sqV.LJFF()) {
            c21109317cO.LJ(this.u.LJIILJJIL(), new ALambdaS608S0200000_32(state, this, 21));
            c21109317cO.LJ(this.u.LJIIZILJ(), new ALambdaS969S0100000_32(this, 38));
            c21109317cO.LJ(this.v.LJIILJJIL(), new ALambdaS969S0100000_32(this, 39));
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState state, InterfaceC289520BGh interfaceC289520BGh) {
        String idString;
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof StartScrollGiftRecycler) {
            StartScrollGiftRecycler startScrollGiftRecycler = (StartScrollGiftRecycler) action;
            if (startScrollGiftRecycler.getY() > 0) {
                this.u.LJIIIZ(false);
            }
            if (startScrollGiftRecycler.getY() < 0) {
                this.u.LJIIIZ(true);
                return;
            }
            return;
        }
        if (!(action instanceof ChangeReceiver)) {
            return;
        }
        ChangeReceiver changeReceiver = (ChangeReceiver) action;
        if (Intrinsics.areEqual(changeReceiver.getPreUser().getIdString(), changeReceiver.getUser().getIdString()) || (idString = changeReceiver.getPreUser().getIdString()) == null || idString.length() == 0 || !C1646760sqV.LJFF()) {
            return;
        }
        this.u.LJJ();
    }
}
