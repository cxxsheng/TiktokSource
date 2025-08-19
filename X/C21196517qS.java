package X;

import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17qS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21196517qS implements C07VH {
    public final GiftScope a;
    public final C1642720sjz b;
    public final CompositeDisposable c;
    public final BehaviorSubject<C21196817qV> d;

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        CompositeDisposable compositeDisposable = this.c;
        Observable<Long> observableObserveWallet = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().observeWallet();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableObserveWallet.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 332), 173), new AConsumerS130S0100000_43((Function1) AFLambdaS358S0000000_6.get$arr$(223), 173));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
        if (!GiftUtilsKt.LJIILJJIL()) {
            CompositeDisposable compositeDisposable2 = this.c;
            Observable<C1640920sh5> observableCb1 = ((C17PT) C658270Pl8.LIZ(C17PT.class)).cb1();
            final AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(111);
            Disposable disposableSubscribe2 = observableCb1.filter(new Predicate(aFLambdaS402S0000000_43) { // from class: X.17qU
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS402S0000000_43, "function");
                    this.a = aFLambdaS402S0000000_43;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 331), 173));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            compositeDisposable2.add(disposableSubscribe2);
        }
    }

    public C21196517qS(DataCenter dataCenter, GiftScope scope, C1642720sjz giftMVIFacade) {
        long availableDiamonds;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(giftMVIFacade, "giftMVIFacade");
        this.a = scope;
        this.b = giftMVIFacade;
        this.c = new CompositeDisposable();
        C21196817qV c21196817qV = new C21196817qV();
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
            availableDiamonds = interfaceC21148917imRechargeCenter.getAvailableDiamonds();
        } else {
            availableDiamonds = 0;
        }
        c21196817qV.LIZIZ(availableDiamonds);
        BehaviorSubject<C21196817qV> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(c21196817qV);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.d = behaviorSubjectCreateDefault;
    }
}
