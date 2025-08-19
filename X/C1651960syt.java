package X;

import Y.AConsumerS120S0100000_33;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0syt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651960syt extends BaseMVIDataStore<C1651960syt> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ReadOnlyProperty e;
    public final InterfaceC21118217dp f;
    public final CompositeDisposable g;

    @Override // X.C07VH
    public final void onStop() {
        this.g.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1651960syt.class, "currentPayGrade", "getCurrentPayGrade()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1651960syt.class, "_currentPayGrade", "get_currentPayGrade()Lcom/bytedance/android/live/profit/privilege/model/paygrade/PayGrade;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ != null) {
            Observable<? extends PayGrade> observableSubscribeOn = interfaceC1635730sYiLJIIIIZZ.x10().onValueChanged().subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS927S0100000_43(this, 315), 7)), this.g);
        }
    }

    public C1651960syt() {
        InterfaceC1162204Zt<? extends PayGrade> interfaceC1162204ZtX10;
        PayGrade value;
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        C21117317dg c21117317dgLIZ = LJFF((interfaceC1635730sYiLJIIIIZZ == null || (interfaceC1162204ZtX10 = interfaceC1635730sYiLJIIIIZZ.x10()) == null || (value = interfaceC1162204ZtX10.getValue()) == null) ? new PayGrade(0L, 0L, 0L, 0L, null, null, null, null, false, 0, null) : value).LIZ();
        KProperty<Object>[] kPropertyArr = h;
        C21116817db c21116817dbLIZ = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.e = c21116817dbLIZ;
        this.f = (InterfaceC21118217dp) c21116817dbLIZ.getValue(this, kPropertyArr[0]);
        this.g = new CompositeDisposable();
    }
}
