package X;

import Y.AConsumerS130S0100000_43;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionData;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17r4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21200317r4 extends BaseMVIDataStore<C21200317r4> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final InterfaceC21118217dp h;
    public final InterfaceC21118217dp i;
    public final InterfaceC21118217dp j;
    public final BehaviorSubject<String> k;
    public final BehaviorSubject<PayGrade> l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f4447m;

    @Override // X.C07VH
    public final void onStop() {
        this.f4447m.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C21200317r4.class, "currentPayGrade", "getCurrentPayGrade()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C21200317r4.class, "touchPositionsStr", "getTouchPositionsStr()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C21200317r4.class, "needShowDetail", "getNeedShowDetail()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C21200317r4.class, "_touchPositionsStr", "get_touchPositionsStr()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C21200317r4.class, "_currentPayGarde", "get_currentPayGarde()Lcom/bytedance/android/live/profit/privilege/model/paygrade/PayGrade;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C21200317r4.class, "_needShowDetail", "get_needShowDetail()Z", 0);
        Reflection.property1(propertyReference1Impl6);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void LJIIIIZZ() {
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ != null) {
            interfaceC1635730sYiLJIIIIZZ.lU();
        }
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ2 = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ2 != null) {
            RxUtilKt.LIZIZ(interfaceC1635730sYiLJIIIIZZ2.GO0().onValueChanged().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 305), 166)), this.f4447m);
        }
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ3 = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ3 != null) {
            Observable<? extends PayGrade> observableSubscribeOn = interfaceC1635730sYiLJIIIIZZ3.x10().onValueChanged().subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 304), 166)), this.f4447m);
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        if (GiftUtilsKt.LJIILJJIL()) {
            LJIIIIZZ();
            return;
        }
        CompositeDisposable compositeDisposable = this.f4447m;
        Observable<C1640920sh5> observableCb1 = ((C17PT) C658270Pl8.LIZ(C17PT.class)).cb1();
        final AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(96);
        Disposable disposableSubscribe = observableCb1.filter(new Predicate(aFLambdaS402S0000000_43) { // from class: X.17r5
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS402S0000000_43, "function");
                this.a = aFLambdaS402S0000000_43;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 306), 166));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
    }

    public C21200317r4() {
        String touchPositionsStr;
        boolean needShowTopDetail;
        InterfaceC1162204Zt<? extends TouchPositionData> interfaceC1162204ZtGO0;
        TouchPositionData value;
        InterfaceC1162204Zt<? extends TouchPositionData> interfaceC1162204ZtGO02;
        TouchPositionData value2;
        InterfaceC1162204Zt<? extends PayGrade> interfaceC1162204ZtX10;
        PayGrade value3;
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        C21117317dg c21117317dgLIZ = LJFF((interfaceC1635730sYiLJIIIIZZ == null || (interfaceC1162204ZtX10 = interfaceC1635730sYiLJIIIIZZ.x10()) == null || (value3 = interfaceC1162204ZtX10.getValue()) == null) ? new PayGrade(0L, 0L, 0L, 0L, null, null, null, null, false, 0, null) : value3).LIZ();
        KProperty<Object>[] kPropertyArr = n;
        C21116817db c21116817dbLIZ = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.e = c21116817dbLIZ;
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ2 = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ2 != null && (interfaceC1162204ZtGO02 = interfaceC1635730sYiLJIIIIZZ2.GO0()) != null && (value2 = interfaceC1162204ZtGO02.getValue()) != null) {
            touchPositionsStr = value2.getTouchPositionsStr();
        } else {
            touchPositionsStr = null;
        }
        C21116817db c21116817dbLIZ2 = LJII(touchPositionsStr).LIZ().LIZ(kPropertyArr[1]);
        this.f = c21116817dbLIZ2;
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ3 = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ3 != null && (interfaceC1162204ZtGO0 = interfaceC1635730sYiLJIIIIZZ3.GO0()) != null && (value = interfaceC1162204ZtGO0.getValue()) != null) {
            needShowTopDetail = value.getNeedShowTopDetail();
        } else {
            needShowTopDetail = true;
        }
        C21116817db c21116817dbLIZ3 = LJFF(Boolean.valueOf(needShowTopDetail)).LIZ().LIZ(kPropertyArr[2]);
        this.g = c21116817dbLIZ3;
        this.h = (InterfaceC21118217dp) c21116817dbLIZ2.getValue(this, kPropertyArr[1]);
        this.i = (InterfaceC21118217dp) c21116817dbLIZ.getValue(this, kPropertyArr[0]);
        this.j = (InterfaceC21118217dp) c21116817dbLIZ3.getValue(this, kPropertyArr[2]);
        BehaviorSubject<String> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.k = behaviorSubjectCreate;
        BehaviorSubject<PayGrade> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.l = behaviorSubjectCreate2;
        this.f4447m = new CompositeDisposable();
    }
}
