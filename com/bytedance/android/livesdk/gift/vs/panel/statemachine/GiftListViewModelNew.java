package com.bytedance.android.livesdk.gift.vs.panel.statemachine;

import X.AbstractC1647960ssR;
import X.AbstractC1648580stR;
import X.AbstractC909630Zfa;
import X.C1486800ogV;
import X.C15979067i;
import X.C1641980sin;
import X.C1643280skt;
import X.C1643530slI;
import X.C1644670sn8;
import X.C1646420spx;
import X.C1647940ssP;
import X.C1647950ssQ;
import X.C1647990ssU;
import X.C1648030ssY;
import X.C1648050ssa;
import X.C1648220ssr;
import X.C1648290ssy;
import X.C1648510stK;
import X.C1648840str;
import X.C1650120svv;
import X.C2481609hD;
import X.C391701Xk;
import X.InterfaceC1162204Zt;
import X.InterfaceC15980067j;
import X.InterfaceC1628450sMy;
import X.InterfaceC1638720sdX;
import X.InterfaceC1640640sgd;
import X.InterfaceC1641350shm;
import X.InterfaceC1641580si9;
import X.InterfaceC1642450sjY;
import X.InterfaceC1648080ssd;
import X.InterfaceC1651560syF;
import X.InterfaceC1702306eo;
import Y.AComparatorS83S0000000_32;
import Y.AConsumerS119S0100000_32;
import android.util.LongSparseArray;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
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
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.vs.panel.statemachine.GiftListViewModelNew;
import com.bytedance.android.livesdk.message.model.IGiftUpdateMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftListViewModelNew extends AbsGiftStateMachineViewModel {
    public final DataCenter e;
    public final C1647940ssP f;
    public final Map<IGiftPage, LongSparseArray<Integer>> g;
    public final GiftListViewModelNew$mSyncGiftListCallback$1 h;
    public final C1648050ssa i;
    public IBaseUser j;
    public final Function1<AbstractC909630Zfa<? extends AbstractC1647960ssR, ? extends GiftStateMachineConfig.Event, ? extends AbstractC1648580stR>, Unit> k;
    public final StateMachine<AbstractC1647960ssR, GiftStateMachineConfig.Event, AbstractC1648580stR> l;

    public final List<IGiftPage> LJFF() {
        List<IGiftPage> listLIZ = this.l.LIZIZ().LIZ();
        if (listLIZ == null) {
            return new ArrayList();
        }
        return listLIZ;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZ() {
        super.LIZ();
        PropManager propManagerLIZIZ = PropManager.LIZIZ();
        C1648050ssa c1648050ssa = this.i;
        if (c1648050ssa != null) {
            if (((ArrayList) propManagerLIZIZ.LIZIZ).contains(c1648050ssa)) {
                ((ArrayList) propManagerLIZIZ.LIZIZ).remove(c1648050ssa);
                return;
            }
            return;
        }
        propManagerLIZIZ.getClass();
    }

    /* renamed from: com.bytedance.android.livesdk.gift.vs.panel.statemachine.GiftListViewModelNew$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, GiftListViewModelNew.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            this.receiver.getClass();
            if ((interfaceC1638720sdX instanceof IGiftUpdateMessage) && ((IGiftUpdateMessage) interfaceC1638720sdX).getUpdateType() == 1) {
                C1644670sn8.LJFF(new C1647990ssU(false, true, 5, false));
            }
        }
    }

    public final void LJII(List list) {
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
        this.l.transition(new C1648030ssY(arrayList), null);
    }

    public final List<AbsPanel<?>> LIZLLL(int i) {
        List<AbsPanel<?>> list;
        List<IGiftPage> listLIZ = this.l.LIZIZ().LIZ();
        if (i == 5) {
            return this.l.LIZIZ().LIZJ();
        }
        if (listLIZ != null) {
            for (IGiftPage iGiftPage : listLIZ) {
                if (iGiftPage.getPageType() == i) {
                    Map<Integer, List<AbsPanel<?>>> map = this.l.LIZIZ().LIZIZ().get(iGiftPage);
                    if (map == null || (list = map.get(Integer.valueOf(C1648290ssy.LJIILL(i)))) == null) {
                        return new ArrayList();
                    }
                    return list;
                }
            }
        }
        return new ArrayList();
    }

    public final void LJIILIIL(int i) {
        boolean zBooleanValue;
        int i2;
        long jLJ;
        String secUid;
        Boolean bool;
        DataCenter dataCenter = this.e;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
        if (iRoomLJIIIIZZ == null) {
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        String secUid2 = "";
        Episode episodeUV0 = null;
        if (C1641980sin.LJIIL(C1648290ssy.LJIIZILJ())) {
            this.j = C1648290ssy.LJIIZILJ();
            GiftManagerKt giftManagerKt = GiftManagerKt.LIZ;
            GiftListViewModelNew$mSyncGiftListCallback$1 giftListViewModelNew$mSyncGiftListCallback$1 = this.h;
            long id = iRoomLJIIIIZZ.getId();
            IBaseUser iBaseUser = this.j;
            if (iBaseUser != null) {
                jLJ = C1641980sin.LJ(iBaseUser);
            } else {
                jLJ = 0;
            }
            if (iRoomLJIIIIZZ.getOwner() != null) {
                IBaseUser owner = iRoomLJIIIIZZ.getOwner();
                if (owner != null) {
                    secUid2 = owner.getSecUid();
                } else {
                    secUid2 = null;
                }
            }
            IBaseUser iBaseUser2 = this.j;
            if (iBaseUser2 != null) {
                secUid = iBaseUser2.getSecUid();
            } else {
                secUid = null;
            }
            if (interfaceC1640640sgd != null) {
                episodeUV0 = interfaceC1640640sgd.UV0();
            }
            giftManagerKt.getClass();
            GiftManagerKt.LJJIJIL(giftListViewModelNew$mSyncGiftListCallback$1, id, jLJ, 4, i, zBooleanValue, secUid2, secUid, episodeUV0);
            return;
        }
        if (iRoomLJIIIIZZ.getOwner() != null) {
            IBaseUser owner2 = iRoomLJIIIIZZ.getOwner();
            if (owner2 != null) {
                secUid2 = owner2.getSecUid();
            } else {
                secUid2 = null;
            }
        }
        if (GiftUtilsKt.LJIJI()) {
            i2 = 16;
        } else if (GiftUtilsKt.LJIJ()) {
            i2 = 32;
        } else if (GiftUtilsKt.LJIIZILJ()) {
            i2 = 64;
        } else if (C1648290ssy.LJIJ()) {
            i2 = 512;
        } else if (C1648290ssy.LJIJI()) {
            i2 = 1024;
        } else {
            i2 = 1;
        }
        GiftManagerKt giftManagerKt2 = GiftManagerKt.LIZ;
        GiftListViewModelNew$mSyncGiftListCallback$1 giftListViewModelNew$mSyncGiftListCallback$12 = this.h;
        long id2 = iRoomLJIIIIZZ.getId();
        long id3 = iRoomLJIIIIZZ.getId();
        if (interfaceC1640640sgd != null) {
            episodeUV0 = interfaceC1640640sgd.UV0();
        }
        giftManagerKt2.getClass();
        String str = secUid2;
        GiftManagerKt.LJJIJIL(giftListViewModelNew$mSyncGiftListCallback$12, id2, id3, i2, i, zBooleanValue, str, str, episodeUV0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0308, code lost:
    
        if (new java.util.ArrayList().isEmpty() == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x031c, code lost:
    
        if (com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJJ().isEmpty() == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x032d, code lost:
    
        if (com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJIIIZ().isEmpty() == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x033e, code lost:
    
        if (com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJIIJ().isEmpty() == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0356, code lost:
    
        if (r1.isEmpty() == false) goto L152;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0162  */
    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event r21) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.vs.panel.statemachine.GiftListViewModelNew.LIZJ(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig$Event):void");
    }

    public final boolean LJIIJ(long j, AbsPanel.GiftPanelSelectType giftPanelSelectType) {
        if (C1646420spx.LIZIZ() == 1 || C1646420spx.LIZIZ() == 3) {
            for (C1648220ssr c1648220ssr : this.l.LIZIZ().LIZJ()) {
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

    public final List LJIIJJI(int i, List list, boolean z) {
        List mutableList;
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (z) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS83S0000000_32(5));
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
            List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS83S0000000_32(6));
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0ssa, java.lang.Object] */
    public GiftListViewModelNew(C1647940ssP giftViewModelManager, LifecycleOwner owner, DataCenter dataCenter) {
        Disposable disposableSubscribe;
        super(owner);
        Intrinsics.checkNotNullParameter(giftViewModelManager, "giftViewModelManager");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.e = dataCenter;
        this.f = giftViewModelManager;
        this.g = new HashMap();
        this.h = new GiftListViewModelNew$mSyncGiftListCallback$1(this);
        ?? r2 = new InterfaceC1648080ssd() { // from class: X.0ssa
            @Override // X.InterfaceC1648080ssd
            public final void LIZIZ() {
                this.LIZ.LJII(new ArrayList());
            }

            @Override // X.InterfaceC1648080ssd
            public final void LIZ(List list) {
                GiftListViewModelNew giftListViewModelNew = this.LIZ;
                if (list == null) {
                    list = new ArrayList();
                }
                giftListViewModelNew.LJII(list);
            }
        };
        this.i = r2;
        PropManager propManagerLIZIZ = PropManager.LIZIZ();
        if (!((ArrayList) propManagerLIZIZ.LIZIZ).contains(r2)) {
            ((ArrayList) propManagerLIZIZ.LIZIZ).add(r2);
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1628450sMy interfaceC1628450sMy = (InterfaceC1628450sMy) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        if (interfaceC1628450sMy != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1628450sMy.i91(C2481609hD.LJJIIZ, false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS119S0100000_32((Function1) new AnonymousClass1(this), 246))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.d);
            }
        }
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 444);
        this.k = aLambdaS916S0100000_32;
        this.l = GiftStateMachineConfig.LIZIZ(aLambdaS916S0100000_32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v66, types: [com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.bytedance.android.livesdk.gift.vs.panel.statemachine.GiftListViewModelNew] */
    public final void LJIIIIZZ(List list, Function1 function1, boolean z) {
        boolean zBooleanValue;
        Map<GiftPluginType, InterfaceC1642450sjY> mapLIZJ;
        IGiftPage next;
        Map<Integer, List<AbsPanel<?>>> map;
        List<AbsPanel<?>> list2;
        Map<GiftPluginType, InterfaceC1642450sjY> mapLIZJ2;
        GiftContext giftContextLIZIZ;
        InterfaceC1702306eo<Map<Long, C1643530slI>> interfaceC1702306eoLl1;
        Map<Long, C1643530slI> value;
        Boolean bool;
        Function1 function12 = null;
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
            mapLIZJ = interfaceC1641350shmLIZJ.LIZJ();
        } else {
            mapLIZJ = null;
        }
        Iterator it = list.iterator();
        int size = -1;
        while (it.hasNext()) {
            IGiftPage iGiftPage = (IGiftPage) it.next();
            if (!Lists.isEmpty(iGiftPage.getGifts())) {
                List<? extends IGift> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) iGiftPage.getGifts());
                C1647940ssP c1647940ssP = this.f;
                IBaseUser iBaseUserLJIIZILJ = C1648290ssy.LJIIZILJ();
                c1647940ssP.getClass();
                if (!C1641980sin.LJIIJJI(iBaseUserLJIIZILJ) && !C1648290ssy.LIZ(4)) {
                    GiftManagerKt.LIZ.getClass();
                    if (!GiftUtilsKt.LJIJJLI()) {
                        C1643280skt.LIZLLL(mutableList, zBooleanValue, function12);
                    } else if (mutableList != null) {
                        GiftManagerKt.LJII(mutableList, zBooleanValue);
                        Iterator<? extends IGift> it2 = mutableList.iterator();
                        while (it2.hasNext()) {
                            IGift next2 = it2.next();
                            Intrinsics.checkNotNull(next2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                            if (!next2.isForLinkMic()) {
                                it2.remove();
                            }
                        }
                    }
                    iGiftPage.getPageType();
                } else {
                    GiftManagerKt.LIZ.getClass();
                    GiftManagerKt.LJII(mutableList, zBooleanValue);
                    iGiftPage.getPageType();
                }
                GiftManagerKt.LIZ.getClass();
                GiftManagerKt.LJI(mutableList);
                GiftManagerKt.LJFF(mutableList);
                GiftManagerKt.LIZLLL(mutableList);
                GiftManagerKt.LJ(mutableList);
                iGiftPage.setGifts(mutableList);
                if (mapLIZJ != null) {
                    Iterator<InterfaceC1642450sjY> it3 = mapLIZJ.values().iterator();
                    while (it3.hasNext()) {
                        it3.next().LJIIZILJ(iGiftPage);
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
                        if (interfaceC1641350shmLIZJ2 != null && (mapLIZJ2 = interfaceC1641350shmLIZJ2.LIZJ()) != null) {
                            Iterator<InterfaceC1642450sjY> it4 = mapLIZJ2.values().iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    break;
                                }
                                ?? LJIILLIIL = it4.next().LJIILLIIL(iGift2);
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
                    pairArr[1] = TuplesKt.to(1, LJIIJJI(size, arrayList, true));
                    pairArr[2] = TuplesKt.to(2, LJIIJJI(size, arrayList, z2));
                    map2.put(iGiftPage, MapsKt__MapsKt.hashMapOf(pairArr));
                    if (iGiftPage.getDisplay()) {
                        c1647950ssQ.LIZLLL.add(arrayList);
                        c1647950ssQ.LJ.put(Integer.valueOf(iGiftPage.getPageType()), Integer.valueOf(c1647950ssQ.LIZLLL.size() - 1));
                    }
                    Map<IGiftPage, Map<Integer, List<AbsPanel<?>>>> mapLIZIZ = this.l.LIZIZ().LIZIZ();
                    Set<IGiftPage> setKeySet = mapLIZIZ.keySet();
                    ((HashMap) this.g).clear();
                    Iterator<IGiftPage> it5 = setKeySet.iterator();
                    while (it5.hasNext() && (map = mapLIZIZ.get((next = it5.next()))) != null && (list2 = map.get(Integer.valueOf(C1648290ssy.LJIILL(next.getPageType())))) != null) {
                        if (!Lists.isEmpty(list2)) {
                            LongSparseArray longSparseArray = new LongSparseArray();
                            int size2 = list2.size();
                            for (int i = 0; i < size2; i++) {
                                AbsPanel<?> absPanel = list2.get(i);
                                if (absPanel.LJII instanceof IGift) {
                                    longSparseArray.append(absPanel.LIZJ(), Integer.valueOf(i + 1));
                                }
                            }
                            ((HashMap) this.g).put(next, longSparseArray);
                        }
                    }
                    function12 = null;
                    z2 = false;
                }
            }
        }
        c1647950ssQ.LJ.put(5, Integer.valueOf(c1647950ssQ.LIZLLL.size()));
        int pageType = 0;
        C1647950ssQ c1647950ssQLIZ = C1647950ssQ.LIZ(c1647950ssQ, list, this.l.LIZIZ().LIZJ(), false, 58);
        if (C1648290ssy.LJFF() == 0) {
            IGiftPage iGiftPage2 = (IGiftPage) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (iGiftPage2 != null) {
                pageType = iGiftPage2.getPageType();
            }
            C1644670sn8.LJFF(new C1648510stK(true, pageType, 20));
        }
        function1.invoke(c1647950ssQLIZ);
    }

    public final boolean LJIIIZ(long j, AbsPanel.GiftPanelSelectType giftPanelSelectType, int i, boolean z, boolean z2) {
        Map<Integer, List<AbsPanel<?>>> map;
        List<AbsPanel<?>> list;
        InterfaceC1162204Zt<C391701Xk> interfaceC1162204ZtAl1;
        Map<IGiftPage, Map<Integer, List<AbsPanel<?>>>> mapLIZIZ = this.l.LIZIZ().LIZIZ();
        List<IGiftPage> listLIZ = this.l.LIZIZ().LIZ();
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
