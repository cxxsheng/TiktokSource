package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo;

import X.AbstractC1443570nYm;
import X.C07VH;
import X.C0ADP;
import X.C0Q60;
import X.C1430710nE2;
import X.C1443580nYn;
import X.C1486800ogV;
import X.C1579790r6U;
import X.C1635670sYc;
import X.C1641900sif;
import X.C1642720sjz;
import X.C1643170ski;
import X.C1644810snM;
import X.C1645650soi;
import X.C1646440spz;
import X.C1646450sq0;
import X.C1647670sry;
import X.C1649330sue;
import X.C1650200sw3;
import X.C1651070sxS;
import X.C1651080sxT;
import X.C1651100sxV;
import X.C17HY;
import X.C17ZJ;
import X.C17ZK;
import X.C21117317dg;
import X.C21201417rF;
import X.C21223317um;
import X.C961490b1E;
import X.C968120bBv;
import X.InterfaceC1645180snx;
import X.InterfaceC1648100ssf;
import X.InterfaceC1651060sxR;
import X.InterfaceC1651140sxZ;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftExtraListModel;
import com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper;
import com.bytedance.android.livesdk.gift.model.IGiftSceneConfig;
import com.bytedance.android.livesdk.gift.model.IPageExtraWrapper;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftExtra;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS114S1200000_32;
import kotlin.jvm.internal.ALambdaS348S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS8S0110100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes27.dex */
public final class GiftExtraRepo extends BaseMVIDataStore<GiftExtraRepo> implements C07VH, InterfaceC1645180snx, InterfaceC1651060sxR, InterfaceC1651140sxZ {
    public static final C1647670sry r;
    public static final /* synthetic */ KProperty<Object>[] s;

    /* renamed from: t, reason: collision with root package name */
    public static final ReadOnlyProperty<Object, Boolean> f6485t;
    public static final ReadOnlyProperty<Object, Boolean> u;
    public static final ReadOnlyProperty<Object, Boolean> v;
    public final GiftScope e;
    public final InterfaceC1648100ssf f;
    public final C1651070sxS g;
    public final Map<Long, BehaviorSubject<AbstractC1443570nYm<IGiftExtraWrapper>>> h;
    public final Map<Long, Long> i;
    public final CompositeDisposable j;
    public final Map<Long, JsonObject> k;
    public final Map<Long, Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f6486m;
    public final boolean n;
    public final ReadOnlyProperty o;
    public final ReadOnlyProperty p;
    public final InterfaceC21118217dp q;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.j.clear();
    }

    @Override // com.bytedance.android.anya.BaseMVIDataStore
    public final boolean LIZJ() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LIZ();
    }

    public final InterfaceC21118217dp<GiftExtraRepo, Map<String, IGiftSceneConfig>> LJIIZILJ() {
        return (InterfaceC21118217dp) this.p.getValue(this, s[1]);
    }

    public final InterfaceC21118217dp<GiftExtraRepo, C968120bBv> LJIJ() {
        return (InterfaceC21118217dp) this.o.getValue(this, s[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftExtraRepo.class, "updateGifts", "getUpdateGifts()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftExtraRepo.class, "sortSceneUpdateConfig", "getSortSceneUpdateConfig()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftExtraRepo.class, "sortSceneConfigMap", "getSortSceneConfigMap()Ljava/util/Map;", 0);
        Reflection.property1(propertyReference1Impl3);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        r = new C1647670sry();
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_gift_extra_callback_scheduler_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        KProperty<?>[] kPropertyArr = C1647670sry.LIZ;
        f6485t = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_gift_extra_request_advance_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        u = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_gift_extra_callback_io_thread", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        v = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
    }

    public final Long LJIIJJI(long j) {
        return (Long) ((LinkedHashMap) this.i).get(Long.valueOf(j));
    }

    public final IGiftSceneConfig LJIILLIIL(String str) {
        return (IGiftSceneConfig) ((Map) this.q.getValue(this, s[2])).get(str);
    }

    @Override // X.InterfaceC1651060sxR
    public final Single<C1651080sxT> updateGiftExtraInfoById(final List<Long> giftIds) {
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        Single<C1651080sxT> singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo.updateGiftExtraInfoById.1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C1651080sxT> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                GiftExtraRepo.LJJI(GiftExtraRepo.this, "updateGiftExtraInfoById", giftIds, null, new ALambdaS916S0100000_32(emitter, (SingleEmitter<C1651080sxT>) 326), new ALambdaS348S0300000_32(GiftExtraRepo.this, (GiftExtraRepo) giftIds, (List<Long>) emitter, (SingleEmitter<C1651080sxT>) 2), 4);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public final GiftExtraInfo LJIIJ(long j) {
        AbstractC1443570nYm abstractC1443570nYm;
        IGiftExtraWrapper iGiftExtraWrapper;
        BehaviorSubject behaviorSubject = (BehaviorSubject) ((LinkedHashMap) this.h).get(Long.valueOf(j));
        if (behaviorSubject != null && (abstractC1443570nYm = (AbstractC1443570nYm) behaviorSubject.getValue()) != null && (iGiftExtraWrapper = (IGiftExtraWrapper) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null) {
            return iGiftExtraWrapper.getDecoded();
        }
        return null;
    }

    public final JsonObject LJIILIIL(int i) {
        byte[] rawPB;
        JsonObject rawJson;
        String str;
        C1651070sxS c1651070sxS = this.g;
        long j = i;
        IPageExtraWrapper iPageExtraWrapper = c1651070sxS.c.get(Long.valueOf(j));
        String str2 = null;
        if (iPageExtraWrapper != null) {
            rawPB = iPageExtraWrapper.getRawPB();
        } else {
            rawPB = null;
        }
        IPageExtraWrapper iPageExtraWrapper2 = c1651070sxS.c.get(Long.valueOf(j));
        if (iPageExtraWrapper2 != null) {
            rawJson = iPageExtraWrapper2.getRawJson();
        } else {
            rawJson = null;
        }
        C961490b1E c961490b1E = c1651070sxS.d;
        if (c961490b1E != null) {
            str = c961490b1E.LIZIZ;
            str2 = c961490b1E.LIZ;
        } else {
            str = null;
        }
        if (!c1651070sxS.b) {
            JsonObject jsonObject = (JsonObject) ((LinkedHashMap) c1651070sxS.a).get(Integer.valueOf(i));
            if (jsonObject == null) {
                JsonObject jsonObjectLIZ = C1430710nE2.LIZ(rawPB, rawJson, str, str2);
                c1651070sxS.a.put(Integer.valueOf(i), jsonObjectLIZ);
                return jsonObjectLIZ;
            }
            return jsonObject;
        }
        c1651070sxS.b = false;
        JsonObject jsonObjectLIZ2 = C1430710nE2.LIZ(rawPB, rawJson, str, str2);
        c1651070sxS.a.put(Integer.valueOf(i), jsonObjectLIZ2);
        return jsonObjectLIZ2;
    }

    public final DIYGiftCardInfo LJIILL(Long l) {
        DIYGiftToolbarInfo diyGiftToolbarInfo;
        Long longOrNull;
        if (l != null) {
            l.longValue();
            GiftExtraInfo giftExtraInfoLJIIJ = LJIIJ(l.longValue());
            if (giftExtraInfoLJIIJ != null && (diyGiftToolbarInfo = giftExtraInfoLJIIJ.getDiyGiftToolbarInfo()) != null) {
                String str = C1649330sue.LJII().get(l.toString());
                if (str != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                } else {
                    longOrNull = null;
                }
                DIYGiftCardInfo dIYGiftCardInfo = (DIYGiftCardInfo) CollectionsKt___CollectionsKt.getOrNull(diyGiftToolbarInfo.getForceIndexCards(), 0);
                if (dIYGiftCardInfo == null) {
                    return null;
                }
                if (longOrNull != null && dIYGiftCardInfo.getStartTime() <= longOrNull.longValue()) {
                    return null;
                }
                return dIYGiftCardInfo;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1645180snx
    public final void LIZ(long j, List giftIds) {
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        Observable<Long> observableTimer = Observable.timer(j, TimeUnit.SECONDS);
        GiftManagerKt giftManagerKt = GiftManagerKt.LIZ;
        boolean z = this.f6486m;
        giftManagerKt.getClass();
        RxUtilKt.LIZIZ(observableTimer.compose(GiftManagerKt.LJJIIZ(z)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS114S1200000_32(this, (GiftExtraRepo) giftIds, (List<Long>) "send gift", (String) 5), 193)), this.j);
    }

    public final IGiftBuffInfo LJIIIIZZ(int i, long j) {
        GiftExtraInfo giftExtraInfoLJIIJ;
        List<IGiftBuffInfo> giftBuffInfos;
        Object next;
        if (i != 0 && (giftExtraInfoLJIIJ = LJIIJ(j)) != null && (giftBuffInfos = giftExtraInfoLJIIJ.getGiftBuffInfos()) != null) {
            Iterator<T> it = giftBuffInfos.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((IGiftBuffInfo) next).getBuffLevel() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IGiftBuffInfo iGiftBuffInfo = (IGiftBuffInfo) next;
            if (iGiftBuffInfo != null) {
                return iGiftBuffInfo;
            }
        }
        return null;
    }

    public final void LJJIFFI(long j, IGiftExtraWrapper iGiftExtraWrapper) {
        this.l.put(Long.valueOf(j), Boolean.TRUE);
        Map<Long, BehaviorSubject<AbstractC1443570nYm<IGiftExtraWrapper>>> map = this.h;
        Long lValueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object objCreateDefault = linkedHashMap.get(lValueOf);
        if (objCreateDefault == null) {
            objCreateDefault = BehaviorSubject.createDefault(C1579790r6U.LIZ(iGiftExtraWrapper));
            Intrinsics.checkNotNullExpressionValue(objCreateDefault, "createDefault(...)");
            linkedHashMap.put(lValueOf, objCreateDefault);
        }
        ((BehaviorSubject) objCreateDefault).onNext(C1579790r6U.LIZ(iGiftExtraWrapper));
    }

    public final void LJJII(long j, IGiftExtraWrapper extraInfo, boolean z) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        LJJIFFI(j, extraInfo);
        if (C1646450sq0.LJII().LIZJ()) {
            LIZLLL("updateExtra", new ALambdaS8S0110100_32(this, j, z, 1));
            return;
        }
        C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
        if (c1642720sjzLIZLLL == null) {
            return;
        }
        c1642720sjzLIZLLL.LIZ(new RefreshGiftExtra(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j)), z));
    }

    @Override // X.InterfaceC1651060sxR
    public final Observable<C1651100sxV> observeGiftExtraInfoById(final long j, final String str, final String str2) {
        Map<Long, BehaviorSubject<AbstractC1443570nYm<IGiftExtraWrapper>>> map = this.h;
        Long lValueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object objCreateDefault = linkedHashMap.get(lValueOf);
        if (objCreateDefault == null) {
            objCreateDefault = BehaviorSubject.createDefault(C1443580nYn.LIZ);
            Intrinsics.checkNotNullExpressionValue(objCreateDefault, "createDefault(...)");
            linkedHashMap.put(lValueOf, objCreateDefault);
        }
        Observable<C1651100sxV> map2 = ((Observable) objCreateDefault).map(new AFunctionS464S0100000_32((Function1) new Function1<AbstractC1443570nYm<? extends IGiftExtraWrapper>, C1651100sxV>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo.observeGiftExtraInfoById.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1651100sxV invoke(AbstractC1443570nYm<? extends IGiftExtraWrapper> abstractC1443570nYm) {
                GiftExtraInfo decoded;
                byte[] rawPB;
                AbstractC1443570nYm<? extends IGiftExtraWrapper> it = abstractC1443570nYm;
                Intrinsics.checkNotNullParameter(it, "it");
                C1651100sxV c1651100sxV = new C1651100sxV();
                GiftExtraRepo giftExtraRepo = GiftExtraRepo.this;
                long j2 = j;
                String str3 = str;
                String str4 = str2;
                IGiftExtraWrapper iGiftExtraWrapper = (IGiftExtraWrapper) C1579790r6U.LIZIZ(it);
                JsonObject rawJson = null;
                if (iGiftExtraWrapper != null) {
                    decoded = iGiftExtraWrapper.getDecoded();
                } else {
                    decoded = null;
                }
                c1651100sxV.LIZIZ(decoded);
                IGiftExtraWrapper iGiftExtraWrapper2 = (IGiftExtraWrapper) C1579790r6U.LIZIZ(it);
                if (iGiftExtraWrapper2 != null) {
                    rawPB = iGiftExtraWrapper2.getRawPB();
                } else {
                    rawPB = null;
                }
                IGiftExtraWrapper iGiftExtraWrapper3 = (IGiftExtraWrapper) C1579790r6U.LIZIZ(it);
                if (iGiftExtraWrapper3 != null) {
                    rawJson = iGiftExtraWrapper3.getRawJson();
                }
                c1651100sxV.LIZJ(giftExtraRepo.LJIIIZ(j2, rawPB, rawJson, str3, str4));
                return c1651100sxV;
            }
        }, 15));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    public GiftExtraRepo(GiftScope scope, InterfaceC1648100ssf revUplinkCompat, C1651070sxS pageExtraDataSource) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(revUplinkCompat, "revUplinkCompat");
        Intrinsics.checkNotNullParameter(pageExtraDataSource, "pageExtraDataSource");
        this.e = scope;
        this.f = revUplinkCompat;
        this.g = pageExtraDataSource;
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new CompositeDisposable();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        C1647670sry c1647670sry = r;
        c1647670sry.getClass();
        ReadOnlyProperty<Object, Boolean> readOnlyProperty = f6485t;
        KProperty<?>[] kPropertyArr = C1647670sry.LIZ;
        this.f6486m = readOnlyProperty.getValue(c1647670sry, kPropertyArr[0]).booleanValue();
        this.n = v.getValue(c1647670sry, kPropertyArr[2]).booleanValue();
        C21117317dg c21117317dgLIZ = LJFF(new C968120bBv((List) null, false, 7)).LIZ();
        KProperty<Object>[] kPropertyArr2 = s;
        this.o = c21117317dgLIZ.LIZ(kPropertyArr2[0]);
        this.p = LJFF(MapsKt__MapsKt.emptyMap()).LIZ().LIZ(kPropertyArr2[1]);
        this.q = LJIIZILJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJIILJJIL(long r8, long r10, java.util.ArrayList<com.bytedance.android.livesdk.gift.model.PluginInfo> r12) {
        /*
            r7 = this;
            if (r12 == 0) goto Le
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto Le
            r0 = 0
        L9:
            r5 = 0
            if (r0 == 0) goto L10
            return r5
        Le:
            r0 = 1
            goto L9
        L10:
            java.util.HashMap r1 = X.C1649330sue.LIZIZ()
            java.lang.String r0 = java.lang.String.valueOf(r8)
            java.lang.Object r0 = r1.get(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L56
            java.util.Iterator r4 = r0.iterator()
        L24:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L56
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo r3 = new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo
            r3.<init>()
            r3.convertFromString(r0)
            java.util.ArrayList r0 = X.C1651930syq.LJFF(r3)
            boolean r0 = X.C1651930syq.LJI(r0, r12)
            if (r0 == 0) goto L24
            long r1 = r3.getTotalDiamonds()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L24
            boolean r0 = r3.isNewCard()
            if (r0 == 0) goto Ld3
            long r0 = r3.getTotalDiamonds()
        L54:
            long r0 = r0 + r10
            return r0
        L56:
            com.bytedance.android.livesdk.gift.model.GiftExtraInfo r0 = r7.LJIIJ(r8)
            if (r0 == 0) goto L87
            com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo r0 = r0.getDiyGiftToolbarInfo()
            if (r0 == 0) goto L87
            java.util.List r0 = r0.getCards()
            if (r0 == 0) goto L87
            java.util.Iterator r2 = r0.iterator()
        L6c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r1 = r2.next()
            com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r1 = (com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo) r1
            java.util.ArrayList r0 = X.C1651930syq.LJFF(r1)
            boolean r0 = X.C1651930syq.LJI(r0, r12)
            if (r0 == 0) goto L6c
            long r0 = r1.getTotalDiamonds()
            goto L54
        L87:
            com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope r2 = X.C1650630swk.LIZIZ()
            if (r2 == 0) goto Ld1
            com.bytedance.android.scope.ScopeManager r1 = com.bytedance.android.scope.ScopeManager.LIZ
            java.lang.Class<X.0svK> r0 = X.C1649750svK.class
            r1.getClass()
            java.lang.Object r0 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r0)
        L98:
            X.0svK r0 = (X.C1649750svK) r0
            if (r0 == 0) goto Ld8
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo>> r1 = r0.c
            java.lang.String r0 = java.lang.String.valueOf(r8)
            java.lang.Object r0 = r1.get(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto Ld8
            java.util.Iterator r4 = r0.iterator()
        Lae:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Ld8
            java.lang.Object r3 = r4.next()
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo r3 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo) r3
            java.util.ArrayList r0 = X.C1651930syq.LJFF(r3)
            boolean r0 = X.C1651930syq.LJI(r0, r12)
            if (r0 == 0) goto Lae
            long r1 = r3.getTotalDiamonds()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto Lae
            long r0 = r3.getTotalDiamonds()
            goto L54
        Ld1:
            r0 = 0
            goto L98
        Ld3:
            long r0 = r3.getTotalDiamonds()
            return r0
        Ld8:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo.LJIILJJIL(long, long, java.util.ArrayList):long");
    }

    public final void LJIL(final List<Long> list, final C0ADP c0adp, final String str) {
        Object objLJFF;
        Object objLJFF2;
        ArrayList arrayList = new ArrayList(list);
        if (c0adp != null) {
            for (IGiftExtraWrapper iGiftExtraWrapper : c0adp.getGiftExtras()) {
                GiftExtraInfo decoded = iGiftExtraWrapper.getDecoded();
                arrayList.remove(Long.valueOf(decoded.getGiftId()));
                LJJIFFI(decoded.getGiftId(), iGiftExtraWrapper);
                SubscribeGiftPackInfo subscribeGiftPackInfo = decoded.getSubscribeGiftPackInfo();
                if (subscribeGiftPackInfo != null) {
                    this.i.put(Long.valueOf(subscribeGiftPackInfo.getRelatedGiftId()), Long.valueOf(decoded.getGiftId()));
                }
                Iterator<T> it = decoded.getGiftBuffInfos().iterator();
                while (it.hasNext()) {
                    this.i.put(Long.valueOf(((IGiftBuffInfo) it.next()).getBuffGiftId()), Long.valueOf(decoded.getGiftId()));
                }
            }
            boolean zLIZJ = C1646450sq0.LJII().LIZJ();
            C21201417rF.LIZ.getClass();
            final boolean mergeGiftExtraMutate = C21201417rF.LJJIII.getMergeGiftExtraMutate();
            if (!zLIZJ || !mergeGiftExtraMutate) {
                LIZLLL("sortSceneConfig", new ALambdaS505S0200000_32(this, c0adp, 110));
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                objLJFF = null;
                if (!it2.hasNext()) {
                    break;
                }
                Long l = (Long) it2.next();
                this.k.remove(l);
                Intrinsics.checkNotNull(l);
                LJJIFFI(l.longValue(), null);
            }
            C1651070sxS c1651070sxS = this.g;
            Map<Long, ? extends IPageExtraWrapper> newData = MapsKt__MapsKt.toMap(c0adp.getPageExtra());
            c1651070sxS.getClass();
            Intrinsics.checkNotNullParameter(newData, "newData");
            c1651070sxS.b = true;
            c1651070sxS.c = newData;
            if (((Boolean) C1646440spz.LJLIL.getValue(null, C1646440spz.LIZ[78])).booleanValue()) {
                C17ZK.j4.getClass();
                GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
                if (giftPanelScopeLIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF2 = ScopeManager.LJFF(giftPanelScopeLIZ, GiftDialogStateDataStore.class);
                } else {
                    objLJFF2 = null;
                }
                GiftDialogStateDataStore giftDialogStateDataStore = (GiftDialogStateDataStore) objLJFF2;
                if (giftDialogStateDataStore != null) {
                    long jLJIILIIL = giftDialogStateDataStore.LJIILIIL();
                    if ((c1651070sxS.c.get(Long.valueOf(jLJIILIIL)) != null && newData.get(Long.valueOf(jLJIILIIL)) == null) || newData.get(Long.valueOf(jLJIILIIL)) != null) {
                        GiftPanelScope giftPanelScopeLIZ2 = C17ZJ.LIZ();
                        if (giftPanelScopeLIZ2 != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ2, GiftDialogStateDataStore.class);
                        }
                        GiftDialogStateDataStore giftDialogStateDataStore2 = (GiftDialogStateDataStore) objLJFF;
                        if (giftDialogStateDataStore2 != null) {
                            giftDialogStateDataStore2.F.onNext(giftDialogStateDataStore2.LJIIIIZZ());
                        }
                    }
                }
            } else {
                C17ZK.j4.getClass();
                GiftPanelScope giftPanelScopeLIZ3 = C17ZJ.LIZ();
                if (giftPanelScopeLIZ3 != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ3, GiftDialogStateDataStore.class);
                }
                GiftDialogStateDataStore giftDialogStateDataStore3 = (GiftDialogStateDataStore) objLJFF;
                if (giftDialogStateDataStore3 != null) {
                    giftDialogStateDataStore3.F.onNext(giftDialogStateDataStore3.LJIIIIZZ());
                }
            }
            if (zLIZJ) {
                LIZLLL("giftExtraProcessResult", new Function1<InterfaceC21118017dn<GiftExtraRepo>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo$processResult$1$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC21118017dn<GiftExtraRepo> interfaceC21118017dn) {
                        InterfaceC21118017dn<GiftExtraRepo> mutateExternal = interfaceC21118017dn;
                        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
                        if (mergeGiftExtraMutate) {
                            InterfaceC21118217dp<GiftExtraRepo, Map<String, IGiftSceneConfig>> interfaceC21118217dpLJIIZILJ = this.LJIIZILJ();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.putAll(c0adp.getSceneConfigMap());
                            mutateExternal.LIZ(interfaceC21118217dpLJIIZILJ, linkedHashMap);
                        }
                        mutateExternal.LIZ(this.LJIJ(), new C968120bBv(list, false, str));
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
            if (c1642720sjzLIZLLL == null) {
                return;
            }
            c1642720sjzLIZLLL.LIZ(new RefreshGiftExtra(list, false));
        }
    }

    public final void LJJ(List<Long> giftIds, final String source, IBaseUser iBaseUser, final Function0<Unit> callback) {
        String idString;
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncGiftExtra source=");
        sb.append(source);
        sb.append(" giftIds=");
        sb.append(giftIds);
        sb.append(" receiver=");
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        sb.append(idString);
        C21223317um.LIZLLL("ttlive_gift_extra", StringBuilderCache.release(sb));
        LJJI(this, source, giftIds, iBaseUser, null, new Function2<List<? extends Long>, C0ADP, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo$syncGiftExtra$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends Long> list, C0ADP c0adp) {
                List<? extends Long> requestGiftIds = list;
                Intrinsics.checkNotNullParameter(requestGiftIds, "requestGiftIds");
                this.this$0.LJIL(requestGiftIds, c0adp, source);
                callback.invoke();
                return Unit.INSTANCE;
            }
        }, 8);
    }

    public final JsonObject LJIIIZ(long j, byte[] bArr, JsonObject jsonObject, String str, String str2) {
        if (!Intrinsics.areEqual(((LinkedHashMap) this.l).get(Long.valueOf(j)), Boolean.TRUE)) {
            JsonObject jsonObject2 = (JsonObject) ((LinkedHashMap) this.k).get(Long.valueOf(j));
            if (jsonObject2 == null) {
                JsonObject jsonObjectLIZ = C1430710nE2.LIZ(bArr, jsonObject, str, str2);
                this.k.put(Long.valueOf(j), jsonObjectLIZ);
                return jsonObjectLIZ;
            }
            return jsonObject2;
        }
        this.l.put(Long.valueOf(j), Boolean.FALSE);
        JsonObject jsonObjectLIZ2 = C1430710nE2.LIZ(bArr, jsonObject, str, str2);
        this.k.put(Long.valueOf(j), jsonObjectLIZ2);
        return jsonObjectLIZ2;
    }

    @Override // X.InterfaceC1651140sxZ
    public final Observable<List<GiftExtraInfo>> LIZIZ(String giftIds, String toRoomId, String fromRoomId, String fromAnchorId, String toUserId) {
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        Intrinsics.checkNotNullParameter(toRoomId, "toRoomId");
        Intrinsics.checkNotNullParameter(fromRoomId, "fromRoomId");
        Intrinsics.checkNotNullParameter(fromAnchorId, "fromAnchorId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        new C1635670sYc(c1643170ski.LIZIZ).LIZ("to_room_id", toRoomId);
        C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
        c1644810snM.LIZ("gift_ids", giftIds);
        c1644810snM.LIZ("to_user_id", toUserId);
        c1644810snM.LIZ("from_anchor_id", fromAnchorId);
        c1644810snM.LIZ("from_room_id", fromRoomId);
        Observable<List<GiftExtraInfo>> map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/gift/extra/", TypesJVMKt.getJavaType(Reflection.typeOf(IGiftExtraListModel.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).map(new AFunctionS464S0100000_32((Function1) AFLambdaS357S0000000_5.get$arr$(56), 15));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJI(final com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo r36, final java.lang.String r37, java.util.List r38, com.bytedance.android.live.base.model.user.IBaseUser r39, kotlin.jvm.functions.Function1 r40, final kotlin.jvm.functions.Function2 r41, int r42) {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo.LJJI(com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo, java.lang.String, java.util.List, com.bytedance.android.live.base.model.user.IBaseUser, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, int):void");
    }

    public static void LJIJJ(List list, StringBuilder sb, String str, long j, long j2, long j3, Throwable th, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j3;
        if (list != null && !list.isEmpty()) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1645650soi.LJJJJIZL(str, jCurrentTimeMillis, string, j, j2, th, z);
            return;
        }
        C1645650soi.LJJJJIZL(str, jCurrentTimeMillis, "0", j, j2, th, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJI(java.util.List r5, java.lang.StringBuilder r6, java.lang.String r7, long r8, long r10, com.bytedance.android.livesdk.gift.model.IGiftExtraListModel r12, java.lang.Throwable r13, boolean r14) {
        /*
            if (r14 != 0) goto L3
            return
        L3:
            if (r5 == 0) goto Lb
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto Ld
        Lb:
            java.lang.String r6 = "0"
        Ld:
            java.lang.String r5 = ", fromRoomId = "
            java.lang.String r4 = ", toRoomId = "
            java.lang.String r3 = ", source = "
            java.lang.String r2 = "GiftExtraRepo"
            if (r13 == 0) goto L55
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "syncGiftExtraFailed, giftIds = "
            r1.append(r0)
            r1.append(r6)
            r1.append(r3)
            r1.append(r7)
            r1.append(r4)
            r1.append(r8)
            r1.append(r5)
            r1.append(r10)
            java.lang.String r0 = ", throwable.msg = "
            r1.append(r0)
            java.lang.String r0 = X.C284160AyB.LIZ(r13)
            r1.append(r0)
            java.lang.String r0 = ", throwable.errorcode = "
            r1.append(r0)
            int r0 = X.C21236917wy.LIZ(r13)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21223317um.LIZ(r2, r0)
        L54:
            return
        L55:
            if (r12 == 0) goto L54
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "syncGiftExtraSuccess, giftIds = "
            r1.append(r0)
            r1.append(r6)
            r1.append(r3)
            r1.append(r7)
            r1.append(r4)
            r1.append(r8)
            r1.append(r5)
            r1.append(r10)
            java.lang.String r0 = ", giftExtraListModel = "
            r1.append(r0)
            com.google.gson.Gson r0 = com.bytedance.android.live.GsonHelper.get()
            java.lang.String r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r12)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21223317um.LIZ(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo.LJIJI(java.util.List, java.lang.StringBuilder, java.lang.String, long, long, com.bytedance.android.livesdk.gift.model.IGiftExtraListModel, java.lang.Throwable, boolean):void");
    }
}
