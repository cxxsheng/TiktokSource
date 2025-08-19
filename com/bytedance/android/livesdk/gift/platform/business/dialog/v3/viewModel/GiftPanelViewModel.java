package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC21107217c3;
import X.C07VH;
import X.C1647600srr;
import X.C1647750ss6;
import X.C1650200sw3;
import X.C1651970syu;
import X.C2005707me;
import X.C21223317um;
import X.InterfaceC21119317e0;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIComposableViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickDialogTopContainer;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftGroupViewModel;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMonitorService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftPanelViewModel extends AbstractC21107217c3<GiftPanelState, GiftAction> implements C07VH {
    public final GiftPanelMonitorService v;
    public final C1647600srr w;
    public final C1647750ss6 x;
    public final C1647750ss6 y;

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final InterfaceC21119317e0 LJIIJJI() {
        return this.y;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final int LJIILJJIL() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LJ.LIZJ();
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel
    public final boolean LJJIJIL() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LJ.LIZLLL();
    }

    @Override // X.C07VH
    public final void onStart() {
        GiftPanelMonitorService giftPanelMonitorService = this.v;
        C1647750ss6 tracer = this.x;
        giftPanelMonitorService.getClass();
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        giftPanelMonitorService.E = tracer;
    }

    @Override // X.C07VH
    public final void onStop() {
        C21223317um.LIZLLL("ttlive_gift", "panel onStop");
        C1650200sw3 c1650200sw3 = C1650200sw3.LIZ;
        c1650200sw3.getClass();
        if (C1650200sw3.LJ.LJ()) {
            C2005707me.LIZ(0L, ((Boolean) C1650200sw3.LIZLLL.getValue(c1650200sw3, C1650200sw3.LIZIZ[1])).booleanValue(), new ALambdaS863S0100000_32(this, 156), 3);
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftPanelState();
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel
    public final void LJJIJLIJ(C1651970syu c1651970syu, MVIState state, InterfaceC289520BGh interfaceC289520BGh, Function1 dispatchReduce) {
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dispatchReduce, "dispatchReduce");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (action instanceof ClickDialogTopContainer) {
            C1647600srr.LIZJ(this.w, 0L, "top_container", 1);
        }
        dispatchReduce.invoke(action);
        this.v.LIZIZ(action, jCurrentTimeMillis);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GiftPanelViewModel(GiftMVIReceiverViewModel receiverVM, GiftMVIListViewModel listVM, GiftMVITabViewModel tabVM, GiftMVIRechargeViewModel rechargeVM, GiftMVITopViewModel topVM, GiftMVIMinorsNoticeViewModel noticeVM, GiftMVIDSNoticeViewModel dsNoticeVM, GiftMVITopExchangeViewModel topExchangeVM, GiftPanelMonitorService panelMonitorService, GiftMVIUserInfoViewModel userInfoViewModel, GiftMVITopPanelViewModel topPanelViewModel, GiftMVIDynamicPanelViewModel dynamicPanelViewModel, GiftMVITopicViewModel topicViewModel, GiftMVIDetailViewModel detailViewModel, GiftGroupViewModel groupViewModel, GiftMVISearchViewModel giftSearchViewModel, C1647600srr dialogService) {
        Intrinsics.checkNotNullParameter(receiverVM, "receiverVM");
        Intrinsics.checkNotNullParameter(listVM, "listVM");
        Intrinsics.checkNotNullParameter(tabVM, "tabVM");
        Intrinsics.checkNotNullParameter(rechargeVM, "rechargeVM");
        Intrinsics.checkNotNullParameter(topVM, "topVM");
        Intrinsics.checkNotNullParameter(noticeVM, "noticeVM");
        Intrinsics.checkNotNullParameter(dsNoticeVM, "dsNoticeVM");
        Intrinsics.checkNotNullParameter(topExchangeVM, "topExchangeVM");
        Intrinsics.checkNotNullParameter(panelMonitorService, "panelMonitorService");
        Intrinsics.checkNotNullParameter(userInfoViewModel, "userInfoViewModel");
        Intrinsics.checkNotNullParameter(topPanelViewModel, "topPanelViewModel");
        Intrinsics.checkNotNullParameter(dynamicPanelViewModel, "dynamicPanelViewModel");
        Intrinsics.checkNotNullParameter(topicViewModel, "topicViewModel");
        Intrinsics.checkNotNullParameter(detailViewModel, "detailViewModel");
        Intrinsics.checkNotNullParameter(groupViewModel, "groupViewModel");
        Intrinsics.checkNotNullParameter(giftSearchViewModel, "giftSearchViewModel");
        Intrinsics.checkNotNullParameter(dialogService, "dialogService");
        final List listListOf = CollectionsKt__CollectionsKt.listOf(receiverVM, listVM, tabVM, rechargeVM, topVM, noticeVM, dsNoticeVM, topExchangeVM, userInfoViewModel, topPanelViewModel, dynamicPanelViewModel, topicViewModel, detailViewModel, groupViewModel, giftSearchViewModel);
        new BaseMVIComposableViewModel<STATE, ACTION>(listListOf) { // from class: X.17c3
            @Override // com.bytedance.android.anya.BaseMVIComposableViewModel, com.bytedance.android.anya.BaseMVIViewModel
            public final boolean LJJIIZ(ACTION action) {
                Intrinsics.checkNotNullParameter(action, "action");
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(listListOf);
                Intrinsics.checkNotNullParameter(listListOf, "childNodes");
            }
        };
        this.v = panelMonitorService;
        this.w = dialogService;
        C1647750ss6 c1647750ss6 = new C1647750ss6();
        this.x = c1647750ss6;
        this.y = c1647750ss6;
        LJIJI();
    }
}
