package com.bytedance.android.livesdk.gift.platform.core.giftlist;

import X.C07VH;
import X.C1486800ogV;
import X.C15979067i;
import X.C1640570sgW;
import X.C1641000shD;
import X.C1641370sho;
import X.C1641900sif;
import X.C1642720sjz;
import X.C1643340skz;
import X.C1643510slG;
import X.C1643550slK;
import X.C1643690slY;
import X.C1643700slZ;
import X.C1643710sla;
import X.C1643760slf;
import X.C1643770slg;
import X.C1646420spx;
import X.C1646440spz;
import X.C1646450sq0;
import X.C1646760sqV;
import X.C1649700svF;
import X.C1650630swk;
import X.C17W3;
import X.C17ZJ;
import X.C17ZK;
import X.C646440PHb;
import X.InterfaceC1530005s7;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643320skx;
import X.InterfaceC1643670slW;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListCacheRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.IncrementalUpdatePanelGiftList;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftMostlyUsedStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateLoadMoreState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdatePanelGiftList;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsUtils;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes27.dex */
public final class GiftListPanelRepository implements C07VH, C17W3, InterfaceC1643670slW {
    public final InterfaceC1642330sjM a;
    public final GiftListCacheRepo b;
    public final InterfaceC1530005s7 c;
    public final InterfaceC1643320skx d;
    public final GiftListFilterService e;
    public final C1643770slg f;
    public final Map<ReceiverType, C1643710sla> g;
    public final Map<ReceiverType, List<C1643690slY>> h;
    public final Map<ReceiverType, Pair<C1643700slZ, Long>> i;
    public final Map<ReceiverType, List<C1643690slY>> j;
    public long k;
    public final Map<ReceiverType, Pair<String, List<C1643760slf>>> l;

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.InterfaceC1643670slW
    public final Map<ReceiverType, C1643710sla> gu0() {
        return this.g;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.e.j = null;
    }

    @Override // X.C17W3
    public final void LIZ() {
        if (C1646440spz.LJIIIIZZ().LIZIZ() == 2) {
            LJFF();
        }
    }

    public final long LIZIZ() {
        Object objLJFF;
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        Object objLJFF2 = null;
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, GiftListSortDataStore.class);
        } else {
            objLJFF = null;
        }
        GiftListSortDataStore giftListSortDataStore = (GiftListSortDataStore) objLJFF;
        if (giftListSortDataStore != null) {
            return giftListSortDataStore.q;
        }
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ, C1643550slK.class);
        }
        C1643550slK c1643550slK = (C1643550slK) objLJFF2;
        if (c1643550slK != null) {
            return c1643550slK.f;
        }
        return 0L;
    }

    @Override // X.C17W3
    public final void LJIILL() {
        if (C1646440spz.LJIIIIZZ().LIZIZ() == 1) {
            LJFF();
        }
        GiftListFilterService giftListFilterService = this.e;
        InterfaceC1642330sjM roomService = this.a;
        giftListFilterService.getClass();
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        boolean zLJ = C1641370sho.LJ();
        giftListFilterService.e = zLJ;
        giftListFilterService.a.f6549t = AssetsUtils.LIZIZ(zLJ);
        giftListFilterService.j = roomService.k6();
    }

    @Override // X.InterfaceC1643670slW
    public final void IZ0() {
        IRoomAuthStatus roomAuthStatus;
        int i;
        String secUid;
        IRoom room = this.a.k6();
        if (!((Boolean) C1646440spz.LJJIJL.getValue(null, C1646440spz.LIZ[35])).booleanValue() && (roomAuthStatus = room.getRoomAuthStatus()) != null && roomAuthStatus.isEnableGift() && !room.isVsRoom() && !room.isMergeVSRoom()) {
            int roomLayout = this.a.k6().getRoomLayout();
            long roomId = room.getRoomId();
            if (((C1640570sgW) C1646450sq0.LJJJLZIJ.getValue(null, C1646450sq0.LIZ[54])).LIZ()) {
                i = 13;
            } else {
                i = 2;
            }
            IBaseUser owner = room.getOwner();
            if (owner == null || (secUid = owner.getSecUid()) == null) {
                secUid = "";
            }
            GiftListRepo.LJII(null, roomId, i, false, secUid, roomLayout);
        }
    }

    public final void LJFF() {
        List<IToolbarComponentData> toolbarDataList;
        Boolean bool;
        if (C1646440spz.LJIIIIZZ().LIZJ() == 1) {
            this.b.LJIIIZ();
        }
        C1643770slg c1643770slg = (C1643770slg) C1486800ogV.LIZ(C1643770slg.class);
        long roomId = this.a.k6().getRoomId();
        if (c1643770slg.b < 0) {
            c1643770slg.b = roomId;
        }
        if (C1643510slG.LIZIZ().LIZLLL() > 0 && C1643510slG.LIZIZ().LJ() > 0) {
            if (!C1643510slG.LIZIZ().LJII() && ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).b == this.a.k6().getRoomId()) {
                IZ0();
                return;
            }
            if (!C1641000shD.LIZIZ()) {
                return;
            }
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && (toolbarDataList = interfaceC1642330sjM.getToolbarDataList()) != null) {
                Iterator<T> it = toolbarDataList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((IToolbarComponentData) next).getId() == 30) {
                        if (next != null && (bool = Boolean.TRUE) != null && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
                            return;
                        }
                    }
                }
            }
            IZ0();
            return;
        }
        IZ0();
    }

    public final Pair<String, List<C1643760slf>> LIZJ(ReceiverType receiverType) {
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        if (LIZIZ() != this.k) {
            Wh1(receiverType);
        }
        Pair<String, List<C1643760slf>> pair = (Pair) ((LinkedHashMap) this.l).get(receiverType);
        if (pair == null) {
            return new Pair<>("", CollectionsKt__CollectionsKt.emptyList());
        }
        return pair;
    }

    @Override // X.InterfaceC1643670slW
    public final List<Long> dM(ReceiverType receiverType) {
        List<C1649700svF> list;
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        C1643710sla c1643710sla = (C1643710sla) ((LinkedHashMap) this.g).get(receiverType);
        if (c1643710sla != null && (list = c1643710sla.LIZ) != null) {
            return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.flatMapIterable(CollectionsKt___CollectionsKt.asSequence(list), AFLambdaS390S0000000_32.get$arr$(170)));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015b  */
    @Override // X.InterfaceC1643670slW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1643700slZ Wh1(final com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r25) {
        /*
            Method dump skipped, instructions count: 963
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository.Wh1(com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType):X.0slZ");
    }

    @Override // X.InterfaceC1643670slW
    public final IGiftPage sT0(ReceiverType receiverType, int i) {
        Object next;
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        Iterator<T> it = Wh1(receiverType).LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((IGiftPage) next).getPageType() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (IGiftPage) next;
    }

    public final C1643690slY LIZLLL(ReceiverType receiverType, int i, long j) {
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        Object obj = null;
        if (j > 0 && C1646760sqV.LJFF()) {
            List list = (List) ((LinkedHashMap) this.j).get(receiverType);
            if (list == null) {
                return null;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C1643690slY) next).LIZ == j) {
                    obj = next;
                    break;
                }
            }
            return (C1643690slY) obj;
        }
        List list2 = (List) ((LinkedHashMap) this.h).get(receiverType);
        if (list2 == null) {
            return null;
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((C1643690slY) next2).LIZ == i) {
                obj = next2;
                break;
            }
        }
        return (C1643690slY) obj;
    }

    @Override // X.InterfaceC1643670slW
    public final void L3(long j, int i, int i2, ReceiverType receiverType) {
        List<C1649700svF> list;
        Object obj;
        Object next;
        C1643700slZ c1643700slZ;
        List<IGiftPage> list2;
        C1643700slZ c1643700slZ2;
        List<IGiftPage> list3;
        Object next2;
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        C1643710sla c1643710sla = (C1643710sla) ((LinkedHashMap) this.g).get(receiverType);
        if (c1643710sla != null && (list = c1643710sla.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1649700svF) next).LIZ == 17) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1649700svF c1649700svF = (C1649700svF) next;
            if (c1649700svF != null) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        List<Long> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c1649700svF.LJIIIIZZ);
                        mutableList.remove(Long.valueOf(j));
                        c1649700svF.LJIIIIZZ = mutableList;
                        Pair pair = (Pair) ((LinkedHashMap) this.i).get(receiverType);
                        if (pair != null && (c1643700slZ2 = (C1643700slZ) pair.getFirst()) != null && (list3 = c1643700slZ2.LIZ) != null) {
                            Iterator<T> it2 = list3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    if (((IGiftPage) next2).getPageType() == 17) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            IGiftPage iGiftPage = (IGiftPage) next2;
                            if (iGiftPage != null) {
                                Iterator<T> it3 = iGiftPage.getGifts().iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    if (((IGift) next3).getId() == j) {
                                        if (next3 != null) {
                                            List<? extends IGift> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) iGiftPage.getGifts());
                                            mutableList2.remove(next3);
                                            iGiftPage.setGifts(mutableList2);
                                        }
                                    }
                                }
                            }
                        }
                        C1642720sjz c1642720sjzLJ = C1641900sif.LJ();
                        if (c1642720sjzLJ != null) {
                            c1642720sjzLJ.LIZ(new RefreshGiftMostlyUsedStatus(j, i2, i, true));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!c1649700svF.LJIIIIZZ.contains(Long.valueOf(j))) {
                    List<Long> mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) c1649700svF.LJIIIIZZ);
                    mutableList3.add(0, Long.valueOf(j));
                    c1649700svF.LJIIIIZZ = mutableList3;
                }
                IGift iGiftH1 = this.d.h1(j, Integer.valueOf(i));
                if (iGiftH1 == null) {
                    return;
                }
                Pair pair2 = (Pair) ((LinkedHashMap) this.i).get(receiverType);
                if (pair2 != null && (c1643700slZ = (C1643700slZ) pair2.getFirst()) != null && (list2 = c1643700slZ.LIZ) != null) {
                    Iterator<T> it4 = list2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next4 = it4.next();
                        if (((IGiftPage) next4).getPageType() == 17) {
                            obj = next4;
                            break;
                        }
                    }
                    IGiftPage iGiftPage2 = (IGiftPage) obj;
                    if (iGiftPage2 != null) {
                        List<IGift> gifts = iGiftPage2.getGifts();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(gifts, 10));
                        Iterator<T> it5 = gifts.iterator();
                        while (it5.hasNext()) {
                            arrayList.add(Long.valueOf(((IGift) it5.next()).getId()));
                        }
                        if (!arrayList.contains(Long.valueOf(j))) {
                            List<? extends IGift> mutableList4 = CollectionsKt___CollectionsKt.toMutableList((Collection) iGiftPage2.getGifts());
                            mutableList4.add(0, iGiftH1);
                            iGiftPage2.setGifts(mutableList4);
                        }
                    }
                }
                C1642720sjz c1642720sjzLJ2 = C1641900sif.LJ();
                if (c1642720sjzLJ2 == null) {
                    return;
                }
                c1642720sjzLJ2.LIZ(new RefreshGiftMostlyUsedStatus(j, i2, i, true));
            }
        }
    }

    public GiftListPanelRepository(InterfaceC1642330sjM roomDataService, GiftListCacheRepo listGlobalCacheRepo, InterfaceC1530005s7 scope, InterfaceC1643320skx giftListRepository, GiftListFilterService listFilterService, C1643770slg giftListService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(listGlobalCacheRepo, "listGlobalCacheRepo");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(listFilterService, "listFilterService");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        this.a = roomDataService;
        this.b = listGlobalCacheRepo;
        this.c = scope;
        this.d = giftListRepository;
        this.e = listFilterService;
        this.f = giftListService;
        this.g = new LinkedHashMap();
        new ArrayList();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        this.l = new LinkedHashMap();
    }

    @Override // X.InterfaceC1643670slW
    public final void bR(ReceiverType receiverType, C1643710sla giftPanelModelData, List<C1643690slY> pagingGiftListModel, List<C1643690slY> topicPagingGiftListModel, int i, String logId) {
        long roomId;
        AFLambdaS390S0000000_32 aLambdaS505S0200000_32;
        AFLambdaS390S0000000_32 aLambdaS505S0200000_322;
        IRoom room;
        AFLambdaS390S0000000_32 aLambdaS505S0200000_323;
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        Intrinsics.checkNotNullParameter(giftPanelModelData, "giftPanelModelData");
        Intrinsics.checkNotNullParameter(pagingGiftListModel, "pagingGiftListModel");
        Intrinsics.checkNotNullParameter(topicPagingGiftListModel, "topicPagingGiftListModel");
        Intrinsics.checkNotNullParameter(logId, "logId");
        GiftListFilterService giftListFilterService = this.e;
        giftListFilterService.getClass();
        new C1643340skz();
        giftListFilterService.g = 0;
        boolean z = !C1646420spx.LJ();
        List<C1649700svF> list = giftPanelModelData.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C1649700svF c1649700svF : list) {
            if (z) {
                aLambdaS505S0200000_323 = new ALambdaS505S0200000_32(this, receiverType, 131);
            } else {
                aLambdaS505S0200000_323 = AFLambdaS390S0000000_32.get$arr$(176);
            }
            arrayList.add(ModelUtilsKt.LIZIZ(new ALambdaS969S0100000_32(this, 48), c1649700svF, aLambdaS505S0200000_323));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<ReceiverType, C1643710sla> map = this.g;
        InterfaceC1642330sjM interfaceC1642330sjM = this.a;
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            roomId = room.getRoomId();
        } else {
            roomId = -1;
        }
        map.put(receiverType, new C1643710sla(arrayList, jCurrentTimeMillis, i, roomId, logId));
        Map<ReceiverType, List<C1643690slY>> map2 = this.h;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pagingGiftListModel, 10));
        for (C1643690slY c1643690slY : pagingGiftListModel) {
            if (z) {
                aLambdaS505S0200000_322 = new ALambdaS505S0200000_32(this, receiverType, 129);
            } else {
                aLambdaS505S0200000_322 = AFLambdaS390S0000000_32.get$arr$(174);
            }
            arrayList2.add(PagingGiftListModelKt.LIZ(c1643690slY, aLambdaS505S0200000_322, new ALambdaS916S0100000_32(this, 416)));
        }
        map2.put(receiverType, arrayList2);
        if (C1646760sqV.LJFF()) {
            Map<ReceiverType, List<C1643690slY>> map3 = this.j;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(topicPagingGiftListModel, 10));
            for (C1643690slY c1643690slY2 : topicPagingGiftListModel) {
                if (z) {
                    aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(this, receiverType, 130);
                } else {
                    aLambdaS505S0200000_32 = AFLambdaS390S0000000_32.get$arr$(175);
                }
                arrayList3.add(PagingGiftListModelKt.LIZ(c1643690slY2, aLambdaS505S0200000_32, new ALambdaS916S0100000_32(this, 417)));
            }
            map3.put(receiverType, arrayList3);
        }
        ((LinkedHashMap) this.i).clear();
        C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
        if (c1642720sjzLIZLLL != null) {
            c1642720sjzLIZLLL.LIZ(new UpdatePanelGiftList(receiverType));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update room cache, currentReceiverType");
        sb.append(receiverType);
        C646440PHb.LIZ("GiftListPanelRepository", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1643670slW
    public final void NH0(ReceiverType receiverType, Integer num, Long l, C1643710sla giftPanelModelData, List<C1643690slY> pagingGiftListModel, List<C1643690slY> topicPagingGiftListModel, int i, String logId) {
        long roomId;
        long jLongValue;
        AFLambdaS390S0000000_32 aLambdaS505S0200000_32;
        AFLambdaS390S0000000_32 aLambdaS505S0200000_322;
        IRoom room;
        AFLambdaS390S0000000_32 aLambdaS505S0200000_323;
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        Intrinsics.checkNotNullParameter(giftPanelModelData, "giftPanelModelData");
        Intrinsics.checkNotNullParameter(pagingGiftListModel, "pagingGiftListModel");
        Intrinsics.checkNotNullParameter(topicPagingGiftListModel, "topicPagingGiftListModel");
        Intrinsics.checkNotNullParameter(logId, "logId");
        boolean z = !C1646420spx.LJ();
        List<C1649700svF> list = giftPanelModelData.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C1649700svF c1649700svF : list) {
            if (z) {
                aLambdaS505S0200000_323 = new ALambdaS505S0200000_32(this, receiverType, 128);
            } else {
                aLambdaS505S0200000_323 = AFLambdaS390S0000000_32.get$arr$(173);
            }
            arrayList.add(ModelUtilsKt.LIZIZ(new ALambdaS969S0100000_32(this, 47), c1649700svF, aLambdaS505S0200000_323));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<ReceiverType, C1643710sla> map = this.g;
        InterfaceC1642330sjM interfaceC1642330sjM = this.a;
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            roomId = room.getRoomId();
        } else {
            roomId = -1;
        }
        map.put(receiverType, new C1643710sla(arrayList, jCurrentTimeMillis, i, roomId, logId));
        Map<ReceiverType, List<C1643690slY>> map2 = this.h;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pagingGiftListModel, 10));
        for (C1643690slY c1643690slY : pagingGiftListModel) {
            if (z) {
                aLambdaS505S0200000_322 = new ALambdaS505S0200000_32(this, receiverType, 126);
            } else {
                aLambdaS505S0200000_322 = AFLambdaS390S0000000_32.get$arr$(171);
            }
            arrayList2.add(PagingGiftListModelKt.LIZ(c1643690slY, aLambdaS505S0200000_322, new ALambdaS916S0100000_32(this, 414)));
        }
        map2.put(receiverType, arrayList2);
        if (C1646760sqV.LJFF()) {
            Map<ReceiverType, List<C1643690slY>> map3 = this.j;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(topicPagingGiftListModel, 10));
            for (C1643690slY c1643690slY2 : topicPagingGiftListModel) {
                if (z) {
                    aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(this, receiverType, NitaOptAB.OPEN_ALL);
                } else {
                    aLambdaS505S0200000_32 = AFLambdaS390S0000000_32.get$arr$(172);
                }
                arrayList3.add(PagingGiftListModelKt.LIZ(c1643690slY2, aLambdaS505S0200000_32, new ALambdaS916S0100000_32(this, 415)));
            }
            map3.put(receiverType, arrayList3);
        }
        ((LinkedHashMap) this.i).clear();
        if (num != null) {
            num.intValue();
            C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
            if (c1642720sjzLIZLLL != null) {
                c1642720sjzLIZLLL.LIZ(new UpdateLoadMoreState(false, num.intValue(), l));
            }
            C1642720sjz c1642720sjzLIZLLL2 = C1641900sif.LIZLLL();
            if (c1642720sjzLIZLLL2 != null) {
                int iIntValue = num.intValue();
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                c1642720sjzLIZLLL2.LIZ(new IncrementalUpdatePanelGiftList(receiverType, iIntValue, jLongValue));
            }
        }
    }
}
