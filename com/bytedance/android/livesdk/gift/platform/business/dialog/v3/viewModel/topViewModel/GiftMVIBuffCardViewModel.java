package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1644670sn8;
import X.C1645770sou;
import X.C1647460srd;
import X.C1649330sue;
import X.C1651860syj;
import X.C1651970syu;
import X.C1652140szB;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21116517dY;
import X.C21116617dZ;
import X.C21120317eA;
import X.C21198317qk;
import X.C21219017u5;
import X.InterfaceC1162204Zt;
import X.InterfaceC21102317bG;
import X.InterfaceC21107317c4;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import X.InterfaceC21218017tv;
import X.InterfaceC824070WEg;
import android.content.Context;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.BuffLockInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer.GiftMVIMarketingUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.DIYCardSelectType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes27.dex */
public final class GiftMVIBuffCardViewModel extends AbstractC21113517d4<GiftTopViewState, GiftBuffCardViewState, GiftAction> implements InterfaceC21107317c4<GiftBuffCardViewState, GiftAction> {
    public SelectedStatus A;
    public final InterfaceC21218017tv B;
    public LocateGiftInfo C;
    public final Set<BaseMVIDataStore<?>> D;
    public final C1645770sou u;
    public final GiftExtraRepo v;
    public final C1647460srd w;
    public final GiftMVIMarketingUseCase x;
    public final GiftDialogStateDataStore y;
    public long z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.D;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftBuffCardViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(97);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LIZLLL(C21116517dY<GiftBuffCardViewState, InterfaceC21102317bG, GiftAction> c21116517dY) {
        Intrinsics.checkNotNullParameter(c21116517dY, "<this>");
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 360);
        HashMap map = c21116517dY.LIZ;
        C21116617dZ c21116617dZ = new C21116617dZ();
        aLambdaS916S0100000_32.invoke(c21116617dZ);
        map.put(GiftBuffCardBusinessState.Idle.class, c21116617dZ.LIZ);
        ALambdaS916S0100000_32 aLambdaS916S0100000_322 = new ALambdaS916S0100000_32(this, 361);
        HashMap map2 = c21116517dY.LIZ;
        C21116617dZ c21116617dZ2 = new C21116617dZ();
        aLambdaS916S0100000_322.invoke(c21116617dZ2);
        map2.put(GiftBuffCardBusinessState.BuffSelected.class, c21116617dZ2.LIZ);
    }

    public static void LJJIJIL(GiftBuffCardViewState giftBuffCardViewState) {
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftBuffCardViewState.getBuffCardList();
        int i = 0;
        for (Object obj : (Iterable) abstractC21117617dj.LIZJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MVIState mVIState = (MVIState) obj;
            try {
                new C1651970syu(0);
                C1651970syu.LJIIIZ(((GiftBuffCardItem) mVIState).getSelected(), Boolean.FALSE);
                i = i2;
            } finally {
                if (!mVIState.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                }
            }
        }
    }

    public static boolean LJJIJLIJ(IGiftBuffInfo iGiftBuffInfo) throws NumberFormatException {
        int i;
        BuffLockInfo lockInfo = iGiftBuffInfo.getLockInfo();
        if ((lockInfo != null && lockInfo.getLocked()) || iGiftBuffInfo.getSweepLightImg() == null) {
            return false;
        }
        String str = C1649330sue.LJ().get(String.valueOf(iGiftBuffInfo.getBuffGiftId()));
        if (str != null) {
            i = Integer.parseInt(str);
            if (i >= 3) {
                return false;
            }
        } else {
            i = 0;
        }
        HashMap<String, String> mapLJ = C1649330sue.LJ();
        mapLJ.put(String.valueOf(iGiftBuffInfo.getBuffGiftId()), String.valueOf(i + 1));
        C1649330sue.LJJIFFI(mapLJ);
        return true;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftBuffCardViewState state = (GiftBuffCardViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LIZLLL(this.y.LJIIIZ(), this.x.LJIIIIZZ(), new ALambdaS642S0200000_32(this, state, 12));
    }

    public static IGiftBuffInfo LJJIJL(C1651970syu c1651970syu, GiftBuffCardViewState giftBuffCardViewState, int i) {
        AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
        InterfaceC21118117do<GiftBuffCardViewState, GiftBuffCardItem> buffCardList = giftBuffCardViewState.getBuffCardList();
        abstractC1652570szs.getClass();
        return (IGiftBuffInfo) AbstractC1652570szs.LIZIZ(((GiftBuffCardItem) AbstractC1652270szO.LIZJ(buffCardList).get(i)).getBuffInfo());
    }

    public static void LJJJ(C1651970syu c1651970syu, GiftBuffCardViewState giftBuffCardViewState, int i) {
        LJJIJIL(giftBuffCardViewState);
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftBuffCardViewState.getBuffCardList();
        MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(i);
        try {
            new C1651970syu(0);
            C1651970syu.LJIIIZ(((GiftBuffCardItem) mVIState).getSelected(), Boolean.TRUE);
            InterfaceC21118517ds<GiftBuffCardViewState, Integer> selectedPosition = giftBuffCardViewState.getSelectedPosition();
            Integer numValueOf = Integer.valueOf(i);
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(selectedPosition, numValueOf);
        } finally {
            if (!mVIState.modifiedProperties.isEmpty()) {
                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
            }
        }
    }

    public final void LJJIL(C1651970syu<GiftBuffCardViewState> c1651970syu, GiftBuffCardViewState giftBuffCardViewState, int i) {
        IGiftBuffInfo iGiftBuffInfoLJJIJL = LJJIJL(c1651970syu, giftBuffCardViewState, i);
        String lockToast = iGiftBuffInfoLJJIJL.getLockToast();
        if (lockToast == null || lockToast.length() <= 0) {
            Object[] objArr = new Object[1];
            String name = null;
            IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(iGiftBuffInfoLJJIJL.getBuffGiftId(), null);
            if (iGiftLJIIIIZZ != null) {
                name = iGiftLJIIIIZZ.getName();
            }
            objArr[0] = name;
            lockToast = C1621630sBy.LJJIIJ(R.string.__res_0x7f119928, objArr);
        }
        C21198317qk.LIZIZ(lockToast, 0);
        this.u.LJJIJIL((C1651860syj) AbstractC1652570szs.LIZIZ(giftBuffCardViewState.getOriginGiftModel()), iGiftBuffInfoLJJIJL, false, DIYCardSelectType.CLICK_SELECT.ordinal(), false, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c5 A[Catch: all -> 0x02c9, LOOP:0: B:47:0x01bf->B:49:0x01c5, LOOP_END, TryCatch #1 {all -> 0x02c9, blocks: (B:46:0x01ae, B:47:0x01bf, B:49:0x01c5, B:50:0x01d9, B:52:0x01e0, B:54:0x01e8, B:57:0x01f0, B:58:0x01f5, B:60:0x01fb, B:62:0x0203, B:63:0x0206, B:65:0x0256, B:68:0x025f, B:70:0x0280, B:73:0x0288, B:76:0x02b8, B:78:0x02c0), top: B:101:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01fb A[Catch: all -> 0x02c9, TryCatch #1 {all -> 0x02c9, blocks: (B:46:0x01ae, B:47:0x01bf, B:49:0x01c5, B:50:0x01d9, B:52:0x01e0, B:54:0x01e8, B:57:0x01f0, B:58:0x01f5, B:60:0x01fb, B:62:0x0203, B:63:0x0206, B:65:0x0256, B:68:0x025f, B:70:0x0280, B:73:0x0288, B:76:0x02b8, B:78:0x02c0), top: B:101:0x01ae }] */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(X.C21102717bK r24, com.bytedance.android.anya.MVIState r25, X.InterfaceC289520BGh r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBuffCardViewModel.LJJI(X.17bK, com.bytedance.android.anya.MVIState, X.0BGh):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        LJJIJIL(r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f7 A[LOOP:3: B:67:0x01f1->B:69:0x01f7, LOOP_END] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C1651970syu r20, com.bytedance.android.anya.MVIState r21, X.InterfaceC289520BGh r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBuffCardViewModel.LJJII(X.0syu, com.bytedance.android.anya.MVIState, X.0BGh):void");
    }

    public final void LJJIZ(C1651970syu<GiftBuffCardViewState> c1651970syu, GiftBuffCardViewState giftBuffCardViewState, C1651860syj c1651860syj, SelectedStatus selectedStatus, int i) throws Throwable {
        long jLongValue;
        IGiftBuffInfo iGiftBuffInfo;
        Integer numValueOf;
        String strValueOf;
        boolean z;
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        List<IGiftBuffInfo> giftBuffInfos;
        int iIntValue2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl12;
        Long longOrNull;
        String str = C1649330sue.LIZLLL().get(String.valueOf(c1651860syj.LIZ.getId()));
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = this.v.LJIIJ(c1651860syj.LIZ.getId());
        int i2 = 0;
        if (giftExtraInfoLJIIJ != null && (giftBuffInfos = giftExtraInfoLJIIJ.getGiftBuffInfos()) != null) {
            iGiftBuffInfo = null;
            for (IGiftBuffInfo iGiftBuffInfo2 : giftBuffInfos) {
                BuffLockInfo lockInfo = iGiftBuffInfo2.getLockInfo();
                if (lockInfo != null && lockInfo.getLocked()) {
                    InterfaceC21218017tv interfaceC21218017tv = this.B;
                    GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                    if (giftContextLIZIZ != null && (interfaceC1162204ZtDl12 = giftContextLIZIZ.Dl1()) != null) {
                        iIntValue2 = interfaceC1162204ZtDl12.getValue().intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (C21219017u5.LIZ(interfaceC21218017tv, iIntValue2)) {
                    }
                }
                IGiftBuffInfo.Companion.getClass();
                if (IGiftBuffInfo.Companion.LIZ(i, iGiftBuffInfo2) != 0) {
                    iGiftBuffInfo = iGiftBuffInfo2;
                }
            }
        } else {
            iGiftBuffInfo = null;
        }
        int iOrdinal = DIYCardSelectType.DEFAULT_SELECT.ordinal();
        if (selectedStatus == SelectedStatus.LOCATE && this.C.getBuffLevel() != 0) {
            strValueOf = String.valueOf(this.C.getBuffLevel());
            z = true;
        } else {
            if (C1649330sue.LIZJ().get(String.valueOf(c1651860syj.LIZ.getId())) != null && (iGiftBuffInfo == null || iGiftBuffInfo.getStartTime() <= jLongValue)) {
                strValueOf = C1649330sue.LIZJ().get(String.valueOf(c1651860syj.LIZ.getId()));
            } else {
                iOrdinal = DIYCardSelectType.RECOMMEND_SELECT.ordinal();
                if (iGiftBuffInfo != null) {
                    numValueOf = Integer.valueOf(iGiftBuffInfo.getBuffLevel());
                } else {
                    numValueOf = null;
                }
                strValueOf = String.valueOf(numValueOf);
            }
            z = false;
        }
        if (iGiftBuffInfo != null && !z) {
            strValueOf = Integer.valueOf(iGiftBuffInfo.getBuffLevel()).toString();
            if (strValueOf == null) {
                strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            iOrdinal = DIYCardSelectType.RECOMMEND_SELECT.ordinal();
        }
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftBuffCardViewState.getBuffCardList();
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        for (Object obj : (Iterable) abstractC21117617dj.LIZJ()) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MVIState mVIState = (MVIState) obj;
            try {
                new C1651970syu(i2);
                GiftBuffCardItem giftBuffCardItem = (GiftBuffCardItem) mVIState;
                if (Intrinsics.areEqual(String.valueOf(((IGiftBuffInfo) AbstractC1652570szs.LIZIZ(giftBuffCardItem.getBuffInfo())).getBuffLevel()), strValueOf)) {
                    BuffLockInfo lockInfo2 = ((IGiftBuffInfo) AbstractC1652570szs.LIZIZ(giftBuffCardItem.getBuffInfo())).getLockInfo();
                    if (lockInfo2 != null && lockInfo2.getLocked()) {
                        InterfaceC21218017tv interfaceC21218017tv2 = this.B;
                        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                        if (giftContextLIZIZ2 != null && (interfaceC1162204ZtDl1 = giftContextLIZIZ2.Dl1()) != null) {
                            iIntValue = interfaceC1162204ZtDl1.getValue().intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (C21219017u5.LIZ(interfaceC21218017tv2, iIntValue)) {
                        }
                    }
                    try {
                        C1651970syu.LJIIIZ(giftBuffCardItem.getSelected(), Boolean.TRUE);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        this.u.LJJIJIL(c1651860syj, (IGiftBuffInfo) AbstractC1652570szs.LIZIZ(giftBuffCardItem.getBuffInfo()), false, iOrdinal, true, i5);
                        i4 = i5;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!mVIState.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i5);
                        }
                        throw th;
                    }
                }
                if (!mVIState.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i5);
                }
                i3 = -1;
                i5 = i6;
                i2 = 0;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        if (i4 != i3) {
            InterfaceC21118517ds<GiftBuffCardViewState, Integer> selectedPosition = giftBuffCardViewState.getSelectedPosition();
            Integer numValueOf2 = Integer.valueOf(i4);
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(selectedPosition, numValueOf2);
            if (i4 != i3) {
                return;
            }
        }
        if (this.C.getBuffLevel() != 0) {
            String jumpSchema = this.C.getJumpSchema();
            if (jumpSchema.length() > 0) {
                InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
                Context contextLJI = C1621630sBy.LJI();
                Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                interfaceC824070WEg.S(contextLJI, jumpSchema);
            }
        }
    }

    public GiftMVIBuffCardViewModel(LocateGiftInfo locateGiftInfo, C1645770sou logService, GiftExtraRepo giftExtraRepo, C1647460srd internalScopeService, GiftMVIMarketingUseCase giftMarketingUseCase, GiftDialogStateDataStore giftDialogStateDataStore) {
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(internalScopeService, "internalScopeService");
        Intrinsics.checkNotNullParameter(giftMarketingUseCase, "giftMarketingUseCase");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        this.u = logService;
        this.v = giftExtraRepo;
        this.w = internalScopeService;
        this.x = giftMarketingUseCase;
        this.y = giftDialogStateDataStore;
        this.z = -1L;
        this.A = SelectedStatus.CLICK;
        this.B = C1652140szB.LIZ();
        this.C = locateGiftInfo;
        this.D = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{giftMarketingUseCase, giftDialogStateDataStore});
    }
}
