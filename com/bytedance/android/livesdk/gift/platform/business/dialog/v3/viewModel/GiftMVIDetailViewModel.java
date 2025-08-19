package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1646760sqV;
import X.C1651970syu;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21200317r4;
import X.InterfaceC21117017dd;
import X.InterfaceC21118217dp;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import Y.AConsumerS120S0100000_33;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftOperationDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDetailViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GroupViewState;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIDetailViewModel extends AbstractC21113517d4<GiftPanelState, GiftDetailViewState, GiftAction> implements C07VH {
    public final GiftOperationDataStore u;
    public final GiftDialogStateDataStore v;
    public final GiftExtraRepo w;
    public final C21200317r4 x;
    public final Set<BaseMVIDataStore<?>> y;
    public final CompositeDisposable z;

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.y;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.z.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        if (!C1646760sqV.LIZ()) {
            return;
        }
        DisposableKt.bind(this.v.observeSelectedGift().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS916S0100000_32(this, 342), 11)), this.z);
        DisposableKt.bind(this.v.x.subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS916S0100000_32(this, 343), 11)), this.z);
        DisposableKt.bind(this.u.i.subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS916S0100000_32(this, 344), 11)), this.z);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftDetailViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(78);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftDetailViewState state = (GiftDetailViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        C21200317r4 c21200317r4 = this.x;
        c21109317cO.LJ((InterfaceC21118217dp) c21200317r4.g.getValue(c21200317r4, C21200317r4.n[2]), new ALambdaS608S0200000_32(state, this, 7));
        c21109317cO.LJ(this.w.LJIJ(), new ALambdaS608S0200000_32(this, state, 8));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action) {
        GiftDetailViewState state = (GiftDetailViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        Object obj = 0;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(119)).LIZ.invoke();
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
                    C21102117bE c21102117bE = C21102117bE.LIZ;
                    InterfaceC21118517ds<GroupViewState, Boolean> visibility = ((GroupViewState) objLIZJ).getVisibility();
                    c21102117bE.getClass();
                    if (((Boolean) AbstractC1652570szs.LIZIZ(visibility)).booleanValue()) {
                        C1651970syu.LJIIIZ(state.getNeedShowTopDetail(), Boolean.FALSE);
                    }
                    c21102717bK.LIZIZ();
                }
            } finally {
                c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
            }
        }
    }

    public GiftMVIDetailViewModel(GiftOperationDataStore operationDataStore, GiftDialogStateDataStore giftDialogStateDataStore, GiftExtraRepo giftExtraRepo, C21200317r4 profitDataStore) {
        Intrinsics.checkNotNullParameter(operationDataStore, "operationDataStore");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(profitDataStore, "profitDataStore");
        this.u = operationDataStore;
        this.v = giftDialogStateDataStore;
        this.w = giftExtraRepo;
        this.x = profitDataStore;
        this.y = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{operationDataStore, giftDialogStateDataStore, giftExtraRepo, profitDataStore});
        this.z = new CompositeDisposable();
    }
}
