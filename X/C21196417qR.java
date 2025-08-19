package X;

import Y.AConsumerS130S0100000_43;
import android.content.Context;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17qR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21196417qR extends BaseMVIDataStore<C21196417qR> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final InterfaceC21151417jB e;
    public final CompositeDisposable f;
    public final int g;
    public final BehaviorSubject<C21196817qV> h;
    public final BehaviorSubject<C21196817qV> i;
    public final ReadOnlyProperty j;
    public final BehaviorSubject<C21178717na> k;
    public final BehaviorSubject<C21178717na> l;

    /* renamed from: m, reason: collision with root package name */
    public final ReadOnlyProperty f4446m;

    public final long LJIIIIZZ() {
        InterfaceC21148917im interfaceC21148917imRechargeCenter = this.e.rechargeCenter();
        if (interfaceC21148917imRechargeCenter != null) {
            return interfaceC21148917imRechargeCenter.getAvailableDiamonds();
        }
        return 0L;
    }

    @Override // X.C07VH
    public final void onStop() {
        C17R5 c17r5LIZLLL;
        this.f.clear();
        if (C1646440spz.LJIIJ().LJ() && (c17r5LIZLLL = C1635900sYz.LIZLLL()) != null) {
            c17r5LIZLLL.ge0(true);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C21196417qR.class, "availableDiamond", "getAvailableDiamond()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C21196417qR.class, "exchangeInfo", "getExchangeInfo()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C07VH
    public final void onStart() {
        C17R5 c17r5LIZLLL;
        this.e.rechargeCenter().sync("gift_panel");
        Observable<ExchangeInfo> observableObserveExchangeInfo = this.e.rechargeCenter().observeExchangeInfo();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableObserveExchangeInfo.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 308), 167), new AConsumerS130S0100000_43((Function1) AFLambdaS358S0000000_6.get$arr$(221), 167)), this.f);
        RxUtilKt.LIZIZ(this.e.rechargeCenter().observeWallet().compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 312), 167), new AConsumerS130S0100000_43((Function1) AFLambdaS358S0000000_6.get$arr$(222), 167)), this.f);
        if (GiftUtilsKt.LJIILJJIL()) {
            InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
            if (interfaceC1635730sYiLJIIIIZZ != null) {
                interfaceC1635730sYiLJIIIIZZ.nx();
            }
        } else {
            Observable<C1640920sh5> observableCb1 = ((C17PT) C658270Pl8.LIZ(C17PT.class)).cb1();
            final AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(97);
            RxUtilKt.LIZIZ(observableCb1.filter(new Predicate(aFLambdaS402S0000000_43) { // from class: X.17qT
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS402S0000000_43, "function");
                    this.a = aFLambdaS402S0000000_43;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 310), 167)), this.f);
        }
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        observableCompat.getClass();
        RxUtilKt.LIZIZ(ObservableCompat.LIZJ(1L, timeUnit).take(1L).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 307), 167)), this.f);
        if (C1646440spz.LJIIJ().LJ()) {
            Context contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
            if (C17Q7.LIZIZ(contextLJI) && (c17r5LIZLLL = C1635900sYz.LIZLLL()) != null) {
                c17r5LIZLLL.ge0(false);
            }
        }
    }

    public C21196417qR(InterfaceC21151417jB rechargeService) {
        long jLIZ;
        C21178717na c21178717na;
        ExchangeInfo exchangeInfo;
        Intrinsics.checkNotNullParameter(rechargeService, "rechargeService");
        this.e = rechargeService;
        this.f = new CompositeDisposable();
        this.g = 2;
        C21196817qV c21196817qV = new C21196817qV();
        c21196817qV.LIZIZ(LJIIIIZZ());
        BehaviorSubject<C21196817qV> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(c21196817qV);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.h = behaviorSubjectCreateDefault;
        this.i = behaviorSubjectCreateDefault;
        C21196817qV value = behaviorSubjectCreateDefault.getValue();
        if (value != null) {
            jLIZ = value.LIZ();
        } else {
            jLIZ = 0;
        }
        C21117317dg c21117317dgLIZ = LJFF(Long.valueOf(jLIZ)).LIZ();
        KProperty<Object>[] kPropertyArr = n;
        this.j = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        InterfaceC21148917im interfaceC21148917imRechargeCenter = rechargeService.rechargeCenter();
        if (interfaceC21148917imRechargeCenter != null && (exchangeInfo = interfaceC21148917imRechargeCenter.getExchangeInfo()) != null) {
            c21178717na = C21178817nb.LIZ(exchangeInfo);
        } else {
            c21178717na = new C21178717na();
        }
        BehaviorSubject<C21178717na> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(c21178717na);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.k = behaviorSubjectCreateDefault2;
        this.l = behaviorSubjectCreateDefault2;
        this.f4446m = LJII(behaviorSubjectCreateDefault2.getValue()).LIZ().LIZ(kPropertyArr[1]);
    }
}
