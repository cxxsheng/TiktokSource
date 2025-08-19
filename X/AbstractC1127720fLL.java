package X;

import Y.AObjectS81S0200000_25;
import androidx.lifecycle.MutableLiveData;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fLL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1127720fLL<V> implements InterfaceC1127730fLM<V> {
    public final MutableLiveData<V> a = new MutableLiveData<>();
    public final AtomicBoolean b = new AtomicBoolean(false);

    public abstract void LIZJ();

    @Override // X.InterfaceC1106010emK
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC1127730fLM
    public final AtomicBoolean isActive() {
        return this.b;
    }

    @Override // X.InterfaceC1127730fLM
    public final void LJ() {
        if (!this.b.get()) {
            LIZJ();
            this.b.set(true);
        }
    }

    public final void LIZ(V v) {
        this.a.postValue(v);
    }

    @Override // X.InterfaceC1127730fLM
    public final void LJIIIIZZ(AObjectS81S0200000_25 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observeForever(observer);
    }
}
