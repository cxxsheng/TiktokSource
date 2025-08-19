package X;

import androidx.lifecycle.MutableLiveData;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.1Aua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2198651Aua<T> {
    public final MutableLiveData<T> a;
    public final CompositeDisposable b;

    public AbstractC2198651Aua() {
        this(null);
    }

    public void LIZ() {
        this.b.dispose();
    }

    public final void LIZIZ(T t2) {
        this.a.postValue(t2);
    }

    public AbstractC2198651Aua(Object obj) {
        this.a = new MutableLiveData<>();
        this.b = new CompositeDisposable();
    }
}
