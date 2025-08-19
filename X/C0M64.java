package X;

import Y.AObserverS385S0200000_13;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0M64, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M64<T> extends MutableLiveData<T> {
    public final AtomicBoolean a = new AtomicBoolean(false);

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        if (t2 != null) {
            this.a.set(!t2.equals(getValue()));
        }
        super.setValue(t2);
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
        super.observe(lifecycleOwner, new AObserverS385S0200000_13(observer, this, 1));
    }
}
