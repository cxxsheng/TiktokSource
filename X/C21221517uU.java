package X;

import Y.AConsumerS102S0100000_15;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS109S0000000_15;
import Y.AObjectS134S0000000_43;
import Y.AObjectS279S0000000_43;
import Y.AObjectS332S0100000_43;
import android.net.Uri;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.revenue.platform.api.core.Uris;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.vivo.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.17uU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21221517uU implements InterfaceC1651680syR, C07VH {
    public final C21221817uX a;
    public final C21221917uY b;
    public final InterfaceC21223517uo c;
    public final InterfaceC1636450sZs d;
    public final C21222617uf e;
    public final InterfaceC21124717es f;
    public final InterfaceC1643240skp g;
    public final InterfaceC21226117vE h;
    public final InterfaceC21207317sC i;
    public final InterfaceC21225117v4 j;
    public final C21222317uc k;
    public final InterfaceC21223717uq l;

    /* renamed from: m, reason: collision with root package name */
    public final C21224517uy f4449m;
    public final C21222817uh n;

    @Override // X.InterfaceC1651680syR
    public final void endScrollGiftPanel(int i, int i2) {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1651680syR
    public final void comboCountDownFinish() {
        this.a.LIZ();
    }

    @Override // X.InterfaceC1651680syR
    public final void focusOnGiftDialog() {
        this.e.a.refreshAvailableDiamonds("gift_panel");
    }

    @Override // X.InterfaceC1651680syR
    public final void dismissGiftDialog(String str) {
        this.h.i60();
    }

    @Override // X.InterfaceC1651680syR
    public final void changeTab(int i) {
        C21221817uX c21221817uX = this.a;
        c21221817uX.getClass();
        C745440T5v c745440T5v = new C745440T5v(i);
        if (!Intrinsics.areEqual(c21221817uX.i.getValue(), c745440T5v)) {
            c21221817uX.i.onNext(c745440T5v);
            c21221817uX.LIZ();
            c21221817uX.LIZIZ();
        }
        this.a.LIZIZ();
        this.a.LIZ();
    }

    @Override // X.InterfaceC1651680syR
    public final void startScrollGiftPanel(int i, int i2) {
        this.a.LIZ();
    }

    @Override // X.InterfaceC1651680syR
    public final void selectGift(int i, int i2, long j) {
        List list;
        Observable observableJust;
        Disposable disposableSubscribe;
        C21224517uy c21224517uy = this.f4449m;
        final IGift iGiftFindGiftById = this.j.findGiftById(j);
        new Object(iGiftFindGiftById) { // from class: X.17us
            public final T LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = iGiftFindGiftById;
            }
        };
        c21224517uy.getClass();
        C21126417f9 c21126417f9 = c21224517uy.a;
        c21126417f9.getClass();
        if ((iGiftFindGiftById instanceof IGift) && iGiftFindGiftById.getType() == 3) {
            IRoom iRoomK6 = c21126417f9.a.k6();
            if (c21126417f9.e == null && !c21126417f9.d) {
                Uris uris = Uris.INSTANCE;
                Uri.Builder builderBuildUpon = uris.parse("sslocal://webcast_lynxview").buildUpon();
                Uri.Builder builderBuildUpon2 = uris.parse(C21126417f9.f).buildUpon();
                IBaseUser owner = iRoomK6.getOwner();
                if (owner != null) {
                    builderBuildUpon2.appendQueryParameter("anchor_id", owner.getIdString());
                }
                builderBuildUpon2.appendQueryParameter("room_id", iRoomK6.getIdStr());
                Uri uriBuild = builderBuildUpon2.build();
                for (String str : uriBuild.getQueryParameterNames()) {
                    builderBuildUpon.appendQueryParameter(str, uriBuild.getQueryParameter(str));
                }
                InterfaceC21124817et interfaceC21124817et = c21126417f9.b;
                C1634510sWk c1634510sWkLIZ = C21069417Qj.LIZ(new C11I3());
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                DisposableKt.bind(interfaceC21124817et.openHybridDialogAsync(c1634510sWkLIZ, string, null).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c21126417f9, 399), 721), new AConsumerS102S0100000_15((Object) new AObjectS109S0000000_15(2), 321)), c21126417f9.c);
                c21126417f9.d = true;
                return;
            }
            return;
        }
        C21221817uX c21221817uX = this.a;
        c21221817uX.getClass();
        C21223017uj c21223017uj = new C21223017uj(i, i2, 0, 0L);
        IGift iGiftFindGiftById2 = c21221817uX.f.findGiftById(j);
        if (iGiftFindGiftById2 != null && (((int) iGiftFindGiftById2.getReqExtraType()) & 2) == 2) {
            C21222517ue c21222517ue = c21221817uX.g;
            List giftIds = List_jvmAndroidSharedKt.kmpListOf(Long.valueOf(j));
            c21222517ue.getClass();
            Intrinsics.checkNotNullParameter(giftIds, "giftIds");
            GiftScope giftScope = c21222517ue.c;
            ScopeManager.LIZ.getClass();
            C21222417ud c21222417ud = (C21222417ud) ((C07VH) ScopeManager.LJFF(giftScope, C21222417ud.class));
            if (c21222417ud != null && (list = (List) c21222417ud.oq0(3, false).getValue()) != null && (true ^ list.isEmpty())) {
                if (giftIds.isEmpty()) {
                    Observable observableFromIterable = Observable.fromIterable(list);
                    Intrinsics.checkNotNullExpressionValue(observableFromIterable, "fromIterable(iterable)");
                    Scheduler schedulerIo = Schedulers.io();
                    Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                    Observable map = observableFromIterable.observeOn(schedulerIo).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(131), 83));
                    ArrayList arrayList = new ArrayList();
                    final AObjectS279S0000000_43 aObjectS279S0000000_43 = new AObjectS279S0000000_43(3);
                    observableJust = map.reduce(arrayList, new BiFunction() { // from class: X.17up
                        @Override // io.reactivex.functions.BiFunction
                        public final Object apply(Object p0, Object p1) {
                            Function2 function2 = aObjectS279S0000000_43;
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            Intrinsics.checkNotNullParameter(p1, "p1");
                            return function2.invoke(p0, p1);
                        }
                    }).toObservable();
                } else {
                    observableJust = Observable.just(giftIds);
                    Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
                }
                Intrinsics.checkNotNull(observableJust, "null cannot be cast to non-null type io.reactivex.Observable<out kotlin.collections.List<kotlin.Long>>");
                Observable observableFlatMap = observableJust.flatMap(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(c21222517ue, 253), 84));
                if (observableFlatMap != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableFlatMap.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c21222517ue, 252), 503), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(133), BuildConfig.VERSION_CODE))) != null) {
                        DisposableKt.bind(disposableSubscribe, c21222517ue.e);
                    }
                }
            }
        }
        c21221817uX.k.onNext(c21223017uj);
        this.a.LIZ();
    }

    @Override // X.InterfaceC1651680syR
    public final void startSendGiftOnDialog(int i, int i2, long j, int i3, int i4, InterfaceC21221417uT interfaceC21221417uT, InterfaceC21218117tw propParams) {
        boolean zBooleanValue;
        long jLongValue;
        Long longOrNull;
        List<InterfaceC21220717uM> pageList;
        InterfaceC21220717uM interfaceC21220717uM;
        InterfaceC21221417uT interfaceC21221417uT2 = interfaceC21221417uT;
        Intrinsics.checkNotNullParameter(propParams, "propParams");
        InterfaceC21219517uA value = this.b.k.getValue();
        String strFH0 = this.c.FH0();
        int i5 = (int) j;
        if (value != null && (pageList = value.getPageList()) != null && (interfaceC21220717uM = (InterfaceC21220717uM) CollectionsKt___CollectionsKt.getOrNull(pageList, i)) != null) {
            interfaceC21220717uM.getTabName();
        }
        long jLongValue2 = 0;
        if (interfaceC21221417uT2 != null) {
            interfaceC21221417uT2.setConfigIdStr(interfaceC21221417uT2.getConfigIdStr());
            String configIdStr = interfaceC21221417uT2.getConfigIdStr();
            if (configIdStr != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(configIdStr)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            interfaceC21221417uT2.setConfigId(jLongValue);
        } else {
            interfaceC21221417uT2 = null;
        }
        Boolean boolIsProp = propParams.isProp();
        if (boolIsProp != null) {
            zBooleanValue = boolIsProp.booleanValue();
        } else {
            zBooleanValue = false;
        }
        propParams.getRefId();
        Long propDefId = propParams.getPropDefId();
        if (propDefId != null) {
            jLongValue2 = propDefId.longValue();
        }
        LIZ(strFH0, i5, 0, 1, i2, i, i4, i3, interfaceC21221417uT2, zBooleanValue, (int) jLongValue2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1651680syR
    public final void continueSendGiftOnDialog(int i, int i2, int i3, long j, int i4, int i5, InterfaceC21221417uT interfaceC21221417uT, InterfaceC21218117tw propParams) {
        String strLIZIZ;
        int iLIZ;
        boolean zBooleanValue;
        long jLongValue;
        Long longOrNull;
        List<InterfaceC21220717uM> pageList;
        InterfaceC21220717uM interfaceC21220717uM;
        InterfaceC21221417uT interfaceC21221417uT2 = interfaceC21221417uT;
        Intrinsics.checkNotNullParameter(propParams, "propParams");
        C21221817uX c21221817uX = this.a;
        c21221817uX.getClass();
        C21224117uu c21224117uu = (C21224117uu) new BehaviorObservableImpl(c21221817uX.j).getValue();
        InterfaceC21219517uA value = this.b.k.getValue();
        if (c21224117uu != null) {
            strLIZIZ = c21224117uu.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        int i6 = (int) j;
        if (c21224117uu != null) {
            iLIZ = c21224117uu.LIZ();
        } else {
            iLIZ = 0;
        }
        if (value != null && (pageList = value.getPageList()) != null && (interfaceC21220717uM = (InterfaceC21220717uM) CollectionsKt___CollectionsKt.getOrNull(pageList, i)) != null) {
            interfaceC21220717uM.getTabName();
        }
        long jLongValue2 = 0;
        if (interfaceC21221417uT2 != null) {
            String configIdStr = interfaceC21221417uT2.getConfigIdStr();
            if (configIdStr != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(configIdStr)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            interfaceC21221417uT2.setConfigId(jLongValue);
        } else {
            interfaceC21221417uT2 = null;
        }
        Boolean boolIsProp = propParams.isProp();
        if (boolIsProp != null) {
            zBooleanValue = boolIsProp.booleanValue();
        } else {
            zBooleanValue = false;
        }
        propParams.getRefId();
        Long propDefId = propParams.getPropDefId();
        if (propDefId != null) {
            jLongValue2 = propDefId.longValue();
        }
        LIZ(strLIZIZ, i6, iLIZ, i3, i2, i, i4, i5, interfaceC21221417uT2, zBooleanValue, (int) jLongValue2);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf A[PHI: r21
      0x00cf: PHI (r21v4 java.lang.String) = (r21v0 java.lang.String), (r21v5 java.lang.String) binds: [B:42:0x00cd, B:40:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f A[PHI: r21
      0x010f: PHI (r21v1 java.lang.String) = (r21v0 java.lang.String), (r21v4 java.lang.String) binds: [B:42:0x00cd, B:44:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r23, int r24, int r25, int r26, int r27, int r28, int r29, int r30, X.InterfaceC21221417uT r31, boolean r32, int r33) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21221517uU.LIZ(java.lang.String, int, int, int, int, int, int, int, X.17uT, boolean, int):void");
    }

    public C21221517uU(C21221817uX giftDialogOperationDataStore, C21221917uY giftListShowDataStore, InterfaceC21223517uo sendGiftService, InterfaceC1636450sZs coreRoomDataService, C21222617uf giftRechargeDataStore, C21224617uz giftBuffCardDataStore, InterfaceC21124717es routerService, InterfaceC1643240skp toastService, InterfaceC21226117vE openGiftDialogService, InterfaceC21207317sC profitService, InterfaceC21225117v4 giftDetailRepository, C21222317uc extraDataStore, InterfaceC21223717uq logService, C21224517uy giftSendInterceptorService, C21222017uZ propListRoomRepository, C21222817uh bigGiftComboDialogService) {
        Intrinsics.checkNotNullParameter(giftDialogOperationDataStore, "giftDialogOperationDataStore");
        Intrinsics.checkNotNullParameter(giftListShowDataStore, "giftListShowDataStore");
        Intrinsics.checkNotNullParameter(sendGiftService, "sendGiftService");
        Intrinsics.checkNotNullParameter(coreRoomDataService, "coreRoomDataService");
        Intrinsics.checkNotNullParameter(giftRechargeDataStore, "giftRechargeDataStore");
        Intrinsics.checkNotNullParameter(giftBuffCardDataStore, "giftBuffCardDataStore");
        Intrinsics.checkNotNullParameter(routerService, "routerService");
        Intrinsics.checkNotNullParameter(toastService, "toastService");
        Intrinsics.checkNotNullParameter(openGiftDialogService, "openGiftDialogService");
        Intrinsics.checkNotNullParameter(profitService, "profitService");
        Intrinsics.checkNotNullParameter(giftDetailRepository, "giftDetailRepository");
        Intrinsics.checkNotNullParameter(extraDataStore, "extraDataStore");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(giftSendInterceptorService, "giftSendInterceptorService");
        Intrinsics.checkNotNullParameter(propListRoomRepository, "propListRoomRepository");
        Intrinsics.checkNotNullParameter(bigGiftComboDialogService, "bigGiftComboDialogService");
        this.a = giftDialogOperationDataStore;
        this.b = giftListShowDataStore;
        this.c = sendGiftService;
        this.d = coreRoomDataService;
        this.e = giftRechargeDataStore;
        this.f = routerService;
        this.g = toastService;
        this.h = openGiftDialogService;
        this.i = profitService;
        this.j = giftDetailRepository;
        this.k = extraDataStore;
        this.l = logService;
        this.f4449m = giftSendInterceptorService;
        this.n = bigGiftComboDialogService;
    }
}
