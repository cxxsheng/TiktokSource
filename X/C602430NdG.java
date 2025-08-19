package X;

import Y.AObjectS141S0100000_1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602430NdG<T> implements InterfaceC602440NdH<T> {
    public final Function1<T, Unit> LIZ;
    public T LIZIZ;
    public final InterfaceC602440NdH<T> LIZJ;

    @Override // X.InterfaceC602440NdH
    public final T getValue() {
        return this.LIZJ.getValue();
    }

    @Override // X.InterfaceC602440NdH
    public final void LIZ(T t2) {
        this.LIZIZ = t2;
        Function1<T, Unit> function1 = this.LIZ;
        if (function1 != null) {
            function1.invoke(t2);
        }
        this.LIZJ.LIZ(t2);
    }

    @Override // X.InterfaceC602440NdH
    public final void setValue(T t2) {
        this.LIZIZ = t2;
        Function1<T, Unit> function1 = this.LIZ;
        if (function1 != null) {
            function1.invoke(t2);
        }
        this.LIZJ.setValue(t2);
    }

    @Override // X.InterfaceC602440NdH
    public final void LIZJ(LifecycleOwner owner, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZJ.LIZJ(owner, observer);
    }

    public C602430NdG(int i, boolean z) {
        InterfaceC602440NdH<T> interfaceC602440NdH;
        z = (i & 1) != 0 ? false : z;
        this.LIZ = null;
        if (!z) {
            interfaceC602440NdH = new InterfaceC602440NdH<T>() { // from class: X.03lV
                public final MutableLiveData<T> LIZ = new MutableLiveData<>();

                @Override // X.InterfaceC602440NdH
                public final T getValue() {
                    return this.LIZ.getValue();
                }

                @Override // X.InterfaceC602440NdH
                public final void LIZ(T t2) {
                    this.LIZ.postValue(t2);
                }

                @Override // X.InterfaceC602440NdH
                public final void setValue(T t2) {
                    this.LIZ.setValue(t2);
                }

                @Override // X.InterfaceC602440NdH
                public final void LIZJ(LifecycleOwner owner, Observer<T> observer) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    this.LIZ.observe(owner, new AObjectS141S0100000_1(observer, 77));
                }

                @Override // X.InterfaceC602440NdH
                public final void LIZIZ(LifecycleOwner owner, Observer<T> observer, boolean z2) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    this.LIZ.observe(owner, observer);
                }
            };
        } else {
            interfaceC602440NdH = new InterfaceC602440NdH<T>() { // from class: X.03lU
                public final QLiveData<T> LIZ = new QLiveData<>();

                @Override // X.InterfaceC602440NdH
                public final T getValue() {
                    return this.LIZ.getValue();
                }

                @Override // X.InterfaceC602440NdH
                public final void LIZ(T t2) {
                    this.LIZ.postValue(t2);
                }

                @Override // X.InterfaceC602440NdH
                public final void setValue(T t2) {
                    this.LIZ.setValue(t2);
                }

                @Override // X.InterfaceC602440NdH
                public final void LIZJ(LifecycleOwner owner, Observer<T> observer) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    this.LIZ.observe(owner, observer);
                }

                @Override // X.InterfaceC602440NdH
                public final void LIZIZ(LifecycleOwner owner, Observer<T> observer, boolean z2) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    this.LIZ.observe(owner, observer, z2);
                }
            };
        }
        this.LIZJ = interfaceC602440NdH;
    }

    @Override // X.InterfaceC602440NdH
    public final void LIZIZ(LifecycleOwner owner, Observer<T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZJ.LIZIZ(owner, observer, z);
    }
}
