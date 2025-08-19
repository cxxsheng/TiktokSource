package com.bytedance.android.livesdk.gift.platform.format.panel.statemachine;

import X.AbstractC1647960ssR;
import X.AbstractC1648580stR;
import X.AbstractC909630Zfa;
import X.C07VH;
import X.C1643530slI;
import X.C1644670sn8;
import X.C1646420spx;
import X.C1647950ssQ;
import X.C1648030ssY;
import X.C1648040ssZ;
import X.C1648220ssr;
import X.C1648510stK;
import X.C1648520stL;
import X.C1648840str;
import X.C1650120svv;
import X.C391701Xk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1641350shm;
import X.InterfaceC1642450sjY;
import X.InterfaceC1648080ssd;
import X.InterfaceC1651560syF;
import X.InterfaceC1702306eo;
import Y.AComparatorS83S0000000_32;
import android.content.Context;
import android.util.LongSparseArray;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.manager.PropManager;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftListViewModel;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FormatGiftListViewModel extends AbsGiftStateMachineViewModel implements C07VH {
    public final DataCenter e;
    public final Map<IGiftPage, LongSparseArray<Integer>> f;
    public final FormatGiftListViewModel$mSyncGiftListCallback$1 g;
    public final C1648040ssZ h;
    public final Function1<AbstractC909630Zfa<? extends AbstractC1647960ssR, ? extends GiftStateMachineConfig.Event, ? extends AbstractC1648580stR>, Unit> i;
    public final StateMachine<AbstractC1647960ssR, GiftStateMachineConfig.Event, AbstractC1648580stR> j;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LIZ();
    }

    public final List<IGiftPage> LJFF() {
        List<IGiftPage> listLIZ = this.j.LIZIZ().LIZ();
        if (listLIZ == null) {
            return new ArrayList();
        }
        return listLIZ;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZ() {
        super.LIZ();
        PropManager propManagerLIZIZ = PropManager.LIZIZ();
        C1648040ssZ c1648040ssZ = this.h;
        if (c1648040ssZ != null) {
            if (((ArrayList) propManagerLIZIZ.LIZIZ).contains(c1648040ssZ)) {
                ((ArrayList) propManagerLIZIZ.LIZIZ).remove(c1648040ssZ);
                return;
            }
            return;
        }
        propManagerLIZIZ.getClass();
    }

    public final void LJII() {
        List<IGift> gifts;
        IGift iGift;
        IGiftPage iGiftPage = (IGiftPage) CollectionsKt___CollectionsKt.getOrNull(LJFF(), 0);
        if (iGiftPage != null && (gifts = iGiftPage.getGifts()) != null && (iGift = (IGift) CollectionsKt___CollectionsKt.getOrNull(gifts, 0)) != null) {
            LJIIJ(iGift.getId(), AbsPanel.GiftPanelSelectType.DEFAULT_SELECTED, 0, false, false);
        }
    }

    public final void LJIIIIZZ(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IProp iProp = (IProp) it.next();
            if (iProp.getCount() > 0 || iProp.getPropType() == 4) {
                if (iProp.isDisplayedOnPanel()) {
                    arrayList.add(new C1648220ssr(iProp));
                }
            }
        }
        this.j.transition(new C1648030ssY(arrayList), null);
    }

    public final List<AbsPanel<?>> LIZLLL(int i) {
        List<AbsPanel<?>> list;
        List<IGiftPage> listLIZ = this.j.LIZIZ().LIZ();
        if (i == 5) {
            return this.j.LIZIZ().LIZJ();
        }
        if (listLIZ != null) {
            for (IGiftPage iGiftPage : listLIZ) {
                if (iGiftPage.getPageType() == i) {
                    Map<Integer, List<AbsPanel<?>>> map = this.j.LIZIZ().LIZIZ().get(iGiftPage);
                    if (map == null || (list = map.get(Integer.valueOf(C1648520stL.LJIIJ(i)))) == null) {
                        return new ArrayList();
                    }
                    return list;
                }
            }
        }
        return new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x017d  */
    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event r18) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftListViewModel.LIZJ(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig$Event):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ssZ] */
    public FormatGiftListViewModel(Context context, DataCenter dataCenter) {
        super((LifecycleOwner) context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = dataCenter;
        this.f = new HashMap();
        this.g = new FormatGiftListViewModel$mSyncGiftListCallback$1(this);
        this.h = new InterfaceC1648080ssd() { // from class: X.0ssZ
            @Override // X.InterfaceC1648080ssd
            public final void LIZIZ() {
                this.LIZ.LJIIIIZZ(new ArrayList());
            }

            @Override // X.InterfaceC1648080ssd
            public final void LIZ(List list) {
                FormatGiftListViewModel formatGiftListViewModel = this.LIZ;
                if (list == null) {
                    list = new ArrayList();
                }
                formatGiftListViewModel.LJIIIIZZ(list);
            }
        };
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 429);
        this.i = aLambdaS916S0100000_32;
        this.j = GiftStateMachineConfig.LIZIZ(aLambdaS916S0100000_32);
    }

    public final boolean LJIIJJI(long j, AbsPanel.GiftPanelSelectType giftPanelSelectType) {
        if (C1646420spx.LIZIZ() == 1 || C1646420spx.LIZIZ() == 3) {
            for (C1648220ssr c1648220ssr : this.j.LIZIZ().LIZJ()) {
                T t2 = c1648220ssr.LJII;
                if (t2 != 0) {
                    Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp");
                    IProp iProp = (IProp) t2;
                    if (iProp.getGift() != null && iProp.getGift().getId() > 0 && iProp.getGift().getId() == j && iProp.getCount() > 0) {
                        C1644670sn8.LJFF(new C1648510stK(true, 5, 28));
                        C1644670sn8.LJFF(new C1650120svv(c1648220ssr, giftPanelSelectType, false, false));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final List LJIILIIL(int i, List list, boolean z) {
        List mutableList;
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (z) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS83S0000000_32(3));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSortedWith) {
                T t2 = ((AbsPanel) obj).LJII;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                if (((IGift) t2).getType() != 3) {
                    arrayList.add(obj);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS83S0000000_32(4));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listSortedWith2) {
                T t3 = ((AbsPanel) obj2).LJII;
                Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                if (((IGift) t3).getType() != 3) {
                    arrayList2.add(obj2);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        }
        if (orNull != null) {
            mutableList.add(i, orNull);
        }
        return mutableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v63, types: [com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftListViewModel] */
    public final void LJIIIZ(List list, Function1 function1, boolean z) {
        boolean zBooleanValue;
        IGiftPage next;
        Map<Integer, List<AbsPanel<?>>> map;
        List<AbsPanel<?>> list2;
        Map<GiftPluginType, InterfaceC1642450sjY> mapLIZJ;
        GiftContext giftContextLIZIZ;
        InterfaceC1702306eo<Map<Long, C1643530slI>> interfaceC1702306eoLl1;
        Map<Long, C1643530slI> value;
        Boolean bool;
        Map<GiftPluginType, InterfaceC1642450sjY> mapLIZJ2 = null;
        C1647950ssQ c1647950ssQ = new C1647950ssQ(null, 63);
        DataCenter dataCenter = this.e;
        boolean z2 = false;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
        if (interfaceC1641350shmLIZJ != null) {
            mapLIZJ2 = interfaceC1641350shmLIZJ.LIZJ();
        }
        Iterator it = list.iterator();
        int size = -1;
        while (it.hasNext()) {
            IGiftPage iGiftPage = (IGiftPage) it.next();
            if (!Lists.isEmpty(iGiftPage.getGifts())) {
                List<? extends IGift> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) iGiftPage.getGifts());
                GiftManagerKt.LIZ.getClass();
                GiftManagerKt.LJII(mutableList, zBooleanValue);
                iGiftPage.getPageType();
                GiftManagerKt.LJI(mutableList);
                GiftManagerKt.LJFF(mutableList);
                GiftManagerKt.LIZLLL(mutableList);
                GiftManagerKt.LJ(mutableList);
                iGiftPage.setGifts(mutableList);
                if (mapLIZJ2 != null) {
                    Iterator<InterfaceC1642450sjY> it2 = mapLIZJ2.values().iterator();
                    while (it2.hasNext()) {
                        it2.next().LJIIZILJ(iGiftPage);
                    }
                }
                if (iGiftPage.getPageType() != 5) {
                    ArrayList arrayList = new ArrayList();
                    for (IGift iGift : iGiftPage.getGifts()) {
                        Intrinsics.checkNotNullExpressionValue(iGift, "next(...)");
                        IGift iGift2 = iGift;
                        if (!z && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1702306eoLl1 = giftContextLIZIZ.ll1()) != null && (value = interfaceC1702306eoLl1.getValue()) != null) {
                            value.put(Long.valueOf(iGift2.getId()), new C1643530slI(iGift2.getGiftTip()));
                        }
                        C1648840str c1648840strLJIIJJI = ((InterfaceC1651560syF) C1644670sn8.LIZ().LIZLLL(InterfaceC1651560syF.class)).LJIIJJI(iGift2);
                        InterfaceC1641350shm interfaceC1641350shmLIZJ2 = C1644670sn8.LIZJ(z2);
                        if (interfaceC1641350shmLIZJ2 != null && (mapLIZJ = interfaceC1641350shmLIZJ2.LIZJ()) != null) {
                            Iterator<InterfaceC1642450sjY> it3 = mapLIZJ.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ?? LJIILLIIL = it3.next().LJIILLIIL(iGift2);
                                if (LJIILLIIL != 0) {
                                    c1648840strLJIIJJI = LJIILLIIL;
                                    break;
                                }
                            }
                        }
                        iGiftPage.getPageType();
                        c1648840strLJIIJJI.getClass();
                        if (iGift2.getType() == 3) {
                            size = arrayList.size();
                        }
                        arrayList.add(c1648840strLJIIJJI);
                    }
                    Map<IGiftPage, Map<Integer, List<AbsPanel<?>>>> map2 = c1647950ssQ.LIZIZ;
                    Pair[] pairArr = new Pair[3];
                    pairArr[z2 ? 1 : 0] = TuplesKt.to(Integer.valueOf(z2 ? 1 : 0), arrayList);
                    pairArr[1] = TuplesKt.to(1, LJIILIIL(size, arrayList, true));
                    pairArr[2] = TuplesKt.to(2, LJIILIIL(size, arrayList, z2));
                    map2.put(iGiftPage, MapsKt__MapsKt.hashMapOf(pairArr));
                    if (iGiftPage.getDisplay()) {
                        c1647950ssQ.LIZLLL.add(arrayList);
                        c1647950ssQ.LJ.put(Integer.valueOf(iGiftPage.getPageType()), Integer.valueOf(c1647950ssQ.LIZLLL.size() - 1));
                    }
                    Map<IGiftPage, Map<Integer, List<AbsPanel<?>>>> mapLIZIZ = this.j.LIZIZ().LIZIZ();
                    Set<IGiftPage> setKeySet = mapLIZIZ.keySet();
                    ((HashMap) this.f).clear();
                    Iterator<IGiftPage> it4 = setKeySet.iterator();
                    while (it4.hasNext() && (map = mapLIZIZ.get((next = it4.next()))) != null && (list2 = map.get(Integer.valueOf(C1648520stL.LJIIJ(next.getPageType())))) != null) {
                        if (!Lists.isEmpty(list2)) {
                            LongSparseArray longSparseArray = new LongSparseArray();
                            int size2 = list2.size();
                            for (int i = 0; i < size2; i++) {
                                AbsPanel<?> absPanel = list2.get(i);
                                if (absPanel.LJII instanceof IGift) {
                                    longSparseArray.append(absPanel.LIZJ(), Integer.valueOf(i + 1));
                                }
                            }
                            ((HashMap) this.f).put(next, longSparseArray);
                        }
                    }
                    z2 = false;
                }
            }
        }
        c1647950ssQ.LJ.put(5, Integer.valueOf(c1647950ssQ.LIZLLL.size()));
        int pageType = 0;
        C1647950ssQ c1647950ssQLIZ = C1647950ssQ.LIZ(c1647950ssQ, list, this.j.LIZIZ().LIZJ(), false, 58);
        if (C1648520stL.LIZJ() == 0) {
            IGiftPage iGiftPage2 = (IGiftPage) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (iGiftPage2 != null) {
                pageType = iGiftPage2.getPageType();
            }
            C1644670sn8.LJFF(new C1648510stK(true, pageType, 20));
        }
        function1.invoke(c1647950ssQLIZ);
    }

    public final boolean LJIIJ(long j, AbsPanel.GiftPanelSelectType giftPanelSelectType, int i, boolean z, boolean z2) {
        Map<Integer, List<AbsPanel<?>>> map;
        List<AbsPanel<?>> list;
        InterfaceC1162204Zt<C391701Xk> interfaceC1162204ZtAl1;
        Map<IGiftPage, Map<Integer, List<AbsPanel<?>>>> mapLIZIZ = this.j.LIZIZ().LIZIZ();
        List<IGiftPage> listLIZ = this.j.LIZIZ().LIZ();
        if (listLIZ == null) {
            return false;
        }
        for (IGiftPage iGiftPage : listLIZ) {
            if (iGiftPage.getDisplay() && (map = mapLIZIZ.get(iGiftPage)) != null && (list = map.get(0)) != null) {
                for (AbsPanel<?> absPanel : list) {
                    T t2 = absPanel.LJII;
                    if (t2 instanceof IGift) {
                        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                        if (((IGift) t2).getId() == j) {
                            T t3 = absPanel.LJII;
                            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                            if (((IGift) t3).getType() == 3) {
                                return false;
                            }
                            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                            if (giftContextLIZIZ != null && (interfaceC1162204ZtAl1 = giftContextLIZIZ.al1()) != null) {
                                interfaceC1162204ZtAl1.setValue(new C391701Xk(j, i));
                            }
                            C1644670sn8.LJFF(new C1648510stK(false, iGiftPage.getPageType(), 22));
                            C1644670sn8.LJFF(new C1650120svv(absPanel, giftPanelSelectType, z, z2));
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
