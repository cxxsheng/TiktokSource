package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1103300ehx<V> implements InterfaceC1103330ei0<V>, InterfaceC1103320ehz<V> {
    public final MutableLiveData<V> a = new MutableLiveData<>();
    public final C1101930efk<V> b = new C1101930efk<>(0);

    @Override // X.InterfaceC1106010emK
    public void LJIIIZ() {
    }

    @Override // X.InterfaceC1103330ei0
    public final V getValue() {
        return this.a.getValue();
    }

    @Override // X.InterfaceC1103330ei0
    public final void LIZ(V v) {
        C1101930efk<V> c1101930efk;
        this.a.postValue(v);
        if (v != null && (c1101930efk = this.b) != null) {
            c1101930efk.LIZIZ(v);
        }
    }

    @Override // X.InterfaceC1103320ehz
    public final void LIZJ(InterfaceC1101920efj<V> observerLocal) {
        Intrinsics.checkNotNullParameter(observerLocal, "observerLocal");
        C1101930efk<V> c1101930efk = this.b;
        if (c1101930efk != null) {
            c1101930efk.LIZ(observerLocal);
        }
    }

    @Override // X.InterfaceC1103330ei0
    public final void LIZLLL(Observer<V> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.removeObserver(observer);
    }

    @Override // X.InterfaceC1103320ehz
    public final void LJFF(C1107360eoV observerLocal) {
        Intrinsics.checkNotNullParameter(observerLocal, "observerLocal");
        C1101930efk<V> c1101930efk = this.b;
        if (c1101930efk != null) {
            c1101930efk.LIZJ(observerLocal);
        }
    }

    @Override // X.InterfaceC1103330ei0
    public void setValue(V v) {
        C1101930efk<V> c1101930efk;
        this.a.setValue(v);
        if (v != null && (c1101930efk = this.b) != null) {
            c1101930efk.LIZIZ(v);
        }
    }

    @Override // X.InterfaceC1103330ei0
    public void LJIIL(LifecycleOwner lifecycleOwner, Observer<V> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observe(lifecycleOwner, observer);
    }
}
