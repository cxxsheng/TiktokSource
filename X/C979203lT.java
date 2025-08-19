package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C979203lT<T> extends MutableLiveData<T> {
    public final MutableLiveData<T> a = new MutableLiveData<>();
    public T b;

    @Override // androidx.lifecycle.LiveData
    public final T getValue() {
        return this.b;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        this.a.setValue(t2);
        this.b = t2;
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observe(owner, observer);
    }
}
