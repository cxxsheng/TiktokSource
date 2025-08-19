package X;

import Y.AObjectS141S0100000_1;
import Y.AObjectS152S0100000_14;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03m2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C982703m2<T> implements InterfaceC612660Ntl<T> {
    public final MutableLiveData<T> LIZ = new MutableLiveData<>();

    @Override // X.InterfaceC612660Ntl
    public final T getValue() {
        return this.LIZ.getValue();
    }

    @Override // X.InterfaceC612660Ntl
    public final void LIZ(T t2) {
        this.LIZ.postValue(t2);
    }

    @Override // X.InterfaceC612660Ntl
    public final void setValue(T t2) {
        this.LIZ.setValue(t2);
    }

    @Override // X.InterfaceC612660Ntl
    public final void LIZJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ.removeObservers(owner);
    }

    @Override // X.InterfaceC612660Ntl
    public final void LIZLLL(Observer<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.removeObserver(observer);
    }

    @Override // X.InterfaceC612660Ntl
    public final void LJ(LifecycleOwner owner, AObjectS152S0100000_14 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.observe(owner, new AObjectS141S0100000_1(observer, 81));
    }

    @Override // X.InterfaceC612660Ntl
    public final void LIZIZ(LifecycleOwner owner, Observer<T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.observe(owner, observer);
    }
}
