package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import com.android.ttcjpaysdk.base.service.PayMsg;
import com.bytedance.android.live.base.utils.StringUtils;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.nopassword.NoPasswordScene;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.live.recharge.platform.business.model.diamond.MetricsTags;
import com.bytedance.android.live.recharge.platform.core.scope.RechargePanelScope;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.live.datacontext.ConstantKt;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.17k7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21157217k7 extends C1627510sLS {
    public static final C21155117jm K;
    public static final /* synthetic */ KProperty<Object>[] L;
    public final PropertyOwner<Boolean> A;
    public final PublishSubject<Boolean> B;
    public int C;
    public String D;
    public final PropertyOwner<Long> E;
    public final C21157417k9 F;
    public final C21158517kK G;
    public final C951570alE H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public WeakReference<Context> f4437J;
    public final CompositeDisposable b;
    public boolean c;
    public final PropertyOwner<Boolean> d;
    public boolean e;
    public final C21156417jz f;
    public final PublishSubject<Boolean> g;
    public final PublishSubject<Unit> h;
    public final PublishSubject<Unit> i;
    public final PublishSubject<Unit> j;
    public final PublishSubject<Unit> k;
    public final PublishSubject<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC21156117jw f4438m;
    public C21155217jn n;
    public int o;
    public final C951570alE p;
    public final PropertyOwner<Map<PayMsg, String>> q;
    public boolean r;
    public final PropertyOwner<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final PublishSubject<Unit> f4439t;
    public final C951570alE u;
    public boolean v;
    public boolean w;
    public NoPasswordScene x;
    public final PublishSubject<Unit> y;
    public long z;

    public final InterfaceC1162704Zy<Order> cl1() {
        return (InterfaceC1162704Zy) this.p.LIZ(this, L[0]);
    }

    public final InterfaceC1162704Zy<RechargePanelScope> el1() {
        return (InterfaceC1162704Zy) this.u.LIZ(this, L[1]);
    }

    public final InterfaceC1702406ep<C21143417ht> gl1() {
        return (InterfaceC1702406ep) this.H.LIZ(this, L[2]);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.17jm] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C21157217k7.class, "order", "getOrder()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C21157217k7.class, "rechargePanelScope", "getRechargePanelScope()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C21157217k7.class, "session", "getSession()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        L = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        K = new Object() { // from class: X.17jm
        };
    }

    public final void Zk1() {
        C21156417jz c21156417jz = this.f;
        CompositeDisposable compositeDisposable = c21156417jz.LIZ;
        Observable<Long> observableObserveWallet = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().observeWallet();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableObserveWallet.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c21156417jz, 382), 708), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(178), 698)));
        ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().sync("recharge_panel");
    }

    public final void bl1() {
        C21156417jz c21156417jz = this.f;
        CompositeDisposable compositeDisposable = c21156417jz.LIZ;
        Observable<ExchangeInfo> observableObserveExchangeInfo = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().observeExchangeInfo();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableObserveExchangeInfo.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c21156417jz, 384), 702), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(179), 701)));
        ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().syncExchangeInfo();
    }

    public C21157217k7() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        this.c = true;
        Boolean bool = Boolean.FALSE;
        this.d = new PropertyOwner<>(bool);
        C21156417jz c21156417jz = new C21156417jz();
        this.f = c21156417jz;
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.g = publishSubjectCreate;
        PublishSubject<Unit> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.h = publishSubjectCreate2;
        PublishSubject<Unit> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.i = publishSubjectCreate3;
        PublishSubject<Unit> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.j = publishSubjectCreate4;
        PublishSubject<Unit> publishSubjectCreate5 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate5, "create(...)");
        this.k = publishSubjectCreate5;
        PublishSubject<Unit> publishSubjectCreate6 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate6, "create(...)");
        this.l = publishSubjectCreate6;
        this.n = C21155217jn.LJIILL;
        this.p = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.q = new PropertyOwner<>(MapsKt__MapsKt.emptyMap());
        this.s = new PropertyOwner<>(bool);
        PublishSubject<Unit> publishSubjectCreate7 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate7, "create(...)");
        this.f4439t = publishSubjectCreate7;
        this.u = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.v = true;
        this.x = NoPasswordScene.SCENE_UNKNOWN;
        PublishSubject<Unit> publishSubjectCreate8 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate8, "create(...)");
        this.y = publishSubjectCreate8;
        this.z = Long.MAX_VALUE;
        this.A = new PropertyOwner<>(bool);
        PublishSubject<Boolean> publishSubjectCreate9 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate9, "create(...)");
        this.B = publishSubjectCreate9;
        this.E = new PropertyOwner<>(0L, new Function2() { // from class: X.0UcY
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                long jLongValue = ((Long) obj).longValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (jLongValue == jLongValue2) {
                    return null;
                }
                return Long.valueOf(jLongValue2);
            }
        });
        this.F = new C21157417k9(this);
        this.G = new C21158517kK(this);
        this.H = ConstantKt.LIZIZ(this, new AObjectS134S0000000_43(180));
        this.I = "";
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C0B9R.class).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 388), 710)), compositeDisposable);
        compositeDisposable.add(c21156417jz.LIZ);
    }

    public final String al1(AbstractC21156117jw deal) {
        String diamondDesc;
        Intrinsics.checkNotNullParameter(deal, "deal");
        IPanelExtraInfo iPanelExtraInfo = this.f.LJJIZ.c.get(Long.valueOf(deal.LJI()));
        if (iPanelExtraInfo == null || (diamondDesc = iPanelExtraInfo.getDiamondDesc()) == null) {
            diamondDesc = "";
        }
        String strLIZLLL = deal.LIZLLL();
        if (StringUtils.isEmpty(diamondDesc)) {
            return strLIZLLL;
        }
        return diamondDesc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, String> fl1(String event) {
        Object next;
        MetricsTags metricsTags;
        Map<String, String> metrics;
        Map<String, String> mutableMap;
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC21156117jw abstractC21156117jw = this.f4438m;
        Long lValueOf = null;
        if (abstractC21156117jw != null) {
            lValueOf = Long.valueOf(abstractC21156117jw.LJI());
        } else {
            Iterator it = ((Iterable) this.f.LJIIJ.c).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AbstractC21156117jw) next).LIZIZ() == ((Number) this.f.LIZJ.c).longValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbstractC21156117jw abstractC21156117jw2 = (AbstractC21156117jw) next;
            if (abstractC21156117jw2 != null) {
                lValueOf = Long.valueOf(abstractC21156117jw2.LJI());
            }
        }
        IPanelExtraInfo iPanelExtraInfo = this.f.LJJIZ.c.get(lValueOf);
        if (iPanelExtraInfo != null && (metricsTags = iPanelExtraInfo.getEventMap().get(event)) != null && (metrics = metricsTags.getMetrics()) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(metrics)) != null) {
            String preCalcInfo = iPanelExtraInfo.getPreCalcInfo();
            if (preCalcInfo == null) {
                preCalcInfo = "";
            }
            mutableMap.put("recharge_json", preCalcInfo);
            return mutableMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final Single dl1(int i, List priceList) {
        long jLJI;
        Intrinsics.checkNotNullParameter(priceList, "priceList");
        C21156417jz c21156417jz = this.f;
        AbstractC21156117jw abstractC21156117jw = this.f4438m;
        if (abstractC21156117jw != null) {
            jLJI = abstractC21156117jw.LJI();
        } else {
            jLJI = 0;
        }
        return c21156417jz.LIZIZ(jLJI, priceList, this.n, i);
    }
}
