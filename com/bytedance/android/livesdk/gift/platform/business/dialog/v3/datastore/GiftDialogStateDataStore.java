package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import O.O;
import X.C02GX;
import X.C07VH;
import X.C0CYW;
import X.C0Q6R;
import X.C1443580nYn;
import X.C1641900sif;
import X.C1642720sjz;
import X.C1643770slg;
import X.C1645770sou;
import X.C1647600srr;
import X.C1649250suW;
import X.C1650200sw3;
import X.C1651070sxS;
import X.C1651120sxX;
import X.C1651580syH;
import X.C1651590syI;
import X.C1651600syJ;
import X.C1651610syK;
import X.C1651620syL;
import X.C1651630syM;
import X.C1651640syN;
import X.C1651650syO;
import X.C17ZJ;
import X.C21117317dg;
import X.C21201417rF;
import X.C21223317um;
import X.C21248617yr;
import X.C961490b1E;
import X.InterfaceC1636450sZs;
import X.InterfaceC1643320skx;
import X.InterfaceC1643670slW;
import X.InterfaceC1651570syG;
import X.InterfaceC21118217dp;
import Y.AFunctionS464S0100000_32;
import android.text.TextUtils;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.PageInfo;
import com.bytedance.android.livesdk.gift.model.SeriesGiftsInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer.GiftMVIMarketingUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer.GiftMVISeriesUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickLynxSeriesCard;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMonitorService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel.ComboStatus;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel.SelectStatus;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.ALambdaS47S0301000_32;
import kotlin.jvm.internal.ALambdaS47S2100000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS90S0210000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftDialogStateDataStore extends BaseMVIDataStore<GiftDialogStateDataStore> implements C07VH, InterfaceC1651570syG {
    public static final /* synthetic */ KProperty<Object>[] G;
    public final InterfaceC21118217dp A;
    public final BehaviorSubject<Boolean> B;
    public final BehaviorSubject<Boolean> C;
    public int D;
    public int E;
    public final BehaviorSubject<C1651580syH> F;
    public final GiftMVIMarketingUseCase e;
    public final GiftMVISeriesUseCase f;
    public final GiftExtraRepo g;
    public final C1647600srr h;
    public final InterfaceC1643320skx i;
    public final InterfaceC1643670slW j;
    public final C1643770slg k;
    public final GiftListSortDataStore l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1636450sZs f6478m;
    public final GiftScope n;
    public final C1649250suW o;
    public final C1645770sou p;
    public final GiftReceiverRepoService q;
    public final ReadOnlyProperty r;
    public final ReadOnlyProperty s;

    /* renamed from: t, reason: collision with root package name */
    public final ReadOnlyProperty f6479t;
    public final ReadOnlyProperty u;
    public final ReadOnlyProperty v;
    public final BehaviorSubject<IGift> w;
    public final BehaviorSubject<Integer> x;
    public final BehaviorSubject<ComboStatus> y;
    public final BehaviorSubject<Long> z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIDataStore
    public final boolean LIZJ() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LIZ();
    }

    public final InterfaceC21118217dp<GiftDialogStateDataStore, IGift> LJIIIZ() {
        return (InterfaceC21118217dp) this.r.getValue(this, G[0]);
    }

    public final IGift LJIIJ() {
        return this.w.getValue();
    }

    public final InterfaceC21118217dp<GiftDialogStateDataStore, GiftExtraInfo> LJIIJJI() {
        return (InterfaceC21118217dp) this.u.getValue(this, G[3]);
    }

    public final InterfaceC21118217dp<GiftDialogStateDataStore, Integer> LJIILJJIL() {
        return (InterfaceC21118217dp) this.s.getValue(this, G[1]);
    }

    public final int LJIILIIL() {
        Integer value = this.x.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1651570syG
    public final Observable<C1651650syO> observeCurrentSelectStatus() {
        Observable map = this.z.map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(133), 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1651570syG
    public final Observable<C1651630syM> observeSearchVisible() {
        Observable map = this.C.map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(134), 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1651570syG
    public final Observable<C1651620syL> observeSelectedGift() {
        Observable map = this.w.map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(135), 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1651570syG
    public final Observable<C1651610syK> observeSmallGiftCombo() {
        Observable map = this.y.map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(136), 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1651570syG
    public final Observable<C1651640syN> observeTopViewVisible() {
        Observable map = this.B.map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(137), 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftDialogStateDataStore.class, "selectGift", "getSelectGift()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftDialogStateDataStore.class, "selectPageType", "getSelectPageType()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftDialogStateDataStore.class, "currentReceiver", "getCurrentReceiver()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftDialogStateDataStore.class, "selectGiftExtra", "getSelectGiftExtra()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftDialogStateDataStore.class, "selectStatus", "getSelectStatus()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftDialogStateDataStore.class, "_selectGiftExtra", "get_selectGiftExtra()Lcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;", 0);
        Reflection.property1(propertyReference1Impl6);
        G = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0syH] */
    public final C1651580syH LJIIIIZZ() {
        int iIntValue;
        PageInfo pageInfo;
        String pageName;
        IImageModel receiversModBg;
        List<String> urls;
        Integer value = this.x.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        ?? r4 = new Object() { // from class: X.0syH

            @SerializedName("page_type")
            public long LIZ;

            @SerializedName("page_name")
            public String LIZIZ;

            @SerializedName("page_info")
            public PageInfo LIZJ;

            @SerializedName("page_extra")
            public Object LIZLLL;

            @SerializedName("receiver_background_url")
            public String LJ;

            public final void LIZ(JsonObject jsonObject) {
                this.LIZLLL = jsonObject;
            }

            public final void LIZIZ(PageInfo pageInfo2) {
                this.LIZJ = pageInfo2;
            }

            public final void LIZJ(String str) {
                this.LIZIZ = str;
            }

            public final void LIZLLL(long j) {
                this.LIZ = j;
            }

            public final void LJ(String str) {
                this.LJ = str;
            }
        };
        IGiftPage iGiftPageLLZL = this.i.LLZL(iIntValue);
        String str = null;
        if (iGiftPageLLZL != null) {
            pageInfo = iGiftPageLLZL.getPageInfo();
        } else {
            pageInfo = null;
        }
        r4.LIZIZ(pageInfo);
        r4.LIZLLL(iIntValue);
        if (iGiftPageLLZL != null) {
            pageName = iGiftPageLLZL.getPageName();
        } else {
            pageName = null;
        }
        r4.LIZJ(pageName);
        r4.LIZ(this.g.LJIILIIL(iIntValue));
        if (iGiftPageLLZL != null && (receiversModBg = iGiftPageLLZL.getReceiversModBg()) != null && (urls = receiversModBg.getUrls()) != null) {
            str = urls.get(0);
        }
        r4.LJ(str);
        return r4;
    }

    @Override // X.InterfaceC1651570syG
    public final void dismissGiftDialog(String str) {
        this.h.LIZ(str);
    }

    @Override // X.InterfaceC1651570syG
    public final void locateGiftById(long j) {
        C1642720sjz c1642720sjzLJ = C1641900sif.LJ();
        if (c1642720sjzLJ != null) {
            c1642720sjzLJ.LIZ(new ClickLynxSeriesCard(j));
        }
    }

    public final void LJIJI(ComboStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (this.y.getValue() != status) {
            this.y.onNext(status);
        }
    }

    public final void LJIJJ(SelectStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.z.onNext(Long.valueOf(status.getStatus()));
    }

    @Override // X.InterfaceC1651570syG
    public final Observable<C1651590syI> observeClientAIInfoById(long j) {
        Observable map = BehaviorSubject.createDefault(C1443580nYn.LIZ).map(new AFunctionS464S0100000_32((Function1) new ALambdaS58S0100100_32(this, j, 9), 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1651570syG
    public final void sendLog(List<C0CYW> list) {
        C21201417rF.LIZ.getClass();
        boolean giftTabShowLog = C21201417rF.LIZ().getGiftTabShowLog();
        C02GX.LIZ(new ALambdaS90S0210000_32((List) list, (List<C0CYW>) this, (GiftDialogStateDataStore) giftTabShowLog, true), giftTabShowLog);
    }

    public final void LJIILL(List<Long> refreshGiftId) {
        long id;
        SeriesGiftsInfo seriesGift;
        Intrinsics.checkNotNullParameter(refreshGiftId, "refreshGiftId");
        IGift value = this.w.getValue();
        if (value != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        if (refreshGiftId.contains(Long.valueOf(id))) {
            GiftExtraInfo giftExtraInfoLJIIJ = this.g.LJIIJ(id);
            if (giftExtraInfoLJIIJ == null || (seriesGift = giftExtraInfoLJIIJ.getSeriesGift()) == null) {
                seriesGift = (SeriesGiftsInfo) ((FlexModel) C21248617yr.LIZLLL(SeriesGiftsInfo.class));
            }
            this.f.LJIIIIZZ(seriesGift);
            if (giftExtraInfoLJIIJ != null) {
                C21201417rF.LIZ.getClass();
                if (C21201417rF.LJJIII.getSelectGiftExtraOpt() && this.A.getValue(this, G[5]) == giftExtraInfoLJIIJ) {
                    C21223317um.LIZLLL("ttlive_gift_panel", "intercept same extraInfo " + giftExtraInfoLJIIJ);
                    return;
                }
                LIZLLL("refreshSelectGiftExtra", new ALambdaS505S0200000_32(this, giftExtraInfoLJIIJ, 102));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0syJ] */
    @Override // X.InterfaceC1651570syG
    public final C1651600syJ requirePanelGiftList(List<Long> giftIds) {
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : giftIds) {
            if (this.j.dM(this.o.i).contains(Long.valueOf(((Number) obj).longValue()))) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            IGift iGiftFindGiftById = this.k.findGiftById(((Number) it.next()).longValue());
            if (iGiftFindGiftById != null) {
                arrayList.add(iGiftFindGiftById);
            }
        }
        ?? r0 = new Object() { // from class: X.0syJ

            @SerializedName("gifts")
            public List<? extends IGift> LIZ;

            public final void LIZ(List<? extends IGift> list) {
                this.LIZ = list;
            }
        };
        r0.LIZ(arrayList);
        return r0;
    }

    @Override // X.InterfaceC1651570syG
    public final void sendGiftSpeedLog(Map<String, Double> map) {
        Object objLJFF;
        Object next;
        if (map != null) {
            GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
            String str = null;
            if (giftPanelScopeLIZ != null) {
                ScopeManager scopeManager = ScopeManager.LIZ;
                objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, GiftPanelMonitorService.class);
            } else {
                objLJFF = null;
            }
            GiftPanelMonitorService giftPanelMonitorService = (GiftPanelMonitorService) objLJFF;
            if (giftPanelMonitorService != null) {
                Iterator<T> it = map.entrySet().iterator();
                if (!it.hasNext()) {
                    next = null;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        double dDoubleValue = ((Number) ((Map.Entry) next).getValue()).doubleValue();
                        do {
                            Object next2 = it.next();
                            double dDoubleValue2 = ((Number) ((Map.Entry) next2).getValue()).doubleValue();
                            if (Double.compare(dDoubleValue, dDoubleValue2) < 0) {
                                next = next2;
                                dDoubleValue = dDoubleValue2;
                            }
                        } while (it.hasNext());
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    str = (String) entry.getKey();
                }
                for (String str2 : map.keySet()) {
                    Double d = map.get(str2);
                    if (d != null) {
                        long jDoubleValue = (long) d.doubleValue();
                        if (jDoubleValue > 0) {
                            long j = jDoubleValue - giftPanelMonitorService.o;
                            long j2 = jDoubleValue - giftPanelMonitorService.j;
                            if (j > 0) {
                                Map<String, String> map2 = giftPanelMonitorService.y;
                                new StringBuilder();
                                map2.put(O.C(str2, "_load_duration"), String.valueOf(j));
                            }
                            if (j2 > 0) {
                                Map<String, String> map3 = giftPanelMonitorService.y;
                                new StringBuilder();
                                map3.put(O.C(str2, "_all_duration"), String.valueOf(j2));
                            }
                            if (TextUtils.equals(str2, str)) {
                                giftPanelMonitorService.y.put("lynx_complete_show_page_type", str2);
                                giftPanelMonitorService.y.put("lynx_complete_show_duration", String.valueOf(j));
                                giftPanelMonitorService.y.put("lynx_complete_show_all_duration", String.valueOf(j2));
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1651570syG
    public final Observable<C1651120sxX> observeSelectedInfo(String str, String str2) {
        Observable map = this.w.map(new AFunctionS464S0100000_32((Function1) new ALambdaS47S2100000_32(this, str, str2, 1), 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1651570syG
    public final Observable<C1651580syH> observeSelectedPageInfo(String str, String str2) {
        GiftExtraRepo giftExtraRepo = this.g;
        C961490b1E c961490b1E = new C961490b1E(str2, str);
        giftExtraRepo.getClass();
        C1651070sxS c1651070sxS = giftExtraRepo.g;
        c1651070sxS.getClass();
        c1651070sxS.d = c961490b1E;
        return this.F;
    }

    public final void LJIJ(int i, int i2) {
        this.x.onNext(Integer.valueOf(i));
        this.E = i2;
        this.F.onNext(LJIIIIZZ());
        LIZLLL("selectTypeChange", new ALambdaS132S0101000_32(this, i, 5));
        if (!((Boolean) C0Q6R.LIZIZ.getValue(null, C0Q6R.LIZ[0])).booleanValue()) {
            LJIILLIIL(null, -1, false);
        }
    }

    public final void LJIILLIIL(IGift iGift, int i, boolean z) {
        Long lValueOf;
        long id;
        long id2;
        Long lValueOf2 = null;
        if (iGift != null) {
            lValueOf = Long.valueOf(iGift.getId());
        } else {
            lValueOf = null;
        }
        IGift value = this.w.getValue();
        if (value != null) {
            lValueOf2 = Long.valueOf(value.getId());
        }
        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
            return;
        }
        GiftExtraRepo giftExtraRepo = this.g;
        IGift value2 = this.w.getValue();
        long id3 = 0;
        if (value2 != null) {
            id = value2.getId();
        } else {
            id = 0;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(id);
        BehaviorSubject<Long> behaviorSubject = this.h.q;
        if (iGift != null) {
            id3 = iGift.getId();
        }
        behaviorSubject.onNext(Long.valueOf(id3));
        LIZLLL("selectGiftChanged", new ALambdaS47S0301000_32(this, i, iGift, giftExtraInfoLJIIJ, 4));
        GiftMVIMarketingUseCase giftMVIMarketingUseCase = this.e;
        long id4 = -1;
        if (iGift != null) {
            id2 = iGift.getId();
        } else {
            id2 = -1;
        }
        giftMVIMarketingUseCase.LJIIIZ(id2, z);
        GiftMVISeriesUseCase giftMVISeriesUseCase = this.f;
        if (iGift != null) {
            id4 = iGift.getId();
        }
        giftMVISeriesUseCase.LJIIIZ(id4);
    }

    public GiftDialogStateDataStore(GiftMVIMarketingUseCase marketingUseCase, GiftMVISeriesUseCase seriesUseCase, GiftExtraRepo giftExtraRepo, C1647600srr openDialogService, InterfaceC1643320skx giftListRepository, InterfaceC1643670slW giftListPanelRepository, C1643770slg giftListService, GiftListSortDataStore listSortDataStore, InterfaceC1636450sZs roomDataService, GiftScope scope, C1649250suW receiverService, C1645770sou giftPanelLogService, GiftReceiverRepoService receiverRepoService) {
        Intrinsics.checkNotNullParameter(marketingUseCase, "marketingUseCase");
        Intrinsics.checkNotNullParameter(seriesUseCase, "seriesUseCase");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(openDialogService, "openDialogService");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(giftListPanelRepository, "giftListPanelRepository");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(listSortDataStore, "listSortDataStore");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(receiverRepoService, "receiverRepoService");
        this.e = marketingUseCase;
        this.f = seriesUseCase;
        this.g = giftExtraRepo;
        this.h = openDialogService;
        this.i = giftListRepository;
        this.j = giftListPanelRepository;
        this.k = giftListService;
        this.l = listSortDataStore;
        this.f6478m = roomDataService;
        this.n = scope;
        this.o = receiverService;
        this.p = giftPanelLogService;
        this.q = receiverRepoService;
        C21117317dg c21117317dgLIZ = LJFF(C21248617yr.LIZLLL(IGift.class)).LIZ();
        KProperty<Object>[] kPropertyArr = G;
        this.r = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.s = LJFF(-1).LIZ().LIZ(kPropertyArr[1]);
        this.f6479t = LJFF(C21248617yr.LIZLLL(IBaseUser.class)).LIZ().LIZ(kPropertyArr[2]);
        this.u = LJFF(C21248617yr.LIZLLL(GiftExtraInfo.class)).LIZ().LIZ(kPropertyArr[3]);
        this.v = LJFF(SelectStatus.IDLE).LIZ().LIZ(kPropertyArr[4]);
        BehaviorSubject<IGift> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.w = behaviorSubjectCreate;
        BehaviorSubject<Integer> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.x = behaviorSubjectCreate2;
        BehaviorSubject<ComboStatus> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create(...)");
        this.y = behaviorSubjectCreate3;
        BehaviorSubject<Long> behaviorSubjectCreate4 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate4, "create(...)");
        this.z = behaviorSubjectCreate4;
        this.A = LJIIJJI();
        BehaviorSubject<Boolean> behaviorSubjectCreate5 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate5, "create(...)");
        this.B = behaviorSubjectCreate5;
        BehaviorSubject<Boolean> behaviorSubjectCreate6 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate6, "create(...)");
        this.C = behaviorSubjectCreate6;
        this.D = -1;
        BehaviorSubject<C1651580syH> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(LJIIIIZZ());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.F = behaviorSubjectCreateDefault;
    }
}
