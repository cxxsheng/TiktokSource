package X;

import Y.AObjectS141S0100000_1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03lW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C979503lW<T> implements InterfaceC602440NdH<T> {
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
        this.LIZ.observe(owner, new AObjectS141S0100000_1(observer, 76));
    }

    @Override // X.InterfaceC602440NdH
    public final void LIZIZ(LifecycleOwner owner, Observer<T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.observe(owner, observer);
    }
}
