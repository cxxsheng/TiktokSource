package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.17k9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21157417k9 implements InterfaceC21157517kA {
    public static final /* synthetic */ KProperty<Object>[] LJFF;
    public final C21157217k7 LIZ;
    public final C21158417kJ LIZIZ;
    public final C21158117kG LIZJ;
    public final C21158117kG LIZLLL;
    public final C21157817kD LJ;

    @Override // X.InterfaceC21157517kA
    public final C21158117kG LJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21157517kA
    public final C21155217jn LIZ() {
        return this.LIZ.n;
    }

    @Override // X.InterfaceC21157517kA
    public final PublishSubject<Unit> LIZIZ() {
        return this.LIZ.f4439t;
    }

    @Override // X.InterfaceC21157517kA
    public final String LIZJ() {
        return this.LIZ.D;
    }

    @Override // X.InterfaceC21157517kA
    public final C21158717kM LIZLLL() {
        return this.LIZ.G;
    }

    @Override // X.InterfaceC21157517kA
    public final void LJII() {
        this.LIZ.D = null;
    }

    @Override // X.InterfaceC21157517kA
    public final CompositeDisposable Tg() {
        return this.LIZ.b;
    }

    @Override // X.InterfaceC21157517kA
    public final InterfaceC21159217kR<Order> LJFF() {
        C21157817kD c21157817kD = this.LJ;
        KProperty<Object> property = LJFF[1];
        c21157817kD.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return c21157817kD;
    }

    @Override // X.InterfaceC21157517kA
    public final Context LLLLIIL() {
        WeakReference<Context> weakReference = this.LIZ.f4437J;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.InterfaceC21157517kA
    public final C21143417ht getSession() {
        C21143417ht value = this.LIZ.gl1().getValue();
        Intrinsics.checkNotNull(value);
        return value;
    }

    @Override // X.InterfaceC21157517kA
    public final InterfaceC21157917kE<InterfaceC21156717k2> LJI() {
        C21158417kJ c21158417kJ = this.LIZIZ;
        KProperty<Object> property = LJFF[0];
        Intrinsics.checkNotNullParameter(c21158417kJ, "<this>");
        Intrinsics.checkNotNullParameter(property, "property");
        return c21158417kJ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C21157417k9.class, "dealSet", "getDealSet()Lcom/bytedance/android/live/revenue/common/reactive/Property;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C21157417k9.class, "currentOrder", "getCurrentOrder()Lcom/bytedance/android/live/revenue/common/reactive/MutableProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.17kJ] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.17kD] */
    public C21157417k9(C21157217k7 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        final PropertyOwner propertyOwner = context.f.LJJIIJ;
        KProperty<Object>[] kPropertyArr = LJFF;
        KProperty<Object> property = kPropertyArr[0];
        Intrinsics.checkNotNullParameter(propertyOwner, "<this>");
        Intrinsics.checkNotNullParameter(property, "property");
        this.LIZIZ = new InterfaceC21157917kE<T>(propertyOwner) { // from class: X.17kJ
            public final Property<T> LIZ;

            @Override // X.InterfaceC21157917kE
            public final T getValue() {
                return this.LIZ.getValue();
            }

            {
                Intrinsics.checkNotNullParameter(propertyOwner, "original");
                this.LIZ = propertyOwner;
            }

            @Override // X.InterfaceC21157917kE
            public final Disposable LIZ(InterfaceC21158017kF<T> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Disposable disposableSubscribe = this.LIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(listener, 157), 344));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                return disposableSubscribe;
            }
        };
        C21158117kG c21158117kG = new C21158117kG(null);
        this.LIZJ = c21158117kG;
        this.LIZLLL = c21158117kG;
        final InterfaceC1162704Zy<Order> interfaceC1162704ZyCl1 = context.cl1();
        KProperty<Object> property2 = kPropertyArr[1];
        Intrinsics.checkNotNullParameter(interfaceC1162704ZyCl1, "<this>");
        Intrinsics.checkNotNullParameter(property2, "property");
        this.LJ = new InterfaceC21159217kR<T>(interfaceC1162704ZyCl1) { // from class: X.17kD
            public final InterfaceC1162704Zy<T> LIZ;

            @Override // X.InterfaceC21159217kR, X.InterfaceC21157917kE
            public final T getValue() {
                return this.LIZ.getValue();
            }

            @Override // X.InterfaceC21159217kR
            public final void setValue(T t2) {
                this.LIZ.setValue(t2);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1162704ZyCl1, "target");
                this.LIZ = interfaceC1162704ZyCl1;
            }

            @Override // X.InterfaceC21157917kE
            public final Disposable LIZ(InterfaceC21158017kF<T> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Disposable disposableSubscribe = this.LIZ.onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(listener, 204), 426));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                return disposableSubscribe;
            }
        };
        DisposableKt.bind(context.i.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 205), 427)), context.b);
    }
}
