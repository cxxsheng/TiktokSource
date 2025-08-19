package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC21113517d4;
import X.C1643770slg;
import X.C1649250suW;
import X.C1650130svw;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21109417cP;
import X.InterfaceC21107317c4;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer.GiftMVIMarketingUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopMarketingViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMarketingViewModel extends AbstractC21113517d4<GiftTopViewState, GiftTopMarketingViewState, GiftAction> implements InterfaceC21107317c4<GiftTopMarketingViewState, GiftAction> {
    public final C1649250suW A;
    public final Set<BaseMVIDataStore<?>> B;
    public final GiftMVIMarketingUseCase u;
    public final GiftDialogStateDataStore v;
    public final GiftExtraRepo w;
    public final C1650130svw x;
    public final GiftListSortDataStore y;
    public final C1643770slg z;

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
        return new GiftTopMarketingViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(110);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        final GiftTopMarketingViewState state = (GiftTopMarketingViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LIZJ(this.v.LJIIIZ(), this.u.LJIIIIZZ(), this.v.LJIILJJIL(), new Function4<C1651970syu<GiftTopMarketingViewState>, C21109417cP<IGift>, C21109417cP<Pair<? extends IGiftMarketingInfo, ? extends Boolean>>, C21109417cP<Integer>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMarketingViewModel$reduce$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x0105  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0131  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0133  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0135  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0159  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x018c  */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopMarketingViewState> r13, X.C21109417cP<com.bytedance.android.livesdk.gift.model.IGift> r14, X.C21109417cP<kotlin.Pair<? extends com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo, ? extends java.lang.Boolean>> r15, X.C21109417cP<java.lang.Integer> r16) {
                /*
                    Method dump skipped, instructions count: 442
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMarketingViewModel$reduce$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
    }

    public GiftMarketingViewModel(GiftMVIMarketingUseCase giftMarketingUseCase, GiftDialogStateDataStore giftDialogStateDataStore, GiftExtraRepo giftExtraRepo, C1650130svw giftDiyDataStore, GiftListSortDataStore listSortDataStore, C1643770slg listService, C1649250suW receiverService) {
        Intrinsics.checkNotNullParameter(giftMarketingUseCase, "giftMarketingUseCase");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(giftDiyDataStore, "giftDiyDataStore");
        Intrinsics.checkNotNullParameter(listSortDataStore, "listSortDataStore");
        Intrinsics.checkNotNullParameter(listService, "listService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        this.u = giftMarketingUseCase;
        this.v = giftDialogStateDataStore;
        this.w = giftExtraRepo;
        this.x = giftDiyDataStore;
        this.y = listSortDataStore;
        this.z = listService;
        this.A = receiverService;
        this.B = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{giftMarketingUseCase, giftDialogStateDataStore});
    }
}
