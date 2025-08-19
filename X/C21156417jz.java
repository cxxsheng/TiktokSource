package X;

import Y.AConsumerS119S0100000_32;
import Y.AObjectS1S0101100_32;
import android.os.SystemClock;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.model.diamond.IDiamondExtra;
import com.bytedance.android.live.recharge.panel.RechargeBizScene;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.live.recharge.platform.model.NoPasswordPayType;
import com.bytedance.android.livesdkapi.depend.model.IDiamondRenderDataInfo;
import com.bytedance.android.livesdkapi.depend.model.IOneKeyPay;
import com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo;
import com.bytedance.android.livesdkapi.depend.model.IQueryPrePayCashierData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.ReplaySubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21156417jz {
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final PropertyOwner<Long> LIZIZ;
    public final PropertyOwner LIZJ;
    public final PropertyOwner<Boolean> LIZLLL;
    public final PropertyOwner LJ;
    public final PropertyOwner<List<C21165317lQ>> LJFF;
    public final PropertyOwner LJI;
    public final PropertyOwner<List<Long>> LJII;
    public final PropertyOwner LJIIIIZZ;
    public final PropertyOwner<List<AbstractC21156117jw>> LJIIIZ;
    public final PropertyOwner LJIIJ;
    public final PropertyOwner<ExchangeInfo> LJIIJJI;
    public final PropertyOwner LJIIL;
    public final PropertyOwner<Long> LJIILIIL;
    public final PropertyOwner LJIILJJIL;
    public final PropertyOwner<Boolean> LJIILL;
    public final PropertyOwner LJIILLIIL;
    public final PropertyOwner<Map<Long, InterfaceC405430FoI>> LJIIZILJ;
    public final PropertyOwner LJIJ;
    public final PropertyOwner<Boolean> LJIJI;
    public final PropertyOwner LJIJJ;
    public final PropertyOwner<Boolean> LJIJJLI;
    public final PropertyOwner LJIL;
    public final PropertyOwner<Boolean> LJJ;
    public final PropertyOwner LJJI;
    public final PropertyOwner<Boolean> LJJIFFI;
    public final PropertyOwner LJJII;
    public final PropertyOwner<InterfaceC21156717k2> LJJIII;
    public final PropertyOwner LJJIIJ;
    public final ReplaySubject<Throwable> LJJIIJZLJL;
    public final ReplaySubject LJJIIZ;
    public final ReplaySubject LJJIIZI;
    public final ReplaySubject LJJIJ;
    public final ReplaySubject LJJIJIIJI;
    public final ReplaySubject LJJIJIIJIL;
    public final PropertyOwner<Boolean> LJJIJIL;
    public final PropertyOwner<Boolean> LJJIJL;
    public final PropertyOwner LJJIJLIJ;
    public final PropertyOwner<Map<Long, IDiamondExtra>> LJJIL;
    public final PropertyOwner<Map<Long, IPanelExtraInfo>> LJJIZ;
    public final PropertyOwner<Map<Long, String>> LJJJ;
    public final PropertyOwner<C21165117lO> LJJJI;
    public final PropertyOwner LJJJIL;
    public final ReplaySubject<Integer> LJJJJ;
    public boolean LJJJJI;
    public boolean LJJJJIZL;

    public final void LIZ() {
        this.LJJIJIL.LIZJ(Boolean.TRUE);
        PropertyOwner<Boolean> propertyOwner = this.LJIJI;
        Boolean bool = Boolean.FALSE;
        propertyOwner.LIZJ(bool);
        this.LJIJJLI.LIZJ(bool);
    }

    public final boolean LIZJ() {
        Iterator it = ((Iterable) this.LJIIJ.c).iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (((AbstractC21156117jw) it.next()).LJII() > 0) {
                    z = true;
                }
            }
            return z;
        }
    }

    public C21156417jz() {
        long j = 0L;
        PropertyOwner<Long> propertyOwner = new PropertyOwner<>(j);
        this.LIZIZ = propertyOwner;
        this.LIZJ = propertyOwner;
        Boolean bool = Boolean.FALSE;
        PropertyOwner<Boolean> propertyOwner2 = new PropertyOwner<>(bool);
        this.LIZLLL = propertyOwner2;
        this.LJ = propertyOwner2;
        PropertyOwner<List<C21165317lQ>> propertyOwner3 = new PropertyOwner<>(CollectionsKt__CollectionsKt.emptyList());
        this.LJFF = propertyOwner3;
        this.LJI = propertyOwner3;
        PropertyOwner<List<Long>> propertyOwner4 = new PropertyOwner<>(CollectionsKt__CollectionsKt.emptyList());
        this.LJII = propertyOwner4;
        this.LJIIIIZZ = propertyOwner4;
        PropertyOwner<List<AbstractC21156117jw>> propertyOwner5 = new PropertyOwner<>(CollectionsKt__CollectionsKt.emptyList());
        this.LJIIIZ = propertyOwner5;
        this.LJIIJ = propertyOwner5;
        PropertyOwner<ExchangeInfo> propertyOwner6 = new PropertyOwner<>(new ExchangeInfo(-1, -1, false, null, 0, 0, 0, 0, 0, 0, false, false, 0, false, -1L));
        this.LJIIJJI = propertyOwner6;
        this.LJIIL = propertyOwner6;
        PropertyOwner<Long> propertyOwner7 = new PropertyOwner<>(j);
        this.LJIILIIL = propertyOwner7;
        this.LJIILJJIL = propertyOwner7;
        PropertyOwner<Boolean> propertyOwner8 = new PropertyOwner<>(bool);
        this.LJIILL = propertyOwner8;
        this.LJIILLIIL = propertyOwner8;
        PropertyOwner<Map<Long, InterfaceC405430FoI>> propertyOwner9 = new PropertyOwner<>(new LinkedHashMap());
        this.LJIIZILJ = propertyOwner9;
        this.LJIJ = propertyOwner9;
        PropertyOwner<Boolean> propertyOwner10 = new PropertyOwner<>(bool);
        this.LJIJI = propertyOwner10;
        this.LJIJJ = propertyOwner10;
        PropertyOwner<Boolean> propertyOwner11 = new PropertyOwner<>(bool);
        this.LJIJJLI = propertyOwner11;
        this.LJIL = propertyOwner11;
        PropertyOwner<Boolean> propertyOwner12 = new PropertyOwner<>(bool);
        this.LJJ = propertyOwner12;
        this.LJJI = propertyOwner12;
        PropertyOwner<Boolean> propertyOwner13 = new PropertyOwner<>(bool);
        this.LJJIFFI = propertyOwner13;
        this.LJJII = propertyOwner13;
        PropertyOwner<InterfaceC21156717k2> propertyOwner14 = new PropertyOwner<>(C21165017lN.LIZIZ);
        this.LJJIII = propertyOwner14;
        this.LJJIIJ = propertyOwner14;
        ReplaySubject<Throwable> replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        this.LJJIIJZLJL = replaySubjectCreate;
        ReplaySubject replaySubjectCreate2 = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate2, "create(...)");
        this.LJJIIZ = replaySubjectCreate2;
        ReplaySubject replaySubjectCreate3 = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate3, "create(...)");
        this.LJJIIZI = replaySubjectCreate3;
        ReplaySubject replaySubjectCreate4 = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate4, "create(...)");
        this.LJJIJ = replaySubjectCreate4;
        ReplaySubject replaySubjectCreate5 = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate5, "create(...)");
        this.LJJIJIIJI = replaySubjectCreate5;
        ReplaySubject replaySubjectCreate6 = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate6, "create(...)");
        this.LJJIJIIJIL = replaySubjectCreate6;
        this.LJJIJIL = new PropertyOwner<>(bool);
        PropertyOwner<Boolean> propertyOwner15 = new PropertyOwner<>(bool);
        this.LJJIJL = propertyOwner15;
        this.LJJIJLIJ = propertyOwner15;
        this.LJJIL = new PropertyOwner<>(MapsKt__MapsKt.emptyMap());
        this.LJJIZ = new PropertyOwner<>(MapsKt__MapsKt.emptyMap());
        this.LJJJ = new PropertyOwner<>(new LinkedHashMap());
        PropertyOwner<C21165117lO> propertyOwner16 = new PropertyOwner<>(new C21165117lO(CollectionsKt__CollectionsKt.emptyList(), "", NoPasswordPayType.NOT_USE_NO_PASSWORD.getValue()));
        this.LJJJI = propertyOwner16;
        this.LJJJIL = propertyOwner16;
        ReplaySubject<Integer> replaySubjectCreate7 = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate7, "create(...)");
        this.LJJJJ = replaySubjectCreate7;
    }

    public final void LIZLLL(InterfaceC21156717k2 interfaceC21156717k2, boolean z) {
        boolean z2;
        boolean supportOneKeyPay;
        boolean z3;
        boolean z4;
        Map<Long, InterfaceC405430FoI> linkedHashMap;
        String str;
        Map<Long, IDiamondRenderDataInfo> renderDataMap;
        boolean z5;
        Object obj;
        String str2 = "0";
        boolean z6 = true;
        if (C21146617iP.LIZJ().enableCacheWithStrategy() && this.LJJJJI && !z && !this.LJJIII.c.LIZJ().isEmpty() && !interfaceC21156717k2.LIZJ().isEmpty()) {
            try {
                List<C21156817k3> listLIZJ = this.LJJIII.c.LIZJ();
                if (listLIZJ.size() == interfaceC21156717k2.LIZJ().size()) {
                    z5 = false;
                    int i = 0;
                    for (Object obj2 : listLIZJ) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (interfaceC21156717k2.LIZJ().get(i).LIZIZ != ((C21156817k3) obj2).LIZIZ) {
                            z5 = true;
                        }
                        i = i2;
                    }
                } else {
                    z5 = true;
                }
                HashMap map = new HashMap();
                if (z5) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("ui_change", obj);
                C1148780ftJ.LIZJ("livesdk_rd_recharge_ui_change", map);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rec5.rec79", "com13caandapid", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.LJFF.LIZJ(interfaceC21156717k2.LJIILIIL());
        this.LJII.LIZJ(interfaceC21156717k2.LIZ());
        this.LJIIIZ.LIZJ(interfaceC21156717k2.LIZJ());
        PropertyOwner<Boolean> propertyOwner = this.LIZLLL;
        if (interfaceC21156717k2.LIZIZ() && !C21146617iP.LIZIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        propertyOwner.LIZJ(Boolean.valueOf(z2));
        this.LIZIZ.LIZJ(Long.valueOf(interfaceC21156717k2.LJIIIIZZ()));
        this.LJJIII.LIZJ(interfaceC21156717k2);
        PropertyOwner<Boolean> propertyOwner2 = this.LJIILL;
        IOneKeyPay iOneKeyPayLJIIJ = interfaceC21156717k2.LJIIJ();
        if (iOneKeyPayLJIIJ != null) {
            supportOneKeyPay = iOneKeyPayLJIIJ.getSupportOneKeyPay();
        } else {
            supportOneKeyPay = false;
        }
        propertyOwner2.LIZJ(Boolean.valueOf(supportOneKeyPay));
        this.LJJ.LIZJ(Boolean.valueOf(interfaceC21156717k2.LJI()));
        PropertyOwner<Boolean> propertyOwner3 = this.LJIJI;
        IPrePayCashierInfo iPrePayCashierInfoLJII = interfaceC21156717k2.LJII();
        if (iPrePayCashierInfoLJII != null && iPrePayCashierInfoLJII.getOneStepPay() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        propertyOwner3.LIZJ(Boolean.valueOf(z3));
        PropertyOwner<Boolean> propertyOwner4 = this.LJIJJLI;
        IPrePayCashierInfo iPrePayCashierInfoLJII2 = interfaceC21156717k2.LJII();
        if (iPrePayCashierInfoLJII2 != null && iPrePayCashierInfoLJII2.getBatchQueryInfo() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        propertyOwner4.LIZJ(Boolean.valueOf(z4));
        PropertyOwner<Map<Long, InterfaceC405430FoI>> propertyOwner5 = this.LJIIZILJ;
        IPrePayCashierInfo iPrePayCashierInfoLJII3 = interfaceC21156717k2.LJII();
        if (iPrePayCashierInfoLJII3 == null || (renderDataMap = iPrePayCashierInfoLJII3.getRenderDataMap()) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(renderDataMap)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        propertyOwner5.LIZJ(linkedHashMap);
        this.LJJIFFI.LIZJ(Boolean.valueOf(z));
        PropertyOwner<Boolean> propertyOwner6 = this.LJJIJL;
        if (interfaceC21156717k2.LIZLLL() != 1) {
            z6 = false;
        }
        propertyOwner6.LIZJ(Boolean.valueOf(z6));
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC21155917ju interfaceC21155917ju = (InterfaceC21155917ju) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC21155917ju.class);
        if (interfaceC21155917ju != null) {
            final C21155817jt c21155817jt = new C21155817jt(interfaceC21156717k2);
            interfaceC21155917ju.wI(C21155817jt.class, new C17QH(c21155817jt) { // from class: X.17js
                public final C21155817jt LIZ;

                {
                    Intrinsics.checkNotNullParameter(c21155817jt, "packagesLog");
                    this.LIZ = c21155817jt;
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
                @Override // X.C17QH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(java.util.HashMap<java.lang.String, java.lang.String> r7, X.C21155217jn r8) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "extra"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        java.lang.String r0 = "entranceParams"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        X.17jt r0 = r6.LIZ
                        java.lang.String r1 = r0.LIZ
                        java.lang.String r0 = "charge_packages"
                        r7.put(r0, r1)
                        X.17jt r0 = r6.LIZ
                        long r1 = r0.LIZIZ
                        r4 = 0
                        int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                        if (r0 <= 0) goto L26
                        java.lang.String r1 = java.lang.String.valueOf(r1)
                        java.lang.String r0 = "recommend_package"
                        r7.put(r0, r1)
                    L26:
                        X.17jt r0 = r6.LIZ
                        int r0 = r0.LIZLLL
                        java.lang.String r1 = java.lang.String.valueOf(r0)
                        java.lang.String r0 = "discount_scores"
                        r7.put(r0, r1)
                        X.17jt r3 = r6.LIZ
                        long r1 = r3.LIZIZ
                        int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                        if (r0 <= 0) goto L61
                        boolean r0 = r8.LJ
                        if (r0 == 0) goto L47
                        java.lang.String r1 = "balance"
                    L41:
                        java.lang.String r0 = "recommend_package_source"
                        r7.put(r0, r1)
                        return
                    L47:
                        boolean r0 = r3.LIZJ
                        if (r0 == 0) goto L61
                        boolean r0 = X.C21152617jN.LIZ
                        X.17k3 r0 = r3.LJ
                        if (r0 == 0) goto L61
                        java.lang.String r1 = r0.LJFF
                        if (r1 == 0) goto L61
                        java.lang.String r0 = "上次使用"
                        boolean r1 = r1.equals(r0)
                        r0 = 1
                        if (r1 != r0) goto L61
                        java.lang.String r1 = "last_recharge"
                        goto L41
                    L61:
                        java.lang.String r1 = "default"
                        goto L41
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C21155717js.LIZ(java.util.HashMap, X.17jn):void");
                }
            });
            if (!this.LJIILL.c.booleanValue()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            if (this.LJIILL.c.booleanValue() && C21105217bj.LIZ().LIZ()) {
                str2 = ProfileManager.VERSION;
            }
            final C1758290vkO c1758290vkO = new C1758290vkO(str, str2);
            interfaceC21155917ju.wI(C1758290vkO.class, new C17QH(c1758290vkO) { // from class: X.17jy
                public final C1758290vkO LIZ;

                {
                    Intrinsics.checkNotNullParameter(c1758290vkO, "fastPayLog");
                    this.LIZ = c1758290vkO;
                }

                @Override // X.C17QH
                public final void LIZ(HashMap<String, String> extra, C21155217jn entranceParams) {
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                    C1758290vkO c1758290vkO2 = this.LIZ;
                    extra.put("is_fast_pay", c1758290vkO2.LIZ);
                    extra.put("open_fast_pay_opt", c1758290vkO2.LIZIZ);
                }
            });
        }
    }

    public final Single<IQueryPrePayCashierData> LIZIZ(long j, final List<Long> priceList, C21155217jn entranceParams, final int i) {
        String couponInfo;
        Intrinsics.checkNotNullParameter(priceList, "priceList");
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        IDiamondExtra iDiamondExtra = this.LJJIL.c.get(Long.valueOf(j));
        if (iDiamondExtra == null || (couponInfo = iDiamondExtra.getCouponInfo()) == null) {
            couponInfo = "";
        }
        Map<Long, String> map = this.LJJJ.c;
        Map<Long, IPanelExtraInfo> map2 = this.LJJIZ.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
        Iterator<T> it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String preCalcInfo = ((IPanelExtraInfo) entry.getValue()).getPreCalcInfo();
            if (preCalcInfo == null) {
                preCalcInfo = "";
            }
            linkedHashMap.put(key, preCalcInfo);
        }
        RechargeBizScene rechargeBizSceneLIZ = C21149717iu.LIZ(entranceParams);
        C21145917iI c21145917iILIZLLL = C21160317kc.LIZLLL(C21163017l3.LIZIZ());
        String str = entranceParams.LJII;
        c21145917iILIZLLL.getClass();
        Single<IQueryPrePayCashierData> singleCompose = C21145917iI.LJJLIIJ(rechargeBizSceneLIZ, str, couponInfo, priceList, map, linkedHashMap).compose(new SingleTransformer() { // from class: X.0sae
            @Override // io.reactivex.SingleTransformer
            public final SingleSource apply(final Single upstream) {
                final List list = priceList;
                final int i2 = i;
                Intrinsics.checkNotNullParameter(upstream, "upstream");
                return Single.defer(new Callable() { // from class: X.0sad
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Single single = upstream;
                        List list2 = list;
                        int i3 = i2;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        return single.doOnSuccess(new AConsumerS119S0100000_32((Object) new AObjectS1S0101100_32(i3, jUptimeMillis, list2, 0), 0)).doOnError(new AConsumerS119S0100000_32((Object) new AObjectS1S0101100_32(i3, jUptimeMillis, list2, 1), 1));
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCompose, "compose(...)");
        return singleCompose;
    }
}
