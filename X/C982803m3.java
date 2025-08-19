package X;

import Y.AObjectS152S0100000_14;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03m3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C982803m3<T> implements InterfaceC612660Ntl<T> {
    public final QLiveData<T> LIZ = new QLiveData<>();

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
        this.LIZ.observe(owner, observer);
    }

    @Override // X.InterfaceC612660Ntl
    public final void LIZIZ(LifecycleOwner owner, Observer<T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.observe(owner, observer, z);
    }
}
