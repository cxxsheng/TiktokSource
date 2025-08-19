package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1643770slg;
import X.C1645770sou;
import X.C1646400spv;
import X.C1646760sqV;
import X.C1647370srU;
import X.C1647460srd;
import X.C1649020su9;
import X.C1649250suW;
import X.C1650530swa;
import X.C1651860syj;
import X.C1651970syu;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C21116517dY;
import X.C21116617dZ;
import X.C21120317eA;
import X.C21248617yr;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643320skx;
import X.InterfaceC21102317bG;
import X.InterfaceC21117017dd;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import Y.AConsumerS120S0100000_33;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.model.GiftGroupInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftGroupItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftGroupItemBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftGroupMostlyUsedInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GroupViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnGiftGroupComboFinish;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftMostlyUsedStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.business.sendGift.GiftTransaction;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMostlyUsedDataStore;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftGroupViewModel extends AbstractC21113517d4<GiftPanelState, GroupViewState, GiftAction> implements C07VH {
    public final C1649250suW A;
    public final C1647370srU B;
    public final C1650530swa C;
    public final GiftExtraRepo D;
    public final InterfaceC1643320skx E;
    public final GiftCardDataStore F;
    public final C1646400spv G;
    public final GiftDialogStateDataStore H;
    public final GiftSearchDataStore I;

    /* renamed from: J, reason: collision with root package name */
    public final GiftMostlyUsedDataStore f6506J;
    public int K;
    public final Set<BaseMVIDataStore<?>> L;
    public final CompositeDisposable M;
    public final C1649020su9 u;
    public final C1647460srd v;
    public final PropListService w;
    public final C1645770sou x;
    public final C1643770slg y;
    public final InterfaceC1642330sjM z;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.L;
    }

    @Override // X.C07VH
    public final void onStart() {
        DisposableKt.bind(this.H.observeCurrentSelectStatus().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS916S0100000_32(this, 359), 13)), this.M);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GroupViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(94);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LIZLLL(C21116517dY<GroupViewState, InterfaceC21102317bG, GiftAction> c21116517dY) {
        Intrinsics.checkNotNullParameter(c21116517dY, "<this>");
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 357);
        HashMap map = c21116517dY.LIZ;
        C21116617dZ c21116617dZ = new C21116617dZ();
        aLambdaS916S0100000_32.invoke(c21116617dZ);
        map.put(GiftGroupItemBusinessState.Idle.class, c21116617dZ.LIZ);
        ALambdaS916S0100000_32 aLambdaS916S0100000_322 = new ALambdaS916S0100000_32(this, 358);
        HashMap map2 = c21116517dY.LIZ;
        C21116617dZ c21116617dZ2 = new C21116617dZ();
        aLambdaS916S0100000_322.invoke(c21116617dZ2);
        map2.put(GiftGroupItemBusinessState.GroupCombo.class, c21116617dZ2.LIZ);
    }

    public final void LJJIJL(GroupViewState groupViewState) {
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) groupViewState.getGroupItemList();
        int i = 0;
        for (Object obj : (Iterable) abstractC21117617dj.LIZJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MVIState mVIState = (MVIState) obj;
            try {
                new C1651970syu(0);
                C1651970syu.LJIIIZ(((GiftGroupItem) mVIState).getComboCount(), 0);
                i = i2;
            } finally {
                if (!mVIState.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                }
            }
        }
        C1649020su9 c1649020su9 = this.u;
        GiftTransaction giftTransaction = c1649020su9.i;
        if (giftTransaction != null) {
            giftTransaction.finish();
        }
        c1649020su9.i = null;
    }

    public static void LJJIJLIJ(C1651970syu c1651970syu, GroupViewState groupViewState) {
        InterfaceC21118517ds<GroupViewState, Integer> selectedPosition = groupViewState.getSelectedPosition();
        c1651970syu.getClass();
        if (((Number) AbstractC1652570szs.LIZIZ(selectedPosition)).intValue() != -1) {
            C1651970syu.LJIIIZ(groupViewState.getSelectedPosition(), -1);
        }
    }

    public final void LJJIJIL(C1651970syu<GroupViewState> c1651970syu, GroupViewState groupViewState) {
        InterfaceC21118117do<GroupViewState, GiftGroupItem> groupItemList = groupViewState.getGroupItemList();
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        c1651970syu.getClass();
        C1651970syu.LJII(groupItemList, listEmptyList);
        C1651970syu.LJIIIZ(groupViewState.getSelectedPosition(), -1);
        C1651970syu.LJIIIZ(groupViewState.getIconModel(), new C1651860syj((IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class)), 0L, null, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 67108862));
        C1651970syu.LJIIIZ(groupViewState.getComboEndAnimPosition(), -1);
        C1651970syu.LJIIIZ(groupViewState.getComboStartAnimPosition(), -1);
        LJJIJL(groupViewState);
    }

    public final void LJJIL(C1651970syu<GroupViewState> c1651970syu, GroupViewState groupViewState, int i) {
        InterfaceC21118517ds<GroupViewState, Integer> comboEndAnimPosition = groupViewState.getComboEndAnimPosition();
        Integer numValueOf = Integer.valueOf(i);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(comboEndAnimPosition, numValueOf);
        LJJIJLIJ(c1651970syu, groupViewState);
        LJJIJL(groupViewState);
    }

    public static void LJJJI(C1651970syu c1651970syu, GroupViewState groupViewState, int i) {
        LJJIJLIJ(c1651970syu, groupViewState);
        if (((Number) AbstractC1652570szs.LIZIZ(groupViewState.getComboStartAnimPosition())).intValue() != -1) {
            C1651970syu.LJIIIZ(groupViewState.getComboStartAnimPosition(), -1);
        }
        if (((Number) AbstractC1652570szs.LIZIZ(groupViewState.getComboEndAnimPosition())).intValue() != -1) {
            C1651970syu.LJIIIZ(groupViewState.getComboEndAnimPosition(), -1);
        }
        C1651970syu.LJIIIZ(groupViewState.getSelectedPosition(), Integer.valueOf(i));
        C1651970syu.LJIIIZ(groupViewState.getComboStartAnimPosition(), Integer.valueOf(i));
    }

    public final void LJJIZ(C1651970syu<GroupViewState> c1651970syu, C1651860syj c1651860syj, GroupViewState groupViewState) {
        ArrayList arrayList = new ArrayList();
        List<GiftGroupInfo> giftGroupList = c1651860syj.LIZ.getGiftGroupList();
        if (giftGroupList != null) {
            arrayList.addAll(giftGroupList);
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.0APV
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((GiftGroupInfo) obj).getGroupCount() - ((GiftGroupInfo) obj2).getGroupCount();
            }
        });
        GiftGroupInfo giftGroupInfo = (GiftGroupInfo) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
        if (giftGroupInfo != null && giftGroupInfo.getGroupCount() == 1) {
            arrayList.remove(0);
        }
        if ((!c1651860syj.LIZ.getGiftGroupList().isEmpty()) && !arrayList.isEmpty()) {
            c1651860syj.LIZ.getType();
        }
        ArrayList arrayList2 = new ArrayList();
        if (this.f6506J.LJIIJJI() && !c1651860syj.LJ) {
            GiftGroupItem giftGroupItem = new GiftGroupItem();
            new C1651970syu(0);
            C1651970syu.LJIIIZ(giftGroupItem.getMostlyUsedInfo(), new GiftGroupMostlyUsedInfo(true, this.f6506J.i.contains(Long.valueOf(c1651860syj.LIZ.getId())), this.f6506J.LJIILL(c1651860syj.LIZ.getId())));
            arrayList2.add(giftGroupItem);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            GiftGroupItem giftGroupItem2 = new GiftGroupItem();
            new C1651970syu(0);
            C1651970syu.LJIIIZ(giftGroupItem2.getGroupInfo(), next);
            arrayList2.add(giftGroupItem2);
        }
        C1651970syu.LJIIIZ(groupViewState.getIconModel(), c1651860syj);
        C1651970syu.LJ(groupViewState.getGroupItemList());
        C1651970syu.LIZLLL(groupViewState.getGroupItemList(), arrayList2);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh interfaceC289520BGh) {
        AbstractC21117617dj abstractC21117617dj;
        int i;
        MVIState mVIState2;
        GiftGroupMostlyUsedInfo giftGroupMostlyUsedInfoCopy;
        GiftGroupMostlyUsedInfo giftGroupMostlyUsedInfoCopy2;
        GroupViewState state = (GroupViewState) mVIState;
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        LJJIJIIJI(state, action);
        if (action instanceof OnGiftGroupComboFinish) {
            LJJIL(c1651970syu, state, ((OnGiftGroupComboFinish) action).getPosition());
            return;
        }
        if (!(action instanceof RefreshGiftMostlyUsedStatus)) {
            return;
        }
        RefreshGiftMostlyUsedStatus refreshGiftMostlyUsedStatus = (RefreshGiftMostlyUsedStatus) action;
        int operateAction = refreshGiftMostlyUsedStatus.getOperateAction();
        if (operateAction != 1) {
            if (operateAction != 2) {
                return;
            }
            InterfaceC21118517ds<GroupViewState, C1651860syj> iconModel = state.getIconModel();
            c1651970syu.getClass();
            if (((C1651860syj) AbstractC1652570szs.LIZIZ(iconModel)).LIZ.getId() != refreshGiftMostlyUsedStatus.getGiftId()) {
                return;
            }
            abstractC21117617dj = (AbstractC21117617dj) state.getGroupItemList();
            i = 0;
            for (Object obj : (Iterable) abstractC21117617dj.LIZJ()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                mVIState2 = (MVIState) obj;
                if (((GiftGroupMostlyUsedInfo) AbstractC1652570szs.LIZIZ(((GiftGroupItem) mVIState2).getMostlyUsedInfo())).getShow()) {
                    try {
                        new C1651970syu(0);
                        GiftGroupItem giftGroupItem = (GiftGroupItem) mVIState2;
                        InterfaceC21118517ds<GiftGroupItem, GiftGroupMostlyUsedInfo> mostlyUsedInfo = giftGroupItem.getMostlyUsedInfo();
                        if (((RefreshGiftMostlyUsedStatus) action).getSuccess()) {
                            GiftGroupMostlyUsedInfo giftGroupMostlyUsedInfo = (GiftGroupMostlyUsedInfo) AbstractC1652570szs.LIZIZ(giftGroupItem.getMostlyUsedInfo());
                            giftGroupMostlyUsedInfoCopy2 = giftGroupMostlyUsedInfo.copy(giftGroupMostlyUsedInfo.show, false, false);
                        } else {
                            GiftGroupMostlyUsedInfo giftGroupMostlyUsedInfo2 = (GiftGroupMostlyUsedInfo) AbstractC1652570szs.LIZIZ(giftGroupItem.getMostlyUsedInfo());
                            giftGroupMostlyUsedInfoCopy2 = giftGroupMostlyUsedInfo2.copy(giftGroupMostlyUsedInfo2.show, giftGroupMostlyUsedInfo2.isCurMostlyUsed, false);
                        }
                        C1651970syu.LJIIIZ(mostlyUsedInfo, giftGroupMostlyUsedInfoCopy2);
                        if (!mVIState2.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                        }
                    } finally {
                    }
                }
                i = i2;
            }
            return;
        }
        InterfaceC21118517ds<GroupViewState, C1651860syj> iconModel2 = state.getIconModel();
        c1651970syu.getClass();
        if (((C1651860syj) AbstractC1652570szs.LIZIZ(iconModel2)).LIZ.getId() != refreshGiftMostlyUsedStatus.getGiftId()) {
            return;
        }
        abstractC21117617dj = (AbstractC21117617dj) state.getGroupItemList();
        int i3 = 0;
        for (Object obj2 : (Iterable) abstractC21117617dj.LIZJ()) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            mVIState2 = (MVIState) obj2;
            if (((GiftGroupMostlyUsedInfo) AbstractC1652570szs.LIZIZ(((GiftGroupItem) mVIState2).getMostlyUsedInfo())).getShow()) {
                try {
                    new C1651970syu(0);
                    GiftGroupItem giftGroupItem2 = (GiftGroupItem) mVIState2;
                    InterfaceC21118517ds<GiftGroupItem, GiftGroupMostlyUsedInfo> mostlyUsedInfo2 = giftGroupItem2.getMostlyUsedInfo();
                    if (((RefreshGiftMostlyUsedStatus) action).getSuccess()) {
                        GiftGroupMostlyUsedInfo giftGroupMostlyUsedInfo3 = (GiftGroupMostlyUsedInfo) AbstractC1652570szs.LIZIZ(giftGroupItem2.getMostlyUsedInfo());
                        giftGroupMostlyUsedInfoCopy = giftGroupMostlyUsedInfo3.copy(giftGroupMostlyUsedInfo3.show, true, false);
                    } else {
                        GiftGroupMostlyUsedInfo giftGroupMostlyUsedInfo4 = (GiftGroupMostlyUsedInfo) AbstractC1652570szs.LIZIZ(giftGroupItem2.getMostlyUsedInfo());
                        giftGroupMostlyUsedInfoCopy = giftGroupMostlyUsedInfo4.copy(giftGroupMostlyUsedInfo4.show, giftGroupMostlyUsedInfo4.isCurMostlyUsed, false);
                    }
                    C1651970syu.LJIIIZ(mostlyUsedInfo2, giftGroupMostlyUsedInfoCopy);
                    if (!mVIState2.modifiedProperties.isEmpty()) {
                        ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                    }
                } finally {
                }
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action) {
        AbstractC21117617dj abstractC21117617dj;
        C1651860syj iconModel;
        int iIntValue;
        int iIntValue2;
        String str;
        GroupViewState state = (GroupViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        Object obj = 0;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZ(c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(142)), AFLambdaS402S0000000_43.get$arr$(143)).LIZ.invoke();
        if (interfaceC21117017dd != null) {
            abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj2 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (i > ((Number) obj2).intValue()) {
                    C21102117bE c21102117bE = C21102117bE.LIZ;
                    c21102117bE.getClass();
                    InterfaceC21102317bG businessState = ((GiftVerticalState) objLIZJ).toBusinessState((AbstractC1652270szO) c21102117bE);
                    if (businessState instanceof GiftListBusinessState.GiftSelected) {
                        this.K = ((GiftListBusinessState.GiftSelected) businessState).getSelectedPagePosition();
                        C1651860syj iconModel2 = ((GiftListBusinessState.GiftSelected) businessState).getIconModel();
                        if (iconModel2 != null && iconModel2.LIZIZ != ((C1651860syj) AbstractC1652570szs.LIZIZ(state.getIconModel())).LIZIZ) {
                            if (((GiftListBusinessState.GiftSelected) businessState).getSelectedStatus() == SelectedStatus.GROUP) {
                                C1651970syu<STATE> c1651970syu = c21102717bK.LJI;
                                LJJIL(c1651970syu, state, ((Number) AbstractC1652570szs.LIZIZ(state.getSelectedPosition())).intValue());
                                LJJIZ(c1651970syu, iconModel2, state);
                                C1645770sou c1645770sou = this.x;
                                long j = iconModel2.LIZIZ;
                                int selectedPosition = ((GiftListBusinessState.GiftSelected) businessState).getSelectedPosition();
                                int selectedPagePosition = ((GiftListBusinessState.GiftSelected) businessState).getSelectedPagePosition();
                                Integer num = (Integer) ((LinkedHashMap) this.y.d).get(Integer.valueOf(((GiftListBusinessState.GiftSelected) businessState).getSelectedPagePosition()));
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                c1645770sou.LJJJLZIJ(selectedPosition, selectedPagePosition, iIntValue, j);
                                if (C1646760sqV.LIZLLL()) {
                                    C1645770sou c1645770sou2 = this.x;
                                    int selectedPagePosition2 = ((GiftListBusinessState.GiftSelected) businessState).getSelectedPagePosition();
                                    Integer num2 = (Integer) ((LinkedHashMap) this.y.d).get(Integer.valueOf(((GiftListBusinessState.GiftSelected) businessState).getSelectedPagePosition()));
                                    if (num2 != null) {
                                        iIntValue2 = num2.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (this.f6506J.i.contains(Long.valueOf(iconModel2.LIZIZ))) {
                                        str = "remove";
                                    } else {
                                        str = "add";
                                    }
                                    c1645770sou2.LJJJJZ(iconModel2, selectedPagePosition2, iIntValue2, str);
                                }
                            } else {
                                C1651970syu<STATE> c1651970syu2 = c21102717bK.LJI;
                                LJJIJIL(c1651970syu2, state);
                            }
                        }
                    }
                    c21102717bK.LIZIZ();
                }
            } finally {
            }
        }
        C21108117cC c21108117cCLIZ2 = c21102717bK.LIZ();
        interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ2.LIZIZ(c21108117cCLIZ2.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(144)).LIZ.invoke();
        if (interfaceC21117017dd != null) {
            abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ2 = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i2 = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj3 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj3 != null) {
                    obj = obj3;
                }
                if (i2 > ((Number) obj).intValue()) {
                    C21102117bE c21102117bE2 = C21102117bE.LIZ;
                    c21102117bE2.getClass();
                    InterfaceC21102317bG businessState2 = ((GiftSearchViewState) objLIZJ2).toBusinessState((AbstractC1652270szO) c21102117bE2);
                    if ((businessState2 instanceof GiftSearchBusinessState.GiftSelected) && (iconModel = ((GiftSearchBusinessState.GiftSelected) businessState2).getIconModel()) != null && iconModel.LIZIZ != ((C1651860syj) AbstractC1652570szs.LIZIZ(state.getIconModel())).LIZIZ) {
                        if (((GiftSearchBusinessState.GiftSelected) businessState2).getSelectedStatus() == SelectedStatus.GROUP) {
                            C1651970syu<STATE> c1651970syu3 = c21102717bK.LJI;
                            LJJIL(c1651970syu3, state, ((Number) AbstractC1652570szs.LIZIZ(state.getSelectedPosition())).intValue());
                            LJJIZ(c1651970syu3, iconModel, state);
                            this.x.LJJJLZIJ(((GiftSearchBusinessState.GiftSelected) businessState2).getSelectedPosition(), -1, 0, iconModel.LIZIZ);
                        } else {
                            C1651970syu<STATE> c1651970syu4 = c21102717bK.LJI;
                            LJJIJIL(c1651970syu4, state);
                        }
                    }
                    c21102717bK.LIZIZ();
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJ(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GroupViewState> r34, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GroupViewState r35, int r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftGroupViewModel.LJJJ(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GroupViewState, int, int, int):void");
    }

    public GiftGroupViewModel(C1649020su9 sendGiftRepo, C1647460srd internalScopeService, PropListService propListService, C1645770sou giftPanelLogService, C1643770slg giftListService, InterfaceC1642330sjM roomDataService, C1649250suW receiverService, C1647370srU allMicService, C1650530swa buffRepo, GiftExtraRepo giftExtraRepo, InterfaceC1643320skx giftListRepo, GiftCardDataStore cardDataStore, C1646400spv sendPreCheckService, GiftDialogStateDataStore giftDialogStateDataStore, GiftSearchDataStore giftSearchDataStore, GiftMostlyUsedDataStore giftMostlyUsedDataStore) {
        Intrinsics.checkNotNullParameter(sendGiftRepo, "sendGiftRepo");
        Intrinsics.checkNotNullParameter(internalScopeService, "internalScopeService");
        Intrinsics.checkNotNullParameter(propListService, "propListService");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(buffRepo, "buffRepo");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(giftListRepo, "giftListRepo");
        Intrinsics.checkNotNullParameter(cardDataStore, "cardDataStore");
        Intrinsics.checkNotNullParameter(sendPreCheckService, "sendPreCheckService");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftSearchDataStore, "giftSearchDataStore");
        Intrinsics.checkNotNullParameter(giftMostlyUsedDataStore, "giftMostlyUsedDataStore");
        this.u = sendGiftRepo;
        this.v = internalScopeService;
        this.w = propListService;
        this.x = giftPanelLogService;
        this.y = giftListService;
        this.z = roomDataService;
        this.A = receiverService;
        this.B = allMicService;
        this.C = buffRepo;
        this.D = giftExtraRepo;
        this.E = giftListRepo;
        this.F = cardDataStore;
        this.G = sendPreCheckService;
        this.H = giftDialogStateDataStore;
        this.I = giftSearchDataStore;
        this.f6506J = giftMostlyUsedDataStore;
        this.L = SetsKt__SetsJVMKt.setOf(giftDialogStateDataStore);
        this.M = new CompositeDisposable();
    }
}
