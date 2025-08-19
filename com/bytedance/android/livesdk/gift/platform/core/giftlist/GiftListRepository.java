package com.bytedance.android.livesdk.gift.platform.core.giftlist;

import X.C07VH;
import X.C1486800ogV;
import X.C15979067i;
import X.C1640780sgr;
import X.C1640980shB;
import X.C1641780siT;
import X.C1641790siU;
import X.C1643310skw;
import X.C1643570slM;
import X.C1643680slX;
import X.C1643690slY;
import X.C1643700slZ;
import X.C1643710sla;
import X.C1643810slk;
import X.C1644710snC;
import X.C1646420spx;
import X.C1649700svF;
import X.C1650630swk;
import X.C21201417rF;
import X.C21223317um;
import X.C406200FpX;
import X.C646440PHb;
import X.C658270Pl8;
import X.InterfaceC15980067j;
import X.InterfaceC1639920sfT;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643320skx;
import X.InterfaceC1643670slW;
import X.InterfaceC21225717vA;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.PageSectionInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListCacheRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS100S0110000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes27.dex */
public final class GiftListRepository implements InterfaceC1643320skx, InterfaceC21225717vA, C07VH {
    public final GiftListCacheRepo a;
    public final C1643310skw b;
    public Map<Long, ? extends LinkedHashMap<Integer, IGift>> c;
    public C1643710sla d;
    public int e;
    public List<C1643690slY> f;
    public final List<C1643690slY> g;
    public IGift h;
    public final Map<Long, IGift> i;
    public final Map<Long, IGift> j;
    public final Map<Long, IGift> k;
    public Map<String, Long> l;

    /* renamed from: m, reason: collision with root package name */
    public final C1643680slX f6545m;
    public Pair<? extends List<? extends IGiftPage>, Long> n;
    public Map<String, Long> o;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1643320skx
    public final Map<Long, LinkedHashMap<Integer, IGift>> LJJIL() {
        return this.c;
    }

    @Override // X.InterfaceC1643320skx
    public final int LJJJI() {
        return this.e;
    }

    @Override // X.InterfaceC1643320skx
    public final Map<String, Long> j0() {
        return this.o;
    }

    @Override // X.InterfaceC1643320skx
    public final List<C1644710snC> LJIJI() {
        List list;
        C1643680slX c1643680slX = this.f6545m;
        if (c1643680slX == null || (list = c1643680slX.LIZJ) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC1643320skx
    public final IImageModel LJLJL() {
        C1643680slX c1643680slX = this.f6545m;
        if (c1643680slX != null) {
            return c1643680slX.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1643320skx
    public final Map<String, String> getExtraParam() {
        C1643810slk c1643810slk;
        C1643680slX c1643680slX = this.f6545m;
        if (c1643680slX != null && (c1643810slk = c1643680slX.LIZIZ) != null) {
            return c1643810slk.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1643320skx
    public final boolean isGiftListLoaded() {
        return !this.d.LIZ.isEmpty();
    }

    public static InterfaceC1643670slW LIZLLL() {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, InterfaceC1643670slW.class);
        } else {
            objLJFF = null;
        }
        return (InterfaceC1643670slW) objLJFF;
    }

    @Override // X.InterfaceC1643320skx
    public final List<IGift> getStickerGifts() {
        Collection<? extends LinkedHashMap<Integer, IGift>> collectionValues = this.c.values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            Collection collectionValues2 = ((LinkedHashMap) it.next()).values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, collectionValues2);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((IGift) next).getType() == 4) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }

    @Override // X.InterfaceC1643320skx
    public final C1643700slZ b() {
        long jLongValue;
        C21201417rF.LIZ.getClass();
        if (!((Boolean) C21201417rF.LJIILLIIL.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get global list cache, currentReceiverType, cache is empty ");
            sb.append(this.d.LIZ.isEmpty());
            C646440PHb.LIZ("GiftListRepository", StringBuilderCache.release(sb));
        }
        Pair<? extends List<? extends IGiftPage>, Long> pair = this.n;
        if (pair != null && ((Boolean) C21201417rF.LJJIIZ.getValue()).booleanValue()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            Pair<? extends List<? extends IGiftPage>, Long> pair2 = this.n;
            if (pair2 != null) {
                jLongValue = pair2.getSecond().longValue();
            } else {
                jLongValue = 0;
            }
            if (jUptimeMillis - jLongValue < 60000) {
                List<? extends IGiftPage> first = pair.getFirst();
                if (first == null) {
                    first = CollectionsKt__CollectionsKt.emptyList();
                }
                C1643710sla c1643710sla = this.d;
                return new C1643700slZ(first, c1643710sla.LIZIZ, c1643710sla.LIZJ, c1643710sla.LIZLLL, c1643710sla.LJ);
            }
        }
        List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.d.LIZ), new ALambdaS100S0110000_32(((Boolean) C1646420spx.LJJJJJL.getValue(null, C1646420spx.LIZ[46])).booleanValue(), this, 3)));
        this.n = TuplesKt.to(list, Long.valueOf(SystemClock.uptimeMillis()));
        C1643710sla c1643710sla2 = this.d;
        return new C1643700slZ(list, c1643710sla2.LIZIZ, c1643710sla2.LIZJ, c1643710sla2.LIZLLL, c1643710sla2.LJ);
    }

    @Override // X.InterfaceC1643320skx
    public final void LLLLJI(int i) {
        this.e = i;
    }

    @Override // X.InterfaceC1643320skx
    public final void LLZLLIL(IGift iGift) {
        this.h = iGift;
    }

    @Override // X.InterfaceC1643320skx
    public final String A1(int i) {
        Object next;
        String str;
        Iterator<T> it = this.d.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1649700svF) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1649700svF c1649700svF = (C1649700svF) next;
        if (c1649700svF == null || (str = c1649700svF.LIZIZ) == null) {
            return "礼物";
        }
        return str;
    }

    public final void LJIIIZ(IGiftsInfo iGiftsInfo) {
        if (iGiftsInfo != null) {
            C1643680slX c1643680slX = this.f6545m;
            if (c1643680slX != null) {
                List<C1644710snC> giftComboInfoList = iGiftsInfo.getGiftComboInfoList();
                Intrinsics.checkNotNullParameter(giftComboInfoList, "<set-?>");
                c1643680slX.LIZJ = giftComboInfoList;
            }
            C1643680slX c1643680slX2 = this.f6545m;
            if (c1643680slX2 != null) {
                c1643680slX2.LIZ = iGiftsInfo.getGiftEntranceIcon();
            }
            C1643680slX c1643680slX3 = this.f6545m;
            if (c1643680slX3 != null) {
                c1643680slX3.LIZIZ = iGiftsInfo.getExtraParam();
            }
            C1643680slX c1643680slX4 = this.f6545m;
            if (c1643680slX4 != null) {
                c1643680slX4.LIZLLL = iGiftsInfo.getGiftSearchConfig();
            }
        }
    }

    @Override // X.InterfaceC1643320skx
    public final void LJJ(List<? extends IGift> giftList) {
        Intrinsics.checkNotNullParameter(giftList, "giftList");
        ((LinkedHashMap) this.k).clear();
        for (IGift iGift : giftList) {
            this.k.put(Long.valueOf(iGift.getId()), iGift);
        }
        C21223317um.LIZLLL("GiftListRepository", "insert  gift to search result");
    }

    @Override // X.InterfaceC1643320skx
    public final void LLJILLL(List<? extends IGift> giftList) {
        Intrinsics.checkNotNullParameter(giftList, "giftList");
        for (IGift iGift : giftList) {
            this.j.put(Long.valueOf(iGift.getId()), iGift);
        }
        C21223317um.LIZLLL("GiftListRepository", "insert gift to hiding gifts");
    }

    @Override // X.InterfaceC1643320skx
    public final void LLLILZJ(List<? extends IGift> giftList) {
        Intrinsics.checkNotNullParameter(giftList, "giftList");
        ((LinkedHashMap) this.i).clear();
        for (IGift iGift : giftList) {
            this.i.put(Long.valueOf(iGift.getId()), iGift);
        }
        C21223317um.LIZLLL("GiftListRepository", "update gifts to props binding gifts");
    }

    @Override // X.InterfaceC1643320skx
    public final IGiftPage LLZL(int i) {
        Object next;
        Iterator<T> it = b().LIZ.iterator();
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

    @Override // X.InterfaceC1643320skx
    public final IGift t0(long j) {
        LinkedHashMap<Integer, IGift> linkedHashMap = this.c.get(Long.valueOf(j));
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return null;
        }
        return linkedHashMap.get(1);
    }

    @Override // X.InterfaceC1643320skx
    public final IGift LLJJLIIIJLLLLLLLZ(String comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Object obj = null;
        if (TextUtils.isEmpty(comment)) {
            return null;
        }
        Set setEntrySet = ((LinkedHashMap) this.l).entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setEntrySet) {
            if (StringsKt__StringsJVMKt.equals(comment, (String) ((Map.Entry) obj2).getKey(), true)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(h1(((Number) ((Map.Entry) it.next()).getValue()).longValue(), null));
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            IGift iGift = (IGift) next;
            if (iGift != null && iGift.isDisplayedOnPanel() && ((iGift.getType() != 2 && iGift.getType() != 8 && iGift.getType() != 11) || ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).V9(iGift.getPrimaryEffectId()))) {
                obj = next;
                break;
            }
        }
        return (IGift) obj;
    }

    @Override // X.InterfaceC1643320skx
    public final void e0(Map<Integer, ? extends C1643570slM> giftResultMap) {
        Collection collectionEmptyList;
        Intrinsics.checkNotNullParameter(giftResultMap, "giftResultMap");
        if (!this.d.LIZ.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<Integer, ? extends C1643570slM>> it = giftResultMap.entrySet().iterator();
        while (it.hasNext()) {
            C1643570slM value = it.next().getValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<IGiftPage> listEmptyList = value.LIZJ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C1643700slZ c1643700slZ = new C1643700slZ(listEmptyList, jCurrentTimeMillis, 99, -2L, "local");
            ReceiverType receiverType = ReceiverType.Anchor;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            this.d = new C1643710sla(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(c1643700slZ.LIZ), AFLambdaS390S0000000_32.get$arr$(177)), AFLambdaS390S0000000_32.get$arr$(178))), c1643700slZ.LIZIZ, c1643700slZ.LIZJ, c1643700slZ.LIZLLL, "local");
            this.n = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update global list cache, currentReceiverType");
            sb.append(receiverType);
            C646440PHb.LIZ("GiftListRepository", StringBuilderCache.release(sb));
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (IGiftPage iGiftPage : c1643700slZ.LIZ) {
                List<IGift> gifts = iGiftPage.getGifts();
                List<PageSectionInfo> sectionList = iGiftPage.getSectionList();
                if (sectionList != null) {
                    collectionEmptyList = new ArrayList();
                    Iterator<T> it2 = sectionList.iterator();
                    while (it2.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.addAll(collectionEmptyList, ((PageSectionInfo) it2.next()).getGifts());
                    }
                } else {
                    collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                for (IGift iGift : CollectionsKt___CollectionsKt.plus((Collection) gifts, (Iterable) collectionEmptyList)) {
                    Long lValueOf = Long.valueOf(iGift.getId());
                    HashMap linkedHashMap4 = (HashMap) linkedHashMap.get(Long.valueOf(iGift.getId()));
                    if (linkedHashMap4 == null) {
                        linkedHashMap4 = new LinkedHashMap();
                    }
                    linkedHashMap4.put(Integer.valueOf(iGiftPage.getPageType()), iGift);
                    linkedHashMap.put(lValueOf, linkedHashMap4);
                    String name = iGift.getName();
                    if ((!(!TextUtils.isEmpty(name)) || name == null) && (name = iGift.getDescribe()) == null) {
                        name = "";
                    }
                    if (name.length() > 0) {
                        linkedHashMap3.put(name, Long.valueOf(iGift.getId()));
                    }
                    List<String> triggerWords = iGift.getTriggerWords();
                    if (!triggerWords.isEmpty()) {
                        Iterator<T> it3 = triggerWords.iterator();
                        while (it3.hasNext()) {
                            linkedHashMap2.put(it3.next(), Long.valueOf(iGift.getId()));
                        }
                    }
                }
            }
            this.o = linkedHashMap3;
            this.c = linkedHashMap;
            this.l = linkedHashMap2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update global gift cache, currentReceiverType");
            sb2.append(receiverType);
            C646440PHb.LIZ("GiftListRepository", StringBuilderCache.release(sb2));
            LJIIIZ(value.LIZIZ);
        }
    }

    public GiftListRepository(GiftListCacheRepo listGlobalCacheRepo, C1643310skw fastGiftCacheRepo) {
        Intrinsics.checkNotNullParameter(listGlobalCacheRepo, "listGlobalCacheRepo");
        Intrinsics.checkNotNullParameter(fastGiftCacheRepo, "fastGiftCacheRepo");
        this.a = listGlobalCacheRepo;
        this.b = fastGiftCacheRepo;
        this.c = MapsKt__MapsKt.emptyMap();
        this.d = new C1643710sla(CollectionsKt__CollectionsKt.emptyList(), 0L, 0, 0L, "");
        this.e = 1;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.f6545m = new C1643680slX(CollectionsKt__CollectionsKt.emptyList());
        this.o = new LinkedHashMap();
    }

    @Override // X.InterfaceC1643320skx
    public final IGift w(long j, Integer num) {
        IGift iGift;
        LinkedHashMap<Integer, IGift> linkedHashMap = this.c.get(Long.valueOf(j));
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return null;
        }
        if (num == null || (iGift = linkedHashMap.get(Integer.valueOf(num.intValue()))) == null) {
            Set<Map.Entry<Integer, IGift>> setEntrySet = linkedHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Object value = ((Map.Entry) CollectionsKt___CollectionsKt.last(setEntrySet)).getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            return (IGift) value;
        }
        return iGift;
    }

    @Override // X.InterfaceC1643320skx
    public final IGift h1(long j, Integer num) {
        IRoom room;
        int roomLayout = 0;
        IGift iGift = null;
        try {
            IGift iGiftW = w(j, num);
            if (iGiftW == null) {
                iGiftW = (IGift) ((LinkedHashMap) this.i).get(Long.valueOf(j));
                if (iGiftW == null) {
                    iGiftW = (IGift) ((LinkedHashMap) this.j).get(Long.valueOf(j));
                    if (iGiftW == null && ((iGiftW = this.h) == null || iGiftW.getId() != j)) {
                        iGiftW = (IGift) ((LinkedHashMap) this.k).get(Long.valueOf(j));
                    }
                }
            }
            iGift = iGiftW;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.gif54.gif55", "fingibid", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findGiftById exception: ");
            sb.append(e.getMessage());
            C21223317um.LIZ("GiftListRepository", StringBuilderCache.release(sb));
        }
        C21201417rF.LIZ.getClass();
        if (!C21201417rF.LJ() && iGift == null) {
            boolean z = C1641790siU.LIZ;
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
                roomLayout = room.getRoomLayout();
            }
            String strLIZ = C1640780sgr.LIZ("ttlive_find_gift_fail_status");
            C1640980shB c1640980shB = new C1640980shB();
            c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
            new C406200FpX(c1640980shB.LIZ).LIZ("status_code", 12);
            C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZIZ);
            c406200FpX.LIZ("gift_id", Long.valueOf(j));
            c406200FpX.LIZ("liveType", Integer.valueOf(roomLayout));
            InterfaceC1642330sjM interfaceC1642330sjMLIZIZ = C1641790siU.LIZIZ();
            if (interfaceC1642330sjMLIZIZ != null) {
                long jLJJIJ = interfaceC1642330sjMLIZIZ.LJJIJ();
                if (jLJJIJ > 0) {
                    c406200FpX.LIZ("enter_duration", Long.valueOf(System.currentTimeMillis() - jLJJIJ));
                }
            }
            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT = c1640980shB.LIZLLL;
            interfaceC1639920sfT.vi(strLIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
        }
        return iGift;
    }

    @Override // X.InterfaceC21225717vA
    public final Observable LIZ(final int i, final String roomId, final String secAnchorId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(secAnchorId, "secAnchorId");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0sef
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<List<IGiftPage>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                GiftListRepo.LJII(new AbstractC1639400sed() { // from class: X.0see
                    @Override // X.AbstractC1639400sed
                    public final void LIZIZ(List<IGiftPage> list) {
                        List<IGiftPage> listKmpListOf;
                        ObservableEmitter<List<IGiftPage>> observableEmitter = it;
                        if (list == null || (listKmpListOf = CollectionsKt___CollectionsKt.toList(list)) == null) {
                            listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(new IGiftPage[0]);
                        }
                        observableEmitter.onNext(listKmpListOf);
                    }
                }, Long.parseLong(roomId), i, false, secAnchorId, 0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.InterfaceC1643320skx
    public final void L3(long j, int i, int i2, ReceiverType receiverType) {
        Object obj;
        Object next;
        List<? extends IGiftPage> first;
        List<? extends IGiftPage> first2;
        Object next2;
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        Iterator<T> it = this.d.LIZ.iterator();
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
                    Map<Long, ? extends LinkedHashMap<Integer, IGift>> mutableMap = MapsKt__MapsKt.toMutableMap(this.c);
                    LinkedHashMap<Integer, IGift> linkedHashMap = mutableMap.get(Long.valueOf(j));
                    if (linkedHashMap != null) {
                        linkedHashMap.remove(17);
                    }
                    this.c = mutableMap;
                    Pair<? extends List<? extends IGiftPage>, Long> pair = this.n;
                    if (pair != null && (first2 = pair.getFirst()) != null) {
                        Iterator<T> it2 = first2.iterator();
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
                }
            } else {
                if (!c1649700svF.LJIIIIZZ.contains(Long.valueOf(j))) {
                    List<Long> mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) c1649700svF.LJIIIIZZ);
                    mutableList3.add(0, Long.valueOf(j));
                    c1649700svF.LJIIIIZZ = mutableList3;
                }
                IGift iGiftH1 = h1(j, Integer.valueOf(i));
                if (iGiftH1 == null) {
                    return;
                }
                Map<Long, ? extends LinkedHashMap<Integer, IGift>> mutableMap2 = MapsKt__MapsKt.toMutableMap(this.c);
                Long lValueOf = Long.valueOf(j);
                LinkedHashMap<Integer, IGift> linkedHashMap2 = mutableMap2.get(Long.valueOf(j));
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap<>();
                }
                linkedHashMap2.put(17, iGiftH1);
                mutableMap2.put(lValueOf, linkedHashMap2);
                this.c = mutableMap2;
                Pair<? extends List<? extends IGiftPage>, Long> pair2 = this.n;
                if (pair2 != null && (first = pair2.getFirst()) != null) {
                    Iterator<T> it4 = first.iterator();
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
            }
        }
        InterfaceC1643670slW interfaceC1643670slWLIZLLL = LIZLLL();
        if (interfaceC1643670slWLIZLLL != null) {
            interfaceC1643670slWLIZLLL.L3(j, i, i2, receiverType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05ff  */
    /* JADX WARN: Type inference failed for: r2v11, types: [X.0sl2] */
    @Override // X.InterfaceC1643320skx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIL(final X.C1643570slM r37, final int r38, int r39, boolean r40, java.util.List<? extends com.bytedance.android.livesdk.gift.model.IGiftPage> r41, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r42, boolean r43, java.util.List<java.lang.Long> r44, java.lang.Integer r45, long r46, long r48, java.lang.String r50) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository.LLLIL(X.0slM, int, int, boolean, java.util.List, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType, boolean, java.util.List, java.lang.Integer, long, long, java.lang.String):void");
    }
}
